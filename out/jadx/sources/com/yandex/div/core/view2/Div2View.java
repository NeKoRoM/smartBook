package com.yandex.div.core.view2;

import android.annotation.SuppressLint;
import android.graphics.Canvas;
import android.os.SystemClock;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import androidx.annotation.VisibleForTesting;
import androidx.core.view.ViewCompat;
import androidx.transition.Scene;
import androidx.transition.Transition;
import androidx.transition.TransitionListenerAdapter;
import androidx.transition.TransitionManager;
import androidx.transition.TransitionSet;
import com.google.android.gms.ads.RequestConfiguration;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import com.json.C14170v8;
import com.json.sdk.controller.InterfaceC14040f;
import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import com.yandex.div.DivDataTag;
import com.yandex.div.core.Div2Context;
import com.yandex.div.core.DivActionHandler;
import com.yandex.div.core.DivCreationTracker;
import com.yandex.div.core.DivCustomContainerChildFactory;
import com.yandex.div.core.DivDataChangeListener;
import com.yandex.div.core.DivKit;
import com.yandex.div.core.DivPreloader;
import com.yandex.div.core.DivViewConfig;
import com.yandex.div.core.DivViewFacade;
import com.yandex.div.core.dagger.Div2Component;
import com.yandex.div.core.dagger.Div2ViewComponent;
import com.yandex.div.core.downloader.PersistentDivDataObserver;
import com.yandex.div.core.expression.ExpressionFallbacksHelperKt;
import com.yandex.div.core.expression.ExpressionsRuntime;
import com.yandex.div.core.expression.local.RuntimeStore;
import com.yandex.div.core.expression.variables.VariableController;
import com.yandex.div.core.images.LoadReference;
import com.yandex.div.core.player.DivVideoActionHandler;
import com.yandex.div.core.state.DivStateManager;
import com.yandex.div.core.state.DivStatePath;
import com.yandex.div.core.state.DivViewState;
import com.yandex.div.core.timer.DivTimerEventDispatcher;
import com.yandex.div.core.tooltip.DivTooltipController;
import com.yandex.div.core.util.DivTreeWalkKt;
import com.yandex.div.core.util.SingleTimeOnAttachCallback;
import com.yandex.div.core.view2.animations.DivComparator;
import com.yandex.div.core.view2.animations.DivTransitionHandler;
import com.yandex.div.core.view2.animations.DivTransitionsKt;
import com.yandex.div.core.view2.divs.BaseDivViewExtensionsKt;
import com.yandex.div.core.view2.divs.DivLayoutProviderVariablesHolder;
import com.yandex.div.core.view2.divs.widgets.MediaReleaseViewVisitor;
import com.yandex.div.core.view2.divs.widgets.ReleaseUtils;
import com.yandex.div.core.view2.divs.widgets.ReleaseViewVisitor;
import com.yandex.div.core.view2.errors.ErrorCollector;
import com.yandex.div.core.view2.logging.bind.BindingEventReporter;
import com.yandex.div.core.view2.logging.bind.BindingEventReporterProvider;
import com.yandex.div.core.view2.logging.bind.ForceRebindReporter;
import com.yandex.div.core.view2.logging.bind.SimpleRebindReporter;
import com.yandex.div.core.view2.logging.patch.PatchEventReporterProvider;
import com.yandex.div.core.view2.reuse.ComplexRebindReporter;
import com.yandex.div.core.view2.reuse.InputFocusTracker;
import com.yandex.div.core.view2.reuse.RebindTask;
import com.yandex.div.core.view2.reuse.ReusableTokenList;
import com.yandex.div.data.Variable;
import com.yandex.div.data.VariableMutationException;
import com.yandex.div.histogram.Div2ViewHistogramReporter;
import com.yandex.div.histogram.HistogramCallType;
import com.yandex.div.histogram.RenderConfiguration;
import com.yandex.div.histogram.reporter.HistogramReporter;
import com.yandex.div.internal.Assert;
import com.yandex.div.internal.KAssert;
import com.yandex.div.internal.core.DivItemBuilderResult;
import com.yandex.div.internal.util.CollectionsKt;
import com.yandex.div.internal.widget.FrameContainerLayout;
import com.yandex.div.internal.widget.menu.OverflowMenuSubscriber;
import com.yandex.div.json.ParsingException;
import com.yandex.div.json.expressions.Expression;
import com.yandex.div.json.expressions.ExpressionResolver;
import com.yandex.div.util.DivDataUtilsKt;
import com.yandex.div2.Div;
import com.yandex.div2.DivAccessibility;
import com.yandex.div2.DivAction;
import com.yandex.div2.DivData;
import com.yandex.div2.DivTransitionSelector;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.WeakHashMap;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.ArrayDeque;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.sequences.Sequence;
import kotlin.sequences.SequencesKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
@Metadata(m150670d1 = {"\u0000à\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\t\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0017\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0013\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010!\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0012\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010%\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0014\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0011\b\u0017\u0018\u00002\u00020\u00012\u00020\u0002:\u0002\u0095\u0003B/\b\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u000b\u0010\fB'\b\u0017\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\u000b\u0010\rJ%\u0010\u0013\u001a\u00020\u00122\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u000e2\b\b\u0002\u0010\u0011\u001a\u00020\u0010H\u0012¢\u0006\u0004\b\u0013\u0010\u0014J\u000f\u0010\u0015\u001a\u00020\u0012H\u0012¢\u0006\u0004\b\u0015\u0010\u0016J\u000f\u0010\u0017\u001a\u00020\u0012H\u0012¢\u0006\u0004\b\u0017\u0010\u0016J'\u0010\u001b\u001a\u00020\u001a2\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0019\u001a\u00020\u0018H\u0012¢\u0006\u0004\b\u001b\u0010\u001cJ\u000f\u0010\u001d\u001a\u00020\u0012H\u0012¢\u0006\u0004\b\u001d\u0010\u0016J\u0017\u0010 \u001a\u00020\u00122\u0006\u0010\u001f\u001a\u00020\u001eH\u0012¢\u0006\u0004\b \u0010!J\u0017\u0010\"\u001a\u00020\u00122\u0006\u0010\u001f\u001a\u00020\u001eH\u0012¢\u0006\u0004\b\"\u0010!J\u000f\u0010#\u001a\u00020\u0012H\u0012¢\u0006\u0004\b#\u0010\u0016J\u000f\u0010$\u001a\u00020\u0012H\u0012¢\u0006\u0004\b$\u0010\u0016J\u0017\u0010&\u001a\u00020\u00122\u0006\u0010%\u001a\u00020\u001aH\u0012¢\u0006\u0004\b&\u0010'J\u000f\u0010(\u001a\u00020\u0012H\u0012¢\u0006\u0004\b(\u0010\u0016J\u000f\u0010)\u001a\u00020\u0012H\u0012¢\u0006\u0004\b)\u0010\u0016J)\u0010,\u001a\u00020\u001a2\b\u0010*\u001a\u0004\u0018\u00010\u000e2\u0006\u0010+\u001a\u00020\u000e2\u0006\u0010\u0019\u001a\u00020\u0018H\u0012¢\u0006\u0004\b,\u0010-J\u0013\u0010.\u001a\u00020\t*\u00020\u000eH\u0012¢\u0006\u0004\b.\u0010/J\u0015\u00100\u001a\u0004\u0018\u00010\u001e*\u00020\u000eH\u0012¢\u0006\u0004\b0\u00101J\u001f\u00104\u001a\u00020\u001a2\u0006\u00102\u001a\u00020\t2\u0006\u00103\u001a\u00020\u001aH\u0012¢\u0006\u0004\b4\u00105JK\u0010=\u001a\u00020\u00122\b\u0010*\u001a\u0004\u0018\u00010\u000e2\u0006\u0010+\u001a\u00020\u000e2\b\u00107\u001a\u0004\u0018\u0001062\u0006\u00108\u001a\u00020\u001e2\u0006\u0010:\u001a\u0002092\u0006\u0010;\u001a\u00020\u001a2\u0006\u0010<\u001a\u00020\u001aH\u0012¢\u0006\u0004\b=\u0010>J\u001f\u0010?\u001a\u0002092\u0006\u00102\u001a\u00020\t2\u0006\u00103\u001a\u00020\u001aH\u0012¢\u0006\u0004\b?\u0010@J)\u0010B\u001a\u0002092\u0006\u00108\u001a\u00020\u001e2\u0006\u00102\u001a\u00020\t2\b\b\u0002\u0010A\u001a\u00020\u001aH\u0012¢\u0006\u0004\bB\u0010CJ)\u0010D\u001a\u0002092\u0006\u00108\u001a\u00020\u001e2\u0006\u00102\u001a\u00020\t2\b\b\u0002\u0010A\u001a\u00020\u001aH\u0012¢\u0006\u0004\bD\u0010CJ7\u0010G\u001a\u0004\u0018\u00010F2\b\u0010*\u001a\u0004\u0018\u00010\u000e2\u0006\u0010+\u001a\u00020\u000e2\b\u00107\u001a\u0004\u0018\u0001062\b\u0010E\u001a\u0004\u0018\u000106H\u0012¢\u0006\u0004\bG\u0010HJ/\u0010O\u001a\b\u0012\u0004\u0012\u00020N0M2\b\u0010I\u001a\u0004\u0018\u00010\u000e2\u0006\u0010J\u001a\u0002062\u0006\u0010L\u001a\u00020KH\u0012¢\u0006\u0004\bO\u0010PJ'\u0010S\u001a\u00020\u00122\u0006\u0010+\u001a\u00020\u000e2\u0006\u0010Q\u001a\u00020\u001a2\u0006\u0010\u0019\u001a\u00020RH\u0012¢\u0006\u0004\bS\u0010TJ'\u0010V\u001a\u00020\u001a2\u0006\u0010+\u001a\u00020\u000e2\u0006\u0010*\u001a\u00020\u000e2\u0006\u0010\u0019\u001a\u00020UH\u0012¢\u0006\u0004\bV\u0010WJ!\u0010X\u001a\u00020\u001a2\b\u0010\u000f\u001a\u0004\u0018\u00010\u000e2\u0006\u0010\u0011\u001a\u00020\u0010H\u0016¢\u0006\u0004\bX\u0010YJ+\u0010[\u001a\u00020\u001a2\b\u0010\u000f\u001a\u0004\u0018\u00010\u000e2\b\u0010Z\u001a\u0004\u0018\u00010\u000e2\u0006\u0010\u0011\u001a\u00020\u0010H\u0016¢\u0006\u0004\b[\u0010\\J\u000f\u0010]\u001a\u00020\u0012H\u0016¢\u0006\u0004\b]\u0010\u0016J\u000f\u0010^\u001a\u00020\u0012H\u0016¢\u0006\u0004\b^\u0010\u0016J\u000f\u0010b\u001a\u00020_H\u0010¢\u0006\u0004\b`\u0010aJ7\u0010h\u001a\u00020\u00122\u0006\u0010c\u001a\u00020\u001a2\u0006\u0010d\u001a\u00020\u00072\u0006\u0010e\u001a\u00020\u00072\u0006\u0010f\u001a\u00020\u00072\u0006\u0010g\u001a\u00020\u0007H\u0014¢\u0006\u0004\bh\u0010iJ\u001f\u0010l\u001a\u00020\u00122\u0006\u0010j\u001a\u00020\u00072\u0006\u0010k\u001a\u00020\u0007H\u0014¢\u0006\u0004\bl\u0010mJ\u0017\u0010p\u001a\u00020\u00122\u0006\u0010o\u001a\u00020nH\u0016¢\u0006\u0004\bp\u0010qJ\u000f\u0010r\u001a\u00020\u0012H\u0014¢\u0006\u0004\br\u0010\u0016J\u000f\u0010s\u001a\u00020\u0012H\u0014¢\u0006\u0004\bs\u0010\u0016J\u001f\u0010w\u001a\u00020\u00122\u0006\u0010u\u001a\u00020t2\u0006\u0010v\u001a\u000209H\u0016¢\u0006\u0004\bw\u0010xJ\u000f\u0010y\u001a\u00020\u0012H\u0016¢\u0006\u0004\by\u0010\u0016J\u001f\u0010z\u001a\u00020\u00122\u0006\u00102\u001a\u00020\t2\u0006\u00103\u001a\u00020\u001aH\u0016¢\u0006\u0004\bz\u0010{J\u001f\u0010~\u001a\u00020\u00122\u0006\u0010}\u001a\u00020|2\u0006\u00103\u001a\u00020\u001aH\u0016¢\u0006\u0004\b~\u0010\u007fJ\u001c\u0010\u0082\u0001\u001a\u00020\u00122\b\u0010\u0081\u0001\u001a\u00030\u0080\u0001H\u0010¢\u0006\u0006\b\u0082\u0001\u0010\u0083\u0001J\u0014\u0010\u0084\u0001\u001a\u0004\u0018\u000106H\u0010¢\u0006\u0006\b\u0084\u0001\u0010\u0085\u0001J2\u0010\u008a\u0001\u001a\u00020\u00122\b\u0010\u0087\u0001\u001a\u00030\u0086\u00012\n\b\u0002\u0010\u0089\u0001\u001a\u00030\u0088\u00012\b\b\u0002\u0010L\u001a\u00020KH\u0017¢\u0006\u0006\b\u008a\u0001\u0010\u008b\u0001J2\u0010\u008c\u0001\u001a\u00020\u001a2\b\u0010\u0087\u0001\u001a\u00030\u0086\u00012\n\b\u0002\u0010\u0089\u0001\u001a\u00030\u0088\u00012\b\b\u0002\u0010L\u001a\u00020KH\u0017¢\u0006\u0006\b\u008c\u0001\u0010\u008d\u0001J\u001c\u0010\u0090\u0001\u001a\u00020\u00122\b\u0010\u008f\u0001\u001a\u00030\u008e\u0001H\u0016¢\u0006\u0006\b\u0090\u0001\u0010\u0091\u0001J\u0013\u0010\u0092\u0001\u001a\u00030\u008e\u0001H\u0016¢\u0006\u0006\b\u0092\u0001\u0010\u0093\u0001J\u0012\u0010\u0094\u0001\u001a\u00020\u0010H\u0016¢\u0006\u0006\b\u0094\u0001\u0010\u0095\u0001J\u001c\u0010\u0098\u0001\u001a\u00020\u00122\b\u0010\u0097\u0001\u001a\u00030\u0096\u0001H\u0016¢\u0006\u0006\b\u0098\u0001\u0010\u0099\u0001J\u0011\u0010\u009a\u0001\u001a\u00020\u0012H\u0016¢\u0006\u0005\b\u009a\u0001\u0010\u0016J\u0012\u0010\u009b\u0001\u001a\u00020\tH\u0016¢\u0006\u0006\b\u009b\u0001\u0010\u009c\u0001J\u0015\u0010\u009e\u0001\u001a\u0005\u0018\u00010\u009d\u0001H\u0016¢\u0006\u0006\b\u009e\u0001\u0010\u009f\u0001J\u0012\u0010 \u0001\u001a\u00020\u0000H\u0016¢\u0006\u0006\b \u0001\u0010¡\u0001J\u0012\u0010¢\u0001\u001a\u00020KH\u0016¢\u0006\u0006\b¢\u0001\u0010£\u0001J%\u0010¦\u0001\u001a\u00020\u00122\b\u0010¤\u0001\u001a\u00030\u0088\u00012\u0007\u0010¥\u0001\u001a\u00020\u001aH\u0016¢\u0006\u0006\b¦\u0001\u0010§\u0001J\u001c\u0010¨\u0001\u001a\u00020\u00122\b\u0010¤\u0001\u001a\u00030\u0088\u0001H\u0016¢\u0006\u0006\b¨\u0001\u0010©\u0001J\u0011\u0010ª\u0001\u001a\u00020\u0012H\u0016¢\u0006\u0005\bª\u0001\u0010\u0016J\u0019\u0010«\u0001\u001a\u00020\u00122\u0006\u0010o\u001a\u00020nH\u0014¢\u0006\u0005\b«\u0001\u0010qJ#\u0010\u00ad\u0001\u001a\u00020\u00122\u0007\u0010¬\u0001\u001a\u0002092\u0006\u0010J\u001a\u000206H\u0010¢\u0006\u0006\b\u00ad\u0001\u0010®\u0001J\u001d\u0010¯\u0001\u001a\u0004\u0018\u0001062\u0007\u0010¬\u0001\u001a\u000209H\u0010¢\u0006\u0006\b¯\u0001\u0010°\u0001J%\u0010³\u0001\u001a\u00020\u00122\u0007\u0010¬\u0001\u001a\u0002092\b\u0010²\u0001\u001a\u00030±\u0001H\u0010¢\u0006\u0006\b³\u0001\u0010´\u0001J\u001e\u0010µ\u0001\u001a\u0005\u0018\u00010±\u00012\u0007\u0010¬\u0001\u001a\u000209H\u0010¢\u0006\u0006\bµ\u0001\u0010¶\u0001J\u001b\u0010·\u0001\u001a\u00020\u001a2\u0007\u0010¬\u0001\u001a\u000209H\u0010¢\u0006\u0006\b·\u0001\u0010¸\u0001J)\u0010¼\u0001\u001a\u0005\u0018\u00010»\u00012\b\u0010¹\u0001\u001a\u00030\u0088\u00012\b\u0010º\u0001\u001a\u00030\u0088\u0001H\u0016¢\u0006\u0006\b¼\u0001\u0010½\u0001J&\u0010À\u0001\u001a\u00020\u00122\b\u0010¾\u0001\u001a\u00030\u0088\u00012\b\u0010¿\u0001\u001a\u00030\u0088\u0001H\u0016¢\u0006\u0006\bÀ\u0001\u0010Á\u0001J1\u0010Ä\u0001\u001a\u00020\u001a2\b\u0010Â\u0001\u001a\u00030\u0088\u00012\b\u0010¿\u0001\u001a\u00030\u0088\u00012\t\b\u0002\u0010Ã\u0001\u001a\u00020KH\u0017¢\u0006\u0006\bÄ\u0001\u0010Å\u0001J\u001d\u0010Æ\u0001\u001a\u0004\u0018\u0001062\u0007\u0010¬\u0001\u001a\u000209H\u0010¢\u0006\u0006\bÆ\u0001\u0010°\u0001J\u001b\u0010Ç\u0001\u001a\u0004\u0018\u00010\u001e2\u0006\u0010I\u001a\u00020\u000eH\u0016¢\u0006\u0005\bÇ\u0001\u00101J\"\u0010Ê\u0001\u001a\u00020\u00122\u000e\u0010É\u0001\u001a\t\u0012\u0004\u0012\u00020\u00120È\u0001H\u0010¢\u0006\u0006\bÊ\u0001\u0010Ë\u0001R\u001e\u0010\u0004\u001a\u00020\u00038\u0010X\u0090\u0004¢\u0006\u0010\n\u0006\bÌ\u0001\u0010Í\u0001\u001a\u0006\bÎ\u0001\u0010Ï\u0001R\u0016\u0010\n\u001a\u00020\t8\u0012X\u0092\u0004¢\u0006\b\n\u0006\bÐ\u0001\u0010\u00ad\u0001R \u0010Ö\u0001\u001a\u00030Ñ\u00018\u0010X\u0090\u0004¢\u0006\u0010\n\u0006\bÒ\u0001\u0010Ó\u0001\u001a\u0006\bÔ\u0001\u0010Õ\u0001R \u0010Ü\u0001\u001a\u00030×\u00018\u0010X\u0090\u0004¢\u0006\u0010\n\u0006\bØ\u0001\u0010Ù\u0001\u001a\u0006\bÚ\u0001\u0010Û\u0001R\u0017\u0010Þ\u0001\u001a\u00020\u001a8\u0012X\u0092\u0004¢\u0006\b\n\u0006\bÝ\u0001\u0010µ\u0001R\u0017\u0010à\u0001\u001a\u00020\u001a8\u0012X\u0092\u0004¢\u0006\b\n\u0006\bß\u0001\u0010µ\u0001R\u0018\u0010ä\u0001\u001a\u00030á\u00018\u0012X\u0092\u0004¢\u0006\b\n\u0006\bâ\u0001\u0010ã\u0001R\u0018\u0010è\u0001\u001a\u00030å\u00018\u0012X\u0092\u0004¢\u0006\b\n\u0006\bæ\u0001\u0010ç\u0001R\u0018\u0010ì\u0001\u001a\u00030é\u00018\u0012X\u0092\u0004¢\u0006\b\n\u0006\bê\u0001\u0010ë\u0001R\u0018\u0010ð\u0001\u001a\u00030í\u00018\u0012X\u0092\u0004¢\u0006\b\n\u0006\bî\u0001\u0010ï\u0001R\u001e\u0010ô\u0001\u001a\t\u0012\u0004\u0012\u00020t0ñ\u00018\u0012X\u0092\u0004¢\u0006\b\n\u0006\bò\u0001\u0010ó\u0001R\u001f\u0010ö\u0001\u001a\n\u0012\u0005\u0012\u00030\u0096\u00010ñ\u00018\u0012X\u0092\u0004¢\u0006\b\n\u0006\bõ\u0001\u0010ó\u0001R\u001e\u0010ø\u0001\u001a\n\u0012\u0005\u0012\u00030÷\u00010ñ\u00018\u0012X\u0092\u0004¢\u0006\u0007\n\u0005\bw\u0010ó\u0001R\u001e\u0010ù\u0001\u001a\n\u0012\u0005\u0012\u00030\u0080\u00010ñ\u00018\u0012X\u0092\u0004¢\u0006\u0007\n\u0005\b=\u0010ó\u0001R$\u0010ý\u0001\u001a\u000f\u0012\u0004\u0012\u000209\u0012\u0004\u0012\u0002060ú\u00018\u0012X\u0092\u0004¢\u0006\b\n\u0006\bû\u0001\u0010ü\u0001R%\u0010þ\u0001\u001a\u0010\u0012\u0004\u0012\u000209\u0012\u0005\u0012\u00030±\u00010ú\u00018\u0012X\u0092\u0004¢\u0006\b\n\u0006\b\u0082\u0001\u0010ü\u0001R\u001c\u0010\u0081\u0002\u001a\u00070ÿ\u0001R\u00020\u00008\u0012X\u0092\u0004¢\u0006\b\n\u0006\bÀ\u0001\u0010\u0080\u0002R,\u0010\u0088\u0002\u001a\u0005\u0018\u00010\u0082\u00028\u0010@\u0010X\u0090\u000e¢\u0006\u0018\n\u0006\bÄ\u0001\u0010\u0083\u0002\u001a\u0006\b\u0084\u0002\u0010\u0085\u0002\"\u0006\b\u0086\u0002\u0010\u0087\u0002R\u001b\u0010\u0089\u0002\u001a\u0005\u0018\u00010\u0082\u00028\u0012@\u0012X\u0092\u000e¢\u0006\u0007\n\u0005\b\u0015\u0010\u0083\u0002R*\u0010\u0090\u0002\u001a\u00030\u008a\u00028\u0010@\u0010X\u0090\u000e¢\u0006\u0018\n\u0006\b\u00ad\u0001\u0010\u008b\u0002\u001a\u0006\b\u008c\u0002\u0010\u008d\u0002\"\u0006\b\u008e\u0002\u0010\u008f\u0002R+\u0010\u0097\u0002\u001a\u0005\u0018\u00010\u0091\u00028\u0010@\u0010X\u0090\u000e¢\u0006\u0017\n\u0005\bB\u0010\u0092\u0002\u001a\u0006\b\u0093\u0002\u0010\u0094\u0002\"\u0006\b\u0095\u0002\u0010\u0096\u0002R\u0018\u0010\u009b\u0002\u001a\u00030\u0098\u00028\u0012X\u0092\u0004¢\u0006\b\n\u0006\b\u0099\u0002\u0010\u009a\u0002R\u001b\u0010\u009e\u0002\u001a\u0005\u0018\u00010\u009c\u00028\u0012@\u0012X\u0092\u000e¢\u0006\u0007\n\u0005\bD\u0010\u009d\u0002R3\u0010¥\u0002\u001a\u0005\u0018\u00010\u009c\u00028\u0010@\u0010X\u0091\u000e¢\u0006\u001f\n\u0006\b\u009f\u0002\u0010\u009d\u0002\u0012\u0005\b¤\u0002\u0010\u0016\u001a\u0006\b \u0002\u0010¡\u0002\"\u0006\b¢\u0002\u0010£\u0002R\u001c\u0010¦\u0002\u001a\u0005\u0018\u00010\u009c\u00028\u0012@\u0012X\u0092\u000e¢\u0006\b\n\u0006\bÊ\u0001\u0010\u009d\u0002R\u001b\u0010§\u0002\u001a\u0005\u0018\u00010\u009c\u00028\u0012@\u0012X\u0092\u000e¢\u0006\u0007\n\u0005\b)\u0010\u009d\u0002R/\u00102\u001a\u00020\t8\u0010@\u0010X\u0091\u000e¢\u0006\u001f\n\u0006\bª\u0001\u0010\u00ad\u0001\u0012\u0005\b«\u0002\u0010\u0016\u001a\u0006\b¨\u0002\u0010\u009c\u0001\"\u0006\b©\u0002\u0010ª\u0002R#\u0010®\u0002\u001a\r ¬\u0002*\u0005\u0018\u00010\u008e\u00010\u008e\u00018\u0012@\u0012X\u0092\u000e¢\u0006\u0007\n\u0005\by\u0010\u00ad\u0002R\u001b\u0010±\u0002\u001a\u0005\u0018\u00010¯\u00028\u0012@\u0012X\u0092\u000e¢\u0006\u0007\n\u0005\b&\u0010°\u0002R)\u0010´\u0002\u001a\u0014\u0012\u000f\u0012\r ¬\u0002*\u0005\u0018\u00010²\u00020²\u00020È\u00018\u0012X\u0092\u0004¢\u0006\b\n\u0006\b\u009a\u0001\u0010³\u0002R \u0010¹\u0002\u001a\u00030µ\u00028RX\u0092\u0084\u0002¢\u0006\u000f\n\u0005\bV\u0010¶\u0002\u001a\u0006\b·\u0002\u0010¸\u0002R\u001f\u0010¾\u0002\u001a\u00030º\u00028\u0010X\u0090\u0004¢\u0006\u000f\n\u0005\b#\u0010»\u0002\u001a\u0006\b¼\u0002\u0010½\u0002R,\u0010Ã\u0002\u001a\u0010\u0012\u0005\u0012\u00030\u0088\u0001\u0012\u0004\u0012\u00020\u00070¿\u00028\u0010X\u0090\u0004¢\u0006\u000f\n\u0005\b\"\u0010À\u0002\u001a\u0006\bÁ\u0002\u0010Â\u0002R-\u0010Ç\u0002\u001a\u0010\u0012\u0004\u0012\u00020\u000e\u0012\u0005\u0012\u00030Ä\u00020¿\u00028\u0010X\u0090\u0004¢\u0006\u0010\n\u0006\bÅ\u0002\u0010À\u0002\u001a\u0006\bÆ\u0002\u0010Â\u0002R,\u0010Î\u0002\u001a\u0005\u0018\u00010È\u00028\u0010@\u0010X\u0090\u000e¢\u0006\u0018\n\u0006\b\u008a\u0001\u0010É\u0002\u001a\u0006\bÊ\u0002\u0010Ë\u0002\"\u0006\bÌ\u0002\u0010Í\u0002R2\u0010Ó\u0002\u001a\u00020\u00102\u0007\u0010º\u0001\u001a\u00020\u00108\u0016@PX\u0096\u000e¢\u0006\u0018\n\u0006\b\u008c\u0001\u0010Ï\u0002\u001a\u0006\bÐ\u0002\u0010\u0095\u0001\"\u0006\bÑ\u0002\u0010Ò\u0002R2\u0010×\u0002\u001a\u00020\u00102\u0007\u0010Ô\u0002\u001a\u00020\u00108\u0016@PX\u0096\u000e¢\u0006\u0018\n\u0006\b·\u0001\u0010Ï\u0002\u001a\u0006\bÕ\u0002\u0010\u0095\u0001\"\u0006\bÖ\u0002\u0010Ò\u0002R4\u0010I\u001a\u0004\u0018\u00010\u000e2\t\u0010º\u0001\u001a\u0004\u0018\u00010\u000e8\u0016@PX\u0096\u000e¢\u0006\u0017\n\u0005\bO\u0010Ø\u0002\u001a\u0006\bÙ\u0002\u0010Ú\u0002\"\u0006\bÛ\u0002\u0010Ü\u0002R+\u0010ã\u0002\u001a\u0005\u0018\u00010Ý\u00028\u0016@\u0016X\u0096\u000e¢\u0006\u0017\n\u0005\bG\u0010Þ\u0002\u001a\u0006\bß\u0002\u0010à\u0002\"\u0006\bá\u0002\u0010â\u0002R\u0018\u0010ä\u0002\u001a\u00020\t8\u0012@\u0012X\u0092\u000e¢\u0006\u0007\n\u0005\bS\u0010\u00ad\u0001R\u001f\u0010ç\u0002\u001a\u00030\u0088\u00018\u0012X\u0093\u0004¢\u0006\u000f\n\u0006\b\u0084\u0001\u0010å\u0002\u0012\u0005\bæ\u0002\u0010\u0016R\u0018\u0010è\u0002\u001a\u00020\u001a8\u0012@\u0012X\u0092\u000e¢\u0006\u0007\n\u0005\b$\u0010µ\u0001R\u001f\u0010í\u0002\u001a\u00030é\u00028\u0010X\u0090\u0004¢\u0006\u000f\n\u0005\bX\u0010ê\u0002\u001a\u0006\bë\u0002\u0010ì\u0002R\u0018\u0010ñ\u0002\u001a\u00030î\u00028RX\u0092\u0004¢\u0006\b\u001a\u0006\bï\u0002\u0010ð\u0002R\u0018\u0010õ\u0002\u001a\u00030ò\u00028RX\u0092\u0004¢\u0006\b\u001a\u0006\bó\u0002\u0010ô\u0002R\u001a\u0010ù\u0002\u001a\u0005\u0018\u00010ö\u00028RX\u0092\u0004¢\u0006\b\u001a\u0006\b÷\u0002\u0010ø\u0002R\u001c\u0010ú\u0002\u001a\u0004\u0018\u00010\u001e*\u00020\u000e8RX\u0092\u0004¢\u0006\u0007\u001a\u0005\bÅ\u0002\u00101R\u0018\u0010þ\u0002\u001a\u00030û\u00028PX\u0090\u0004¢\u0006\b\u001a\u0006\bü\u0002\u0010ý\u0002R\u0018\u0010\u0082\u0003\u001a\u00030ÿ\u00028PX\u0090\u0004¢\u0006\b\u001a\u0006\b\u0080\u0003\u0010\u0081\u0003R\u0017\u0010\u0084\u0003\u001a\u00020K8PX\u0090\u0004¢\u0006\b\u001a\u0006\b\u0083\u0003\u0010£\u0001R\u001a\u0010\u0088\u0003\u001a\u0005\u0018\u00010\u0085\u00038PX\u0090\u0004¢\u0006\b\u001a\u0006\b\u0086\u0003\u0010\u0087\u0003R\u0017\u0010\u008b\u0003\u001a\u00020\u001a8PX\u0090\u0004¢\u0006\b\u001a\u0006\b\u0089\u0003\u0010\u008a\u0003R\u0018\u0010\u008e\u0003\u001a\u00030\u0088\u00018VX\u0096\u0004¢\u0006\b\u001a\u0006\b\u008c\u0003\u0010\u008d\u0003R0\u0010\u0091\u0003\u001a\u0005\u0018\u00010\u0088\u00012\n\u0010º\u0001\u001a\u0005\u0018\u00010\u0088\u00018V@VX\u0096\u000e¢\u0006\u0010\u001a\u0006\b\u008f\u0003\u0010\u008d\u0003\"\u0006\b\u0090\u0003\u0010©\u0001R)\u0010\u0094\u0003\u001a\u00020\u001a2\u0007\u0010º\u0001\u001a\u00020\u001a8V@VX\u0096\u000e¢\u0006\u000f\u001a\u0006\b\u0092\u0003\u0010\u008a\u0003\"\u0005\b\u0093\u0003\u0010'¨\u0006\u0096\u0003"}, m150671d2 = {"Lcom/yandex/div/core/view2/Div2View;", "Lcom/yandex/div/internal/widget/FrameContainerLayout;", "Lcom/yandex/div/core/DivViewFacade;", "Lcom/yandex/div/core/Div2Context;", "context", "Landroid/util/AttributeSet;", "attrs", "", "defStyleAttr", "", "constructorCallTime", "<init>", "(Lcom/yandex/div/core/Div2Context;Landroid/util/AttributeSet;IJ)V", "(Lcom/yandex/div/core/Div2Context;Landroid/util/AttributeSet;I)V", "Lcom/yandex/div2/DivData;", "data", "Lcom/yandex/div/DivDataTag;", "tag", "", "z0", "(Lcom/yandex/div2/DivData;Lcom/yandex/div/DivDataTag;)V", "I", "()V", "D0", "Lcom/yandex/div/core/view2/logging/bind/ForceRebindReporter;", "reporter", "", "B0", "(Lcom/yandex/div2/DivData;Lcom/yandex/div/DivDataTag;Lcom/yandex/div/core/view2/logging/bind/ForceRebindReporter;)Z", "X", "Lcom/yandex/div2/DivData$State;", "state", "w0", "(Lcom/yandex/div2/DivData$State;)V", "W", "V", "i0", "removeChildren", "S", "(Z)V", "q0", "P", "oldData", "newData", "s0", "(Lcom/yandex/div2/DivData;Lcom/yandex/div2/DivData;Lcom/yandex/div/core/view2/logging/bind/ForceRebindReporter;)Z", "o0", "(Lcom/yandex/div2/DivData;)J", "n0", "(Lcom/yandex/div2/DivData;)Lcom/yandex/div2/DivData$State;", "stateId", "temporary", "Y", "(JZ)Z", "Lcom/yandex/div2/Div;", "oldDiv", "newState", "Landroid/view/View;", "newStateView", "allowsTransition", "bindBeforeViewAdded", "D", "(Lcom/yandex/div2/DivData;Lcom/yandex/div2/DivData;Lcom/yandex/div2/Div;Lcom/yandex/div2/DivData$State;Landroid/view/View;ZZ)V", "C0", "(JZ)Landroid/view/View;", "isUpdateTemporary", "K", "(Lcom/yandex/div2/DivData$State;JZ)Landroid/view/View;", "M", "newDiv", "Landroidx/transition/Transition;", "f0", "(Lcom/yandex/div2/DivData;Lcom/yandex/div2/DivData;Lcom/yandex/div2/Div;Lcom/yandex/div2/Div;)Landroidx/transition/Transition;", "divData", TtmlNode.TAG_DIV, "Lcom/yandex/div/json/expressions/ExpressionResolver;", "resolver", "Lkotlin/sequences/Sequence;", "Lcom/yandex/div/internal/core/DivItemBuilderResult;", "e0", "(Lcom/yandex/div2/DivData;Lcom/yandex/div2/Div;Lcom/yandex/div/json/expressions/ExpressionResolver;)Lkotlin/sequences/Sequence;", "isAutoanimations", "Lcom/yandex/div/core/view2/logging/bind/SimpleRebindReporter;", "g0", "(Lcom/yandex/div2/DivData;ZLcom/yandex/div/core/view2/logging/bind/SimpleRebindReporter;)V", "Lcom/yandex/div/core/view2/reuse/ComplexRebindReporter;", "U", "(Lcom/yandex/div2/DivData;Lcom/yandex/div2/DivData;Lcom/yandex/div/core/view2/reuse/ComplexRebindReporter;)Z", "j0", "(Lcom/yandex/div2/DivData;Lcom/yandex/div/DivDataTag;)Z", "oldDivData", "k0", "(Lcom/yandex/div2/DivData;Lcom/yandex/div2/DivData;Lcom/yandex/div/DivDataTag;)Z", "x0", "v0", "Lcom/yandex/div/core/DivCustomContainerChildFactory;", "getCustomContainerChildFactory$div_release", "()Lcom/yandex/div/core/DivCustomContainerChildFactory;", "getCustomContainerChildFactory", "changed", TtmlNode.LEFT, "top", TtmlNode.RIGHT, "bottom", "onLayout", "(ZIIII)V", "widthMeasureSpec", "heightMeasureSpec", "onMeasure", "(II)V", "Landroid/graphics/Canvas;", "canvas", "draw", "(Landroid/graphics/Canvas;)V", "onAttachedToWindow", "onDetachedFromWindow", "Lcom/yandex/div/core/images/LoadReference;", "loadReference", "targetView", "C", "(Lcom/yandex/div/core/images/LoadReference;Landroid/view/View;)V", "R", "t0", "(JZ)V", "Lcom/yandex/div/core/state/DivStatePath;", "path", "g", "(Lcom/yandex/div/core/state/DivStatePath;Z)V", "Lcom/yandex/div/core/downloader/PersistentDivDataObserver;", "observer", "F", "(Lcom/yandex/div/core/downloader/PersistentDivDataObserver;)V", "h0", "()Lcom/yandex/div2/Div;", "Lcom/yandex/div2/DivAction;", "action", "", "reason", "b0", "(Lcom/yandex/div2/DivAction;Ljava/lang/String;Lcom/yandex/div/json/expressions/ExpressionResolver;)V", "c0", "(Lcom/yandex/div2/DivAction;Ljava/lang/String;Lcom/yandex/div/json/expressions/ExpressionResolver;)Z", "Lcom/yandex/div/core/DivViewConfig;", "viewConfig", "setConfig", "(Lcom/yandex/div/core/DivViewConfig;)V", "getConfig", "()Lcom/yandex/div/core/DivViewConfig;", "getDivTag", "()Lcom/yandex/div/DivDataTag;", "Lcom/yandex/div/internal/widget/menu/OverflowMenuSubscriber$Listener;", ServiceSpecificExtraArgs.CastExtraArgs.LISTENER, "r0", "(Lcom/yandex/div/internal/widget/menu/OverflowMenuSubscriber$Listener;)V", RequestConfiguration.MAX_AD_CONTENT_RATING_T, "getCurrentStateId", "()J", "Lcom/yandex/div/core/state/DivViewState;", "getCurrentState", "()Lcom/yandex/div/core/state/DivViewState;", "getView", "()Lcom/yandex/div/core/view2/Div2View;", "getExpressionResolver", "()Lcom/yandex/div/json/expressions/ExpressionResolver;", "tooltipId", "multiple", "a", "(Ljava/lang/String;Z)V", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "(Ljava/lang/String;)V", "Q", "dispatchDraw", MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW, "J", "(Landroid/view/View;Lcom/yandex/div2/Div;)V", "u0", "(Landroid/view/View;)Lcom/yandex/div2/Div;", "Lcom/yandex/div2/DivAccessibility$Mode;", C14170v8.a.f104004s, "l0", "(Landroid/view/View;Lcom/yandex/div2/DivAccessibility$Mode;)V", "Z", "(Landroid/view/View;)Lcom/yandex/div2/DivAccessibility$Mode;", "d0", "(Landroid/view/View;)Z", "name", "value", "Lcom/yandex/div/data/VariableMutationException;", "m0", "(Ljava/lang/String;Ljava/lang/String;)Lcom/yandex/div/data/VariableMutationException;", "id", InterfaceC14040f.b.COMMAND, RequestConfiguration.MAX_AD_CONTENT_RATING_G, "(Ljava/lang/String;Ljava/lang/String;)V", "divId", "expressionResolver", "H", "(Ljava/lang/String;Ljava/lang/String;Lcom/yandex/div/json/expressions/ExpressionResolver;)Z", "y0", "p0", "Lkotlin/Function0;", "function", "O", "(Lkotlin/jvm/functions/Function0;)V", CampaignEx.JSON_KEY_AD_Q, "Lcom/yandex/div/core/Div2Context;", "getContext$div_release", "()Lcom/yandex/div/core/Div2Context;", "r", "Lcom/yandex/div/core/dagger/Div2Component;", "s", "Lcom/yandex/div/core/dagger/Div2Component;", "getDiv2Component$div_release", "()Lcom/yandex/div/core/dagger/Div2Component;", "div2Component", "Lcom/yandex/div/core/dagger/Div2ViewComponent;", "t", "Lcom/yandex/div/core/dagger/Div2ViewComponent;", "getViewComponent$div_release", "()Lcom/yandex/div/core/dagger/Div2ViewComponent;", "viewComponent", "u", "bindOnAttachEnabled", "v", "complexRebindEnabled", "Lcom/yandex/div/core/view2/ViewBindingProvider;", "w", "Lcom/yandex/div/core/view2/ViewBindingProvider;", "bindingProvider", "Lcom/yandex/div/core/view2/logging/bind/BindingEventReporterProvider;", "x", "Lcom/yandex/div/core/view2/logging/bind/BindingEventReporterProvider;", "bindingReporterProvider", "Lcom/yandex/div/core/view2/logging/patch/PatchEventReporterProvider;", "y", "Lcom/yandex/div/core/view2/logging/patch/PatchEventReporterProvider;", "patchReporterProvider", "Lcom/yandex/div/core/view2/Div2Builder;", "z", "Lcom/yandex/div/core/view2/Div2Builder;", "divBuilder", "", "A", "Ljava/util/List;", "loadReferences", "B", "overflowMenuListeners", "Lcom/yandex/div/core/downloader/DivDataChangedObserver;", "divDataChangedObservers", "persistentDivDataObservers", "Ljava/util/WeakHashMap;", "E", "Ljava/util/WeakHashMap;", "viewToDivBindings", "propagatedAccessibilityModes", "Lcom/yandex/div/core/view2/Div2View$BulkActionHandler;", "Lcom/yandex/div/core/view2/Div2View$BulkActionHandler;", "bulkActionsHandler", "Lcom/yandex/div/core/expression/ExpressionsRuntime;", "Lcom/yandex/div/core/expression/ExpressionsRuntime;", "getExpressionsRuntime$div_release", "()Lcom/yandex/div/core/expression/ExpressionsRuntime;", "setExpressionsRuntime$div_release", "(Lcom/yandex/div/core/expression/ExpressionsRuntime;)V", "expressionsRuntime", "oldExpressionsRuntime", "Lcom/yandex/div/core/view2/BindingContext;", "Lcom/yandex/div/core/view2/BindingContext;", "getBindingContext$div_release", "()Lcom/yandex/div/core/view2/BindingContext;", "setBindingContext$div_release", "(Lcom/yandex/div/core/view2/BindingContext;)V", "bindingContext", "Lcom/yandex/div/core/timer/DivTimerEventDispatcher;", "Lcom/yandex/div/core/timer/DivTimerEventDispatcher;", "getDivTimerEventDispatcher$div_release", "()Lcom/yandex/div/core/timer/DivTimerEventDispatcher;", "setDivTimerEventDispatcher$div_release", "(Lcom/yandex/div/core/timer/DivTimerEventDispatcher;)V", "divTimerEventDispatcher", "", "L", "Ljava/lang/Object;", "monitor", "Lcom/yandex/div/core/util/SingleTimeOnAttachCallback;", "Lcom/yandex/div/core/util/SingleTimeOnAttachCallback;", "setActiveBindingRunnable", "N", "getBindOnAttachRunnable$div_release", "()Lcom/yandex/div/core/util/SingleTimeOnAttachCallback;", "setBindOnAttachRunnable$div_release", "(Lcom/yandex/div/core/util/SingleTimeOnAttachCallback;)V", "getBindOnAttachRunnable$div_release$annotations", "bindOnAttachRunnable", "reportBindingResumedRunnable", "reportBindingFinishedRunnable", "getStateId$div_release", "setStateId$div_release", "(J)V", "getStateId$div_release$annotations", "kotlin.jvm.PlatformType", "Lcom/yandex/div/core/DivViewConfig;", "config", "Lcom/yandex/div/core/view2/reuse/RebindTask;", "Lcom/yandex/div/core/view2/reuse/RebindTask;", "rebindTask", "Lcom/yandex/div/histogram/RenderConfiguration;", "Lkotlin/jvm/functions/Function0;", "renderConfig", "Lcom/yandex/div/histogram/Div2ViewHistogramReporter;", "Lkotlin/Lazy;", "getHistogramReporter", "()Lcom/yandex/div/histogram/Div2ViewHistogramReporter;", "histogramReporter", "Lcom/yandex/div/core/view2/reuse/InputFocusTracker;", "Lcom/yandex/div/core/view2/reuse/InputFocusTracker;", "getInputFocusTracker$div_release", "()Lcom/yandex/div/core/view2/reuse/InputFocusTracker;", "inputFocusTracker", "", "Ljava/util/Map;", "getLayoutSizes$div_release", "()Ljava/util/Map;", "layoutSizes", "Lcom/yandex/div/core/view2/divs/DivLayoutProviderVariablesHolder;", "a0", "getVariablesHolders$div_release", "variablesHolders", "Landroid/view/ViewTreeObserver$OnPreDrawListener;", "Landroid/view/ViewTreeObserver$OnPreDrawListener;", "getClearVariablesListener$div_release", "()Landroid/view/ViewTreeObserver$OnPreDrawListener;", "setClearVariablesListener$div_release", "(Landroid/view/ViewTreeObserver$OnPreDrawListener;)V", "clearVariablesListener", "Lcom/yandex/div/DivDataTag;", "getDataTag", "setDataTag$div_release", "(Lcom/yandex/div/DivDataTag;)V", "dataTag", "<set-?>", "getPrevDataTag", "setPrevDataTag$div_release", "prevDataTag", "Lcom/yandex/div2/DivData;", "getDivData", "()Lcom/yandex/div2/DivData;", "setDivData$div_release", "(Lcom/yandex/div2/DivData;)V", "Lcom/yandex/div/core/DivActionHandler;", "Lcom/yandex/div/core/DivActionHandler;", "getActionHandler", "()Lcom/yandex/div/core/DivActionHandler;", "setActionHandler", "(Lcom/yandex/div/core/DivActionHandler;)V", "actionHandler", "timeCreated", "Ljava/lang/String;", "getViewCreateCallType$annotations", "viewCreateCallType", "drawWasSkipped", "Lcom/yandex/div/core/view2/animations/DivTransitionHandler;", "Lcom/yandex/div/core/view2/animations/DivTransitionHandler;", "getDivTransitionHandler$div_release", "()Lcom/yandex/div/core/view2/animations/DivTransitionHandler;", "divTransitionHandler", "Lcom/yandex/div/core/player/DivVideoActionHandler;", "getDivVideoActionHandler", "()Lcom/yandex/div/core/player/DivVideoActionHandler;", "divVideoActionHandler", "Lcom/yandex/div/core/tooltip/DivTooltipController;", "getTooltipController", "()Lcom/yandex/div/core/tooltip/DivTooltipController;", "tooltipController", "Lcom/yandex/div/core/expression/variables/VariableController;", "getVariableController", "()Lcom/yandex/div/core/expression/variables/VariableController;", "variableController", "stateToBind", "Lcom/yandex/div/core/view2/divs/widgets/ReleaseViewVisitor;", "getReleaseViewVisitor$div_release", "()Lcom/yandex/div/core/view2/divs/widgets/ReleaseViewVisitor;", "releaseViewVisitor", "Lcom/yandex/div/core/view2/divs/widgets/MediaReleaseViewVisitor;", "getMediaReleaseViewVisitor$div_release", "()Lcom/yandex/div/core/view2/divs/widgets/MediaReleaseViewVisitor;", "mediaReleaseViewVisitor", "getOldExpressionResolver$div_release", "oldExpressionResolver", "Lcom/yandex/div/core/view2/reuse/ReusableTokenList;", "getCurrentRebindReusableList$div_release", "()Lcom/yandex/div/core/view2/reuse/ReusableTokenList;", "currentRebindReusableList", "getComplexRebindInProgress$div_release", "()Z", "complexRebindInProgress", "getLogId", "()Ljava/lang/String;", "logId", "getComponentName", "setComponentName", "componentName", "getVisualErrorsEnabled", "setVisualErrorsEnabled", "visualErrorsEnabled", "BulkActionHandler", "div_release"}, m150672k = 1, m150673mv = {1, 5, 1}, m150675xi = 48)
@SuppressLint({"ViewConstructor"})
@SourceDebugExtension
public class Div2View extends FrameContainerLayout implements DivViewFacade {

    /* JADX INFO: renamed from: A, reason: from kotlin metadata */
    private final List loadReferences;

    /* JADX INFO: renamed from: B, reason: from kotlin metadata */
    private final List overflowMenuListeners;

    /* JADX INFO: renamed from: C, reason: from kotlin metadata */
    private final List divDataChangedObservers;

    /* JADX INFO: renamed from: D, reason: from kotlin metadata */
    private final List persistentDivDataObservers;

    /* JADX INFO: renamed from: E, reason: from kotlin metadata */
    private final WeakHashMap viewToDivBindings;

    /* JADX INFO: renamed from: F, reason: from kotlin metadata */
    private final WeakHashMap propagatedAccessibilityModes;

    /* JADX INFO: renamed from: G, reason: from kotlin metadata */
    private final BulkActionHandler bulkActionsHandler;

    /* JADX INFO: renamed from: H, reason: from kotlin metadata */
    private ExpressionsRuntime expressionsRuntime;

    /* JADX INFO: renamed from: I, reason: from kotlin metadata */
    private ExpressionsRuntime oldExpressionsRuntime;

    /* JADX INFO: renamed from: J, reason: from kotlin metadata */
    private BindingContext bindingContext;

    /* JADX INFO: renamed from: K, reason: from kotlin metadata */
    private DivTimerEventDispatcher divTimerEventDispatcher;

    /* JADX INFO: renamed from: L, reason: from kotlin metadata */
    private final Object monitor;

    /* JADX INFO: renamed from: M, reason: from kotlin metadata */
    private SingleTimeOnAttachCallback setActiveBindingRunnable;

    /* JADX INFO: renamed from: N, reason: from kotlin metadata */
    private SingleTimeOnAttachCallback bindOnAttachRunnable;

    /* JADX INFO: renamed from: O, reason: from kotlin metadata */
    private SingleTimeOnAttachCallback reportBindingResumedRunnable;

    /* JADX INFO: renamed from: P, reason: from kotlin metadata */
    private SingleTimeOnAttachCallback reportBindingFinishedRunnable;

    /* JADX INFO: renamed from: Q, reason: from kotlin metadata */
    private long stateId;

    /* JADX INFO: renamed from: R, reason: from kotlin metadata */
    private DivViewConfig config;

    /* JADX INFO: renamed from: S, reason: from kotlin metadata */
    private RebindTask rebindTask;

    /* JADX INFO: renamed from: T, reason: from kotlin metadata */
    private final Function0 renderConfig;

    /* JADX INFO: renamed from: U, reason: from kotlin metadata */
    private final Lazy histogramReporter;

    /* JADX INFO: renamed from: V, reason: from kotlin metadata */
    private final InputFocusTracker inputFocusTracker;

    /* JADX INFO: renamed from: W, reason: from kotlin metadata */
    private final Map layoutSizes;

    /* JADX INFO: renamed from: a0, reason: from kotlin metadata */
    private final Map variablesHolders;

    /* JADX INFO: renamed from: b0, reason: from kotlin metadata */
    private ViewTreeObserver.OnPreDrawListener clearVariablesListener;

    /* JADX INFO: renamed from: c0, reason: from kotlin metadata */
    private DivDataTag dataTag;

    /* JADX INFO: renamed from: d0, reason: from kotlin metadata */
    private DivDataTag prevDataTag;

    /* JADX INFO: renamed from: e0, reason: from kotlin metadata */
    private DivData divData;

    /* JADX INFO: renamed from: f0, reason: from kotlin metadata */
    private DivActionHandler actionHandler;

    /* JADX INFO: renamed from: g0, reason: from kotlin metadata */
    private long timeCreated;

    /* JADX INFO: renamed from: h0, reason: from kotlin metadata */
    private final String viewCreateCallType;

    /* JADX INFO: renamed from: i0, reason: from kotlin metadata */
    private boolean drawWasSkipped;

    /* JADX INFO: renamed from: j0, reason: from kotlin metadata */
    private final DivTransitionHandler divTransitionHandler;

    /* JADX INFO: renamed from: q, reason: from kotlin metadata */
    private final Div2Context context;

    /* JADX INFO: renamed from: r, reason: from kotlin metadata */
    private final long constructorCallTime;

    /* JADX INFO: renamed from: s, reason: from kotlin metadata */
    private final Div2Component div2Component;

    /* JADX INFO: renamed from: t, reason: from kotlin metadata */
    private final Div2ViewComponent viewComponent;

    /* JADX INFO: renamed from: u, reason: from kotlin metadata */
    private final boolean bindOnAttachEnabled;

    /* JADX INFO: renamed from: v, reason: from kotlin metadata */
    private final boolean complexRebindEnabled;

    /* JADX INFO: renamed from: w, reason: from kotlin metadata */
    private final ViewBindingProvider bindingProvider;

    /* JADX INFO: renamed from: x, reason: from kotlin metadata */
    private final BindingEventReporterProvider bindingReporterProvider;

    /* JADX INFO: renamed from: y, reason: from kotlin metadata */
    private final PatchEventReporterProvider patchReporterProvider;

    /* JADX INFO: renamed from: z, reason: from kotlin metadata */
    private final Div2Builder divBuilder;

    @Metadata(m150670d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\b\t\n\u0002\u0010!\n\u0002\b\u0003\b\u0082\u0004\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u001d\u0010\t\u001a\u00020\u00042\u000e\b\u0002\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00040\u0007¢\u0006\u0004\b\t\u0010\nJ'\u0010\u0011\u001a\u00020\u00042\b\u0010\f\u001a\u0004\u0018\u00010\u000b2\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\u000f¢\u0006\u0004\b\u0011\u0010\u0012J-\u0010\u0015\u001a\u00020\u00042\b\u0010\f\u001a\u0004\u0018\u00010\u000b2\f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\r0\u00132\u0006\u0010\u0010\u001a\u00020\u000f¢\u0006\u0004\b\u0015\u0010\u0016J\r\u0010\u0017\u001a\u00020\u0004¢\u0006\u0004\b\u0017\u0010\u0006R\u0016\u0010\u0019\u001a\u00020\u000f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\t\u0010\u0018R\u0018\u0010\u001b\u001a\u0004\u0018\u00010\u000b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0005\u0010\u001aR\u0016\u0010\u001c\u001a\u00020\u000f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0017\u0010\u0018R\u001a\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\r0\u001d8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010\u001e¨\u0006 "}, m150671d2 = {"Lcom/yandex/div/core/view2/Div2View$BulkActionHandler;", "", "<init>", "(Lcom/yandex/div/core/view2/Div2View;)V", "", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "()V", "Lkotlin/Function0;", "function", "a", "(Lkotlin/jvm/functions/Function0;)V", "Lcom/yandex/div2/DivData$State;", "state", "Lcom/yandex/div/core/state/DivStatePath;", "path", "", "temporary", "e", "(Lcom/yandex/div2/DivData$State;Lcom/yandex/div/core/state/DivStatePath;Z)V", "", "paths", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "(Lcom/yandex/div2/DivData$State;Ljava/util/List;Z)V", "c", "Z", "bulkMode", "Lcom/yandex/div2/DivData$State;", "pendingState", "isPendingStateTemporary", "", "Ljava/util/List;", "pendingPaths", "div_release"}, m150672k = 1, m150673mv = {1, 5, 1}, m150675xi = 48)
    @SourceDebugExtension
    private final class BulkActionHandler {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata */
        private boolean bulkMode;

        /* JADX INFO: renamed from: b, reason: from kotlin metadata */
        private DivData.State pendingState;

        /* JADX INFO: renamed from: c, reason: from kotlin metadata */
        private boolean isPendingStateTemporary = true;

        /* JADX INFO: renamed from: d, reason: from kotlin metadata */
        private final List pendingPaths = new ArrayList();

        public BulkActionHandler() {
        }

        /* JADX INFO: renamed from: b */
        private final void m121011b() {
            this.pendingState = null;
            this.isPendingStateTemporary = true;
            this.pendingPaths.clear();
        }

        /* JADX INFO: renamed from: a */
        public final void m121012a(Function0 function) {
            Intrinsics.m151744j(function, "function");
            if (this.bulkMode) {
                return;
            }
            this.bulkMode = true;
            function.invoke();
            m121013c();
            this.bulkMode = false;
        }

        /* JADX INFO: renamed from: c */
        public final void m121013c() {
            DivData.State state = this.pendingState;
            if (state == null) {
                return;
            }
            if (state.stateId != Div2View.this.getStateId()) {
                Div2View.this.m121006t0(state.stateId, this.isPendingStateTemporary);
            } else if (Div2View.this.getChildCount() > 0) {
                Div2View.this.getViewComponent().mo120211f().mo122557a(state, CollectionsKt.m123528c(this.pendingPaths), Div2View.this.getExpressionResolver());
            }
            m121011b();
        }

        /* JADX INFO: renamed from: d */
        public final void m121014d(DivData.State state, List paths, boolean temporary) {
            Intrinsics.m151744j(paths, "paths");
            DivData.State state2 = this.pendingState;
            if (state2 != null && !Intrinsics.m151739e(state, state2)) {
                m121011b();
            }
            this.pendingState = state;
            this.isPendingStateTemporary = this.isPendingStateTemporary && temporary;
            List<DivStatePath> list = paths;
            kotlin.collections.CollectionsKt.m151060E(this.pendingPaths, list);
            Div2View div2View = Div2View.this;
            for (DivStatePath divStatePath : list) {
                DivStateManager divStateManagerMo120162A = div2View.getDiv2Component().mo120162A();
                String strM119933a = div2View.getDivTag().m119933a();
                Intrinsics.m151743i(strM119933a, "divTag.id");
                divStateManagerMo120162A.m120567d(strM119933a, divStatePath, temporary);
            }
            if (this.bulkMode) {
                return;
            }
            m121013c();
        }

        /* JADX INFO: renamed from: e */
        public final void m121015e(DivData.State state, DivStatePath path, boolean temporary) {
            Intrinsics.m151744j(path, "path");
            m121014d(state, kotlin.collections.CollectionsKt.m151033e(path), temporary);
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public Div2View(Div2Context context, AttributeSet attributeSet, int i3) {
        this(context, attributeSet, i3, SystemClock.uptimeMillis());
        Intrinsics.m151744j(context, "context");
    }

    public /* synthetic */ Div2View(Div2Context div2Context, AttributeSet attributeSet, int i3, int i4, DefaultConstructorMarker defaultConstructorMarker) {
        this(div2Context, (i4 & 2) != 0 ? null : attributeSet, (i4 & 4) != 0 ? 0 : i3);
    }

    private Div2View(Div2Context div2Context, AttributeSet attributeSet, int i3, long j3) {
        super(div2Context, attributeSet, i3);
        this.context = div2Context;
        this.constructorCallTime = j3;
        this.div2Component = getContext().getDiv2Component();
        this.viewComponent = getDiv2Component().mo120186s().mo120216a(this).build();
        this.bindOnAttachEnabled = getDiv2Component().mo120189v();
        this.complexRebindEnabled = getDiv2Component().mo120165D();
        this.bindingProvider = getViewComponent().mo120214i();
        this.bindingReporterProvider = new BindingEventReporterProvider(this);
        this.patchReporterProvider = new PatchEventReporterProvider(this);
        Div2Builder div2BuilderMo120190w = getContext().getDiv2Component().mo120190w();
        Intrinsics.m151743i(div2BuilderMo120190w, "context.div2Component.div2Builder");
        this.divBuilder = div2BuilderMo120190w;
        this.loadReferences = new ArrayList();
        this.overflowMenuListeners = new ArrayList();
        this.divDataChangedObservers = new ArrayList();
        this.persistentDivDataObservers = new ArrayList();
        this.viewToDivBindings = new WeakHashMap();
        this.propagatedAccessibilityModes = new WeakHashMap();
        this.bulkActionsHandler = new BulkActionHandler();
        this.bindingContext = BindingContext.INSTANCE.m120945a(this);
        this.monitor = new Object();
        this.stateId = DivDataUtilsKt.m124463a(DivData.INSTANCE);
        this.config = DivViewConfig.f131819a;
        this.renderConfig = new Function0<RenderConfiguration>() { // from class: com.yandex.div.core.view2.Div2View$renderConfig$1
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final RenderConfiguration invoke() {
                return (RenderConfiguration) DivKit.INSTANCE.m120025a(this.f132562g.getContext()).getComponent().mo120222a().getRenderConfiguration().get();
            }
        };
        this.histogramReporter = LazyKt.m150665a(LazyThreadSafetyMode.NONE, new Function0<Div2ViewHistogramReporter>() { // from class: com.yandex.div.core.view2.Div2View$histogramReporter$2
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final Div2ViewHistogramReporter invoke() {
                final Div2View div2View = this.f132552g;
                return new Div2ViewHistogramReporter(new Function0<HistogramReporter>() { // from class: com.yandex.div.core.view2.Div2View$histogramReporter$2.1
                    {
                        super(0);
                    }

                    @Override // kotlin.jvm.functions.Function0
                    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                    public final HistogramReporter invoke() {
                        HistogramReporter histogramReporterMo120180m = div2View.getDiv2Component().mo120180m();
                        Intrinsics.m151743i(histogramReporterMo120180m, "div2Component.histogramReporter");
                        return histogramReporterMo120180m;
                    }
                }, this.f132552g.renderConfig);
            }
        });
        this.inputFocusTracker = getViewComponent().mo120210e();
        this.layoutSizes = new LinkedHashMap();
        this.variablesHolders = new LinkedHashMap();
        DivDataTag INVALID = DivDataTag.f131593b;
        Intrinsics.m151743i(INVALID, "INVALID");
        this.dataTag = INVALID;
        Intrinsics.m151743i(INVALID, "INVALID");
        this.prevDataTag = INVALID;
        this.timeCreated = -1L;
        this.viewCreateCallType = getDiv2Component().mo120171d().m120011a();
        this.drawWasSkipped = true;
        this.divTransitionHandler = new DivTransitionHandler(this);
        this.timeCreated = DivCreationTracker.INSTANCE.m120014a();
        getDiv2Component().mo120193z().m121189d(this);
    }

    /* JADX INFO: renamed from: A0 */
    static /* synthetic */ void m120955A0(Div2View div2View, DivData divData, DivDataTag divDataTag, int i3, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: updateExpressionsRuntime");
        }
        if ((i3 & 1) != 0) {
            divData = div2View.getDivData();
        }
        if ((i3 & 2) != 0) {
            divDataTag = div2View.getDataTag();
        }
        div2View.m120985z0(divData, divDataTag);
    }

    /* JADX INFO: renamed from: B0 */
    private boolean m120957B0(DivData data, DivDataTag tag, ForceRebindReporter reporter) {
        DivData divData = getDivData();
        if (divData == null) {
            getHistogramReporter().m123149i();
        } else {
            getHistogramReporter().m123157q();
        }
        m120968S(false);
        setDataTag$div_release(tag);
        setDivData$div_release(data);
        boolean zM120982s0 = m120982s0(divData, data, reporter);
        m120962I();
        if (divData != null) {
            getHistogramReporter().m123156p();
            return zM120982s0;
        }
        if (!this.bindOnAttachEnabled) {
            getHistogramReporter().m123146f();
            return zM120982s0;
        }
        getHistogramReporter().m123147g();
        this.reportBindingResumedRunnable = new SingleTimeOnAttachCallback(this, new Function0<Unit>() { // from class: com.yandex.div.core.view2.Div2View$updateNow$1
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Object invoke() {
                m168486invoke();
                return Unit.f175455a;
            }

            /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
            public final void m168486invoke() {
                this.f132563g.getHistogramReporter().m123148h();
            }
        });
        this.reportBindingFinishedRunnable = new SingleTimeOnAttachCallback(this, new Function0<Unit>() { // from class: com.yandex.div.core.view2.Div2View$updateNow$2
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Object invoke() {
                m168487invoke();
                return Unit.f175455a;
            }

            /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
            public final void m168487invoke() {
                this.f132564g.getHistogramReporter().m123146f();
            }
        });
        return zM120982s0;
    }

    /* JADX INFO: renamed from: C0 */
    private View m120958C0(long stateId, boolean temporary) {
        View rootView = getView().getChildAt(0);
        getDiv2Component().mo120162A().m120566c(getDataTag(), stateId, temporary);
        getDiv2Component().mo120166E().m121055a();
        Intrinsics.m151743i(rootView, "rootView");
        return rootView;
    }

    /* JADX INFO: renamed from: D */
    private void m120959D(DivData oldData, DivData newData, Div oldDiv, DivData.State newState, View newStateView, boolean allowsTransition, boolean bindBeforeViewAdded) {
        Transition transitionM120976f0 = allowsTransition ? m120976f0(oldData, newData, oldDiv, newState.com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode.TAG_DIV java.lang.String) : null;
        if (transitionM120976f0 != null) {
            Scene sceneM40956c = Scene.m40956c(this);
            if (sceneM40956c != null) {
                sceneM40956c.m40962g(new Runnable() { // from class: com.yandex.div.core.view2.b
                    @Override // java.lang.Runnable
                    public final void run() {
                        Div2View.m120961E(this.f132805b);
                    }
                });
            }
        } else {
            ReleaseUtils.f134024a.m122362a(this, this);
        }
        if (bindBeforeViewAdded) {
            getDiv2Component().mo120166E().m121056b(getBindingContext(), newStateView, newState.com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode.TAG_DIV java.lang.String, DivStatePath.INSTANCE.m120584d(newState.stateId));
        }
        if (transitionM120976f0 == null) {
            addView(newStateView);
            getViewComponent().mo120209d().m122427b(this);
        } else {
            Scene scene = new Scene(this, newStateView);
            TransitionManager.m41043d(this);
            TransitionManager.m41045f(scene, transitionM120976f0);
        }
    }

    /* JADX INFO: renamed from: D0 */
    private void m120960D0() {
        DivTimerEventDispatcher divTimerEventDispatcher;
        DivData divData = getDivData();
        if (divData == null) {
            return;
        }
        DivTimerEventDispatcher divTimerEventDispatcherM120614a = getDiv2Component().mo120191x().m120614a(getDataTag(), divData, getExpressionResolver());
        if (!Intrinsics.m151739e(getDivTimerEventDispatcher(), divTimerEventDispatcherM120614a) && (divTimerEventDispatcher = getDivTimerEventDispatcher()) != null) {
            divTimerEventDispatcher.m120610e(this);
        }
        setDivTimerEventDispatcher$div_release(divTimerEventDispatcherM120614a);
        if (divTimerEventDispatcherM120614a != null) {
            divTimerEventDispatcherM120614a.m120609d(this);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: E */
    public static final void m120961E(Div2View this$0) {
        Intrinsics.m151744j(this$0, "this$0");
        ReleaseUtils.f134024a.m122362a(this$0, this$0);
    }

    /* JADX INFO: renamed from: I */
    private void m120962I() {
        if (this.bindOnAttachEnabled) {
            this.setActiveBindingRunnable = new SingleTimeOnAttachCallback(this, new Function0<Unit>() { // from class: com.yandex.div.core.view2.Div2View$attachVariableTriggers$1
                {
                    super(0);
                }

                @Override // kotlin.jvm.functions.Function0
                public /* bridge */ /* synthetic */ Object invoke() {
                    m168484invoke();
                    return Unit.f175455a;
                }

                /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                public final void m168484invoke() {
                    ExpressionsRuntime expressionsRuntime = this.f132545g.getExpressionsRuntime();
                    if (expressionsRuntime != null) {
                        expressionsRuntime.m120382h(this.f132545g);
                    }
                }
            });
            return;
        }
        ExpressionsRuntime expressionsRuntime = getExpressionsRuntime();
        if (expressionsRuntime != null) {
            expressionsRuntime.m120382h(this);
        }
    }

    /* JADX INFO: renamed from: K */
    private View m120963K(DivData.State newState, long stateId, boolean isUpdateTemporary) {
        getDiv2Component().mo120162A().m120566c(getDataTag(), stateId, isUpdateTemporary);
        View viewM120952a = this.divBuilder.m120952a(newState.com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode.TAG_DIV java.lang.String, getBindingContext(), DivStatePath.INSTANCE.m120584d(newState.stateId));
        getDiv2Component().mo120166E().m121055a();
        return viewM120952a;
    }

    /* JADX INFO: renamed from: L */
    static /* synthetic */ View m120964L(Div2View div2View, DivData.State state, long j3, boolean z2, int i3, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: buildViewAndUpdateState");
        }
        if ((i3 & 4) != 0) {
            z2 = true;
        }
        return div2View.m120963K(state, j3, z2);
    }

    /* JADX INFO: renamed from: M */
    private View m120965M(final DivData.State newState, long stateId, boolean isUpdateTemporary) {
        getDiv2Component().mo120162A().m120566c(getDataTag(), stateId, isUpdateTemporary);
        final DivStatePath divStatePathM120584d = DivStatePath.INSTANCE.m120584d(newState.stateId);
        final View viewM120953b = this.divBuilder.m120953b(newState.com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode.TAG_DIV java.lang.String, getBindingContext(), divStatePathM120584d);
        if (this.bindOnAttachEnabled) {
            setBindOnAttachRunnable$div_release(new SingleTimeOnAttachCallback(this, new Function0<Unit>() { // from class: com.yandex.div.core.view2.Div2View$buildViewAsyncAndUpdateState$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(0);
                }

                @Override // kotlin.jvm.functions.Function0
                public /* bridge */ /* synthetic */ Object invoke() {
                    m168485invoke();
                    return Unit.f175455a;
                }

                /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                public final void m168485invoke() {
                    Div2View div2View = this.f132548g;
                    View view = viewM120953b;
                    DivData.State state = newState;
                    try {
                        div2View.getDiv2Component().mo120166E().m121056b(div2View.getBindingContext(), view, state.com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode.TAG_DIV java.lang.String, divStatePathM120584d);
                    } catch (ParsingException e3) {
                        if (!ExpressionFallbacksHelperKt.m120355b(e3)) {
                            throw e3;
                        }
                    }
                    this.f132548g.getDiv2Component().mo120166E().m121055a();
                }
            }));
        } else {
            getDiv2Component().mo120166E().m121056b(getBindingContext(), viewM120953b, newState.com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode.TAG_DIV java.lang.String, divStatePathM120584d);
            if (ViewCompat.m27908Y(this)) {
                getDiv2Component().mo120166E().m121055a();
            } else {
                addOnAttachStateChangeListener(new View.OnAttachStateChangeListener() { // from class: com.yandex.div.core.view2.Div2View$buildViewAsyncAndUpdateState$$inlined$doOnAttach$1
                    @Override // android.view.View.OnAttachStateChangeListener
                    public void onViewAttachedToWindow(View view) {
                        Intrinsics.m151744j(view, "view");
                        this.removeOnAttachStateChangeListener(this);
                        this.getDiv2Component().mo120166E().m121055a();
                    }

                    @Override // android.view.View.OnAttachStateChangeListener
                    public void onViewDetachedFromWindow(View view) {
                        Intrinsics.m151744j(view, "view");
                    }
                });
            }
        }
        return viewM120953b;
    }

    /* JADX INFO: renamed from: N */
    static /* synthetic */ View m120966N(Div2View div2View, DivData.State state, long j3, boolean z2, int i3, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: buildViewAsyncAndUpdateState");
        }
        if ((i3 & 4) != 0) {
            z2 = true;
        }
        return div2View.m120965M(state, j3, z2);
    }

    /* JADX INFO: renamed from: P */
    private void m120967P() {
        Iterator it = this.loadReferences.iterator();
        while (it.hasNext()) {
            ((LoadReference) it.next()).cancel();
        }
        this.loadReferences.clear();
    }

    /* JADX INFO: renamed from: S */
    private void m120968S(boolean removeChildren) {
        RebindTask rebindTask = this.rebindTask;
        if (rebindTask != null) {
            rebindTask.m122529b();
            Unit unit = Unit.f175455a;
            this.rebindTask = null;
        }
        m120972X();
        m120967P();
        m120981q0();
        if (removeChildren) {
            ReleaseUtils.f134024a.m122362a(this, this);
        }
        ErrorCollector errorCollectorM122384b = getViewComponent().mo120206a().m122384b(getDataTag(), getDivData());
        if (errorCollectorM122384b != null) {
            errorCollectorM122384b.m122378c();
        }
        setDivData$div_release(null);
        DivDataTag INVALID = DivDataTag.f131593b;
        Intrinsics.m151743i(INVALID, "INVALID");
        setDataTag$div_release(INVALID);
    }

    /* JADX INFO: renamed from: U */
    private boolean m120969U(DivData newData, DivData oldData, ComplexRebindReporter reporter) {
        DivData.State stateM120974a0 = m120974a0(newData);
        if (stateM120974a0 == null) {
            reporter.mo122499w();
            return false;
        }
        getHistogramReporter().m123157q();
        setDivData$div_release(newData);
        RebindTask rebindTask = this.rebindTask;
        if (rebindTask == null) {
            DivBinder divBinderMo120166E = getDiv2Component().mo120166E();
            Intrinsics.m151743i(divBinderMo120166E, "div2Component.divBinder");
            rebindTask = new RebindTask(this, divBinderMo120166E, getOldExpressionResolver$div_release(), getExpressionResolver(), reporter);
            this.rebindTask = rebindTask;
        }
        DivData.State stateM120974a1 = m120974a0(newData);
        if (stateM120974a1 == null) {
            reporter.mo122499w();
            return false;
        }
        View childAt = getView().getChildAt(0);
        Intrinsics.m151742h(childAt, "null cannot be cast to non-null type android.view.ViewGroup");
        ViewGroup viewGroup = (ViewGroup) childAt;
        BaseDivViewExtensionsKt.m121313B(viewGroup, stateM120974a1.com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode.TAG_DIV java.lang.String.m124531d(), getExpressionResolver());
        getDiv2Component().mo120162A().m120566c(getDataTag(), stateM120974a0.stateId, false);
        if (!rebindTask.m122532h(oldData, newData, viewGroup, DivStatePath.INSTANCE.m120584d(m120980o0(newData)))) {
            return false;
        }
        requestLayout();
        getHistogramReporter().m123156p();
        return true;
    }

    /* JADX INFO: renamed from: V */
    private void m120970V() {
        ExpressionResolver expressionResolverM120943b;
        DivVisibilityActionTracker divVisibilityActionTrackerMo120167F = getDiv2Component().mo120167F();
        Intrinsics.m151743i(divVisibilityActionTrackerMo120167F, "div2Component.visibilityActionTracker");
        for (Map.Entry entry : this.viewToDivBindings.entrySet()) {
            View view = (View) entry.getKey();
            Div div = (Div) entry.getValue();
            Intrinsics.m151743i(view, "view");
            BindingContext bindingContextM121346U = BaseDivViewExtensionsKt.m121346U(view);
            if (bindingContextM121346U != null && (expressionResolverM120943b = bindingContextM121346U.getExpressionResolver()) != null) {
                Intrinsics.m151743i(div, "div");
                DivVisibilityActionTracker.m121167v(divVisibilityActionTrackerMo120167F, this, expressionResolverM120943b, null, div, null, 16, null);
            }
        }
    }

    /* JADX INFO: renamed from: W */
    private void m120971W(DivData.State state) {
        DivVisibilityActionTracker divVisibilityActionTrackerMo120167F = getDiv2Component().mo120167F();
        Intrinsics.m151743i(divVisibilityActionTrackerMo120167F, "div2Component.visibilityActionTracker");
        DivVisibilityActionTracker.m121167v(divVisibilityActionTrackerMo120167F, this, getExpressionResolver(), null, state.com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode.TAG_DIV java.lang.String, null, 16, null);
    }

    /* JADX INFO: renamed from: X */
    private void m120972X() {
        List list;
        DivData divData = getDivData();
        DivData.State state = null;
        Object obj = null;
        state = null;
        if (divData != null && (list = divData.states) != null) {
            for (Object obj2 : list) {
                if (((DivData.State) obj2).stateId == getStateId()) {
                    obj = obj2;
                    break;
                }
            }
            state = (DivData.State) obj;
        }
        if (state != null) {
            m120971W(state);
        }
        m120970V();
    }

    /* JADX INFO: renamed from: Y */
    private boolean m120973Y(long stateId, boolean temporary) {
        Object next;
        Object next2;
        setStateId$div_release(stateId);
        DivViewState currentState = getCurrentState();
        Long lValueOf = currentState != null ? Long.valueOf(currentState.m120596c()) : null;
        DivData divData = getDivData();
        if (divData == null) {
            return false;
        }
        Iterator it = divData.states.iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            long j3 = ((DivData.State) next).stateId;
            if (lValueOf != null && j3 == lValueOf.longValue()) {
                break;
            }
        }
        DivData.State state = (DivData.State) next;
        Iterator it2 = divData.states.iterator();
        do {
            if (!it2.hasNext()) {
                next2 = null;
                break;
            }
            next2 = it2.next();
        } while (((DivData.State) next2).stateId != stateId);
        DivData.State state2 = (DivData.State) next2;
        if (state2 == null) {
            return false;
        }
        if (state != null) {
            m120971W(state);
        }
        m120983w0(state2);
        boolean zM121212d = DivComparator.m121212d(DivComparator.f132722a, state != null ? state.com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode.TAG_DIV java.lang.String : null, state2.com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode.TAG_DIV java.lang.String, getExpressionResolver(), getExpressionResolver(), null, 16, null);
        m120959D(divData, divData, state != null ? state.com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode.TAG_DIV java.lang.String : null, state2, zM121212d ? m120958C0(stateId, temporary) : m120963K(state2, stateId, temporary), DivTransitionsKt.m121246a(divData, getExpressionResolver()), zM121212d);
        return true;
    }

    /* JADX INFO: renamed from: a0 */
    private DivData.State m120974a0(DivData divData) {
        Object next;
        Iterator it = divData.states.iterator();
        do {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
        } while (((DivData.State) next).stateId != getStateId());
        DivData.State state = (DivData.State) next;
        return state == null ? (DivData.State) kotlin.collections.CollectionsKt.m151152w0(divData.states) : state;
    }

    /* JADX INFO: renamed from: e0 */
    private Sequence m120975e0(DivData divData, Div div, final ExpressionResolver resolver) {
        DivTransitionSelector divTransitionSelector;
        Expression expression;
        final ArrayDeque arrayDeque = new ArrayDeque();
        if (divData == null || (expression = divData.transitionAnimationSelector) == null || (divTransitionSelector = (DivTransitionSelector) expression.mo124184c(resolver)) == null) {
            divTransitionSelector = DivTransitionSelector.NONE;
        }
        arrayDeque.addLast(divTransitionSelector);
        return SequencesKt.m157815r(DivTreeWalkKt.m120766c(div, resolver).m120758f(new Function1<Div, Boolean>() { // from class: com.yandex.div.core.view2.Div2View$itemSequenceForTransition$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final Boolean invoke(Div div2) {
                Intrinsics.m151744j(div2, "div");
                if (div2 instanceof Div.State) {
                    arrayDeque.addLast(((Div.State) div2).getValue().transitionAnimationSelector.mo124184c(resolver));
                }
                return Boolean.TRUE;
            }
        }).m120759g(new Function1<Div, Unit>() { // from class: com.yandex.div.core.view2.Div2View$itemSequenceForTransition$2
            {
                super(1);
            }

            /* JADX INFO: renamed from: b */
            public final void m121019b(Div div2) {
                Intrinsics.m151744j(div2, "div");
                if (div2 instanceof Div.State) {
                    arrayDeque.removeLast();
                }
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                m121019b((Div) obj);
                return Unit.f175455a;
            }
        }), new Function1<DivItemBuilderResult, Boolean>() { // from class: com.yandex.div.core.view2.Div2View$itemSequenceForTransition$3
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final Boolean invoke(DivItemBuilderResult item) {
                boolean zM121247b;
                Intrinsics.m151744j(item, "item");
                List transitionTriggers = item.m123281c().m124531d().getTransitionTriggers();
                if (transitionTriggers != null) {
                    zM121247b = DivTransitionsKt.m121248c(transitionTriggers);
                } else {
                    DivTransitionSelector divTransitionSelector2 = (DivTransitionSelector) arrayDeque.m150838o();
                    zM121247b = divTransitionSelector2 != null ? DivTransitionsKt.m121247b(divTransitionSelector2) : false;
                }
                return Boolean.valueOf(zM121247b);
            }
        });
    }

    /* JADX INFO: renamed from: f0 */
    private Transition m120976f0(DivData oldData, final DivData newData, Div oldDiv, Div newDiv) {
        if (oldDiv == newDiv) {
            return null;
        }
        final TransitionSet transitionSetM121094d = getViewComponent().mo120207b().m121094d(oldDiv != null ? m120975e0(oldData, oldDiv, getOldExpressionResolver$div_release()) : null, newDiv != null ? m120975e0(newData, newDiv, getExpressionResolver()) : null, getOldExpressionResolver$div_release(), getExpressionResolver());
        if (transitionSetM121094d.m41065y0() == 0) {
            return null;
        }
        final DivDataChangeListener divDataChangeListenerMo120163B = getDiv2Component().mo120163B();
        Intrinsics.m151743i(divDataChangeListenerMo120163B, "div2Component.divDataChangeListener");
        divDataChangeListenerMo120163B.mo120019b(this, newData);
        transitionSetM121094d.mo40998a(new TransitionListenerAdapter() { // from class: com.yandex.div.core.view2.Div2View$prepareTransition$$inlined$doOnEnd$1
            @Override // androidx.transition.TransitionListenerAdapter, androidx.transition.Transition.TransitionListener
            /* JADX INFO: renamed from: f */
            public void mo40867f(Transition transition) {
                Intrinsics.m151744j(transition, "transition");
                divDataChangeListenerMo120163B.mo120018a(this, newData);
                transitionSetM121094d.mo41004d0(this);
            }
        });
        return transitionSetM121094d;
    }

    /* JADX INFO: renamed from: g0 */
    private void m120977g0(DivData newData, boolean isAutoanimations, SimpleRebindReporter reporter) {
        try {
            if (getChildCount() == 0) {
                reporter.mo122491j();
                m120957B0(newData, getDataTag(), reporter);
                return;
            }
            DivData.State stateM120974a0 = m120974a0(newData);
            if (stateM120974a0 == null) {
                reporter.mo122489d();
                return;
            }
            getHistogramReporter().m123157q();
            ErrorCollector errorCollectorM122384b = getViewComponent().mo120206a().m122384b(getDataTag(), getDivData());
            if (errorCollectorM122384b != null) {
                errorCollectorM122384b.m122378c();
            }
            View rootDivView = getChildAt(0);
            Intrinsics.m151743i(rootDivView, "rebind$lambda$54");
            BaseDivViewExtensionsKt.m121313B(rootDivView, stateM120974a0.com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode.TAG_DIV java.lang.String.m124531d(), getExpressionResolver());
            setDivData$div_release(newData);
            getDiv2Component().mo120162A().m120566c(getDataTag(), stateM120974a0.stateId, true);
            DivBinder divBinderMo120166E = getDiv2Component().mo120166E();
            BindingContext bindingContext = getBindingContext();
            Intrinsics.m151743i(rootDivView, "rootDivView");
            divBinderMo120166E.m121056b(bindingContext, rootDivView, stateM120974a0.com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode.TAG_DIV java.lang.String, DivStatePath.INSTANCE.m120584d(getStateId()));
            requestLayout();
            if (isAutoanimations) {
                getDiv2Component().mo120173f().mo120550a(this);
            }
            m120962I();
            getHistogramReporter().m123156p();
            reporter.mo122494n();
        } catch (Exception e3) {
            reporter.mo122493m(e3);
            m120957B0(newData, getDataTag(), reporter);
            KAssert kAssert = KAssert.f135472a;
            if (Assert.m123228q()) {
                Assert.m123223l("", e3);
            }
        }
    }

    @VisibleForTesting
    public static /* synthetic */ void getBindOnAttachRunnable$div_release$annotations() {
    }

    private DivVideoActionHandler getDivVideoActionHandler() {
        DivVideoActionHandler divVideoActionHandlerMo120169b = getDiv2Component().mo120169b();
        Intrinsics.m151743i(divVideoActionHandlerMo120169b, "div2Component.divVideoActionHandler");
        return divVideoActionHandlerMo120169b;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public Div2ViewHistogramReporter getHistogramReporter() {
        return (Div2ViewHistogramReporter) this.histogramReporter.getValue();
    }

    @VisibleForTesting
    public static /* synthetic */ void getStateId$div_release$annotations() {
    }

    private DivTooltipController getTooltipController() {
        DivTooltipController divTooltipControllerMo120188u = getDiv2Component().mo120188u();
        Intrinsics.m151743i(divTooltipControllerMo120188u, "div2Component.tooltipController");
        return divTooltipControllerMo120188u;
    }

    private VariableController getVariableController() {
        ExpressionsRuntime expressionsRuntime = getExpressionsRuntime();
        if (expressionsRuntime != null) {
            return expressionsRuntime.getVariableController();
        }
        return null;
    }

    @HistogramCallType
    private static /* synthetic */ void getViewCreateCallType$annotations() {
    }

    /* JADX INFO: renamed from: i0 */
    private void m120978i0() {
        if (this.timeCreated < 0) {
            return;
        }
        DivCreationTracker divCreationTrackerMo120171d = getDiv2Component().mo120171d();
        long j3 = this.constructorCallTime;
        long j4 = this.timeCreated;
        HistogramReporter histogramReporterMo120180m = getDiv2Component().mo120180m();
        Intrinsics.m151743i(histogramReporterMo120180m, "div2Component.histogramReporter");
        divCreationTrackerMo120171d.m120013d(j3, j4, histogramReporterMo120180m, this.viewCreateCallType);
        this.timeCreated = -1L;
    }

    /* JADX INFO: renamed from: n0 */
    private DivData.State m120979n0(DivData divData) {
        Object next;
        long jM120980o0 = m120980o0(divData);
        Iterator it = divData.states.iterator();
        while (it.hasNext()) {
            next = it.next();
            if (((DivData.State) next).stateId == jM120980o0) {
                return (DivData.State) next;
            }
        }
        next = null;
        return (DivData.State) next;
    }

    /* JADX INFO: renamed from: o0 */
    private long m120980o0(DivData divData) {
        DivViewState currentState = getCurrentState();
        return currentState != null ? currentState.m120596c() : DivDataUtilsKt.m124464b(divData);
    }

    /* JADX INFO: renamed from: q0 */
    private void m120981q0() {
        this.viewToDivBindings.clear();
        this.propagatedAccessibilityModes.clear();
        m120992Q();
        m120994T();
        this.divDataChangedObservers.clear();
    }

    /* JADX INFO: renamed from: s0 */
    private boolean m120982s0(DivData oldData, DivData newData, ForceRebindReporter reporter) {
        DivData.State stateM120979n0 = oldData != null ? m120979n0(oldData) : null;
        DivData.State stateM120979n1 = m120979n0(newData);
        setStateId$div_release(m120980o0(newData));
        if (stateM120979n1 == null) {
            reporter.mo122490h();
            return false;
        }
        View viewM120966N = oldData == null ? m120966N(this, stateM120979n1, getStateId(), false, 4, null) : m120964L(this, stateM120979n1, getStateId(), false, 4, null);
        if (stateM120979n0 != null) {
            m120971W(stateM120979n0);
        }
        m120983w0(stateM120979n1);
        m120959D(oldData, newData, stateM120979n0 != null ? stateM120979n0.com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode.TAG_DIV java.lang.String : null, stateM120979n1, viewM120966N, (oldData != null && DivTransitionsKt.m121246a(oldData, getOldExpressionResolver$div_release())) || DivTransitionsKt.m121246a(newData, getExpressionResolver()), false);
        if (oldData != null) {
            reporter.mo122495o();
        } else {
            reporter.mo122488b();
        }
        return true;
    }

    /* JADX INFO: renamed from: w0 */
    private void m120983w0(DivData.State state) {
        DivVisibilityActionTracker divVisibilityActionTrackerMo120167F = getDiv2Component().mo120167F();
        Intrinsics.m151743i(divVisibilityActionTrackerMo120167F, "div2Component.visibilityActionTracker");
        DivVisibilityActionTracker.m121167v(divVisibilityActionTrackerMo120167F, this, getExpressionResolver(), getView(), state.com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode.TAG_DIV java.lang.String, null, 16, null);
    }

    /* JADX INFO: renamed from: z0 */
    private void m120985z0(DivData data, DivDataTag tag) {
        ExpressionsRuntime expressionsRuntime;
        RuntimeStore runtimeStoreM120379e;
        if (data == null) {
            return;
        }
        this.oldExpressionsRuntime = getExpressionsRuntime();
        setExpressionsRuntime$div_release(getDiv2Component().mo120185r().m120391h(tag, data, this));
        ExpressionsRuntime expressionsRuntime2 = getExpressionsRuntime();
        if (expressionsRuntime2 != null && (runtimeStoreM120379e = expressionsRuntime2.getRuntimeStore()) != null) {
            runtimeStoreM120379e.m120409n();
        }
        if (!Intrinsics.m151739e(this.oldExpressionsRuntime, getExpressionsRuntime()) && (expressionsRuntime = this.oldExpressionsRuntime) != null) {
            expressionsRuntime.m120377b();
        }
        setBindingContext$div_release(getBindingContext().m120944c(getExpressionResolver()));
    }

    /* JADX INFO: renamed from: C */
    public void m120986C(LoadReference loadReference, View targetView) {
        Intrinsics.m151744j(loadReference, "loadReference");
        Intrinsics.m151744j(targetView, "targetView");
        synchronized (this.monitor) {
            this.loadReferences.add(loadReference);
        }
    }

    /* JADX INFO: renamed from: F */
    public void m120987F(PersistentDivDataObserver observer) {
        Intrinsics.m151744j(observer, "observer");
        synchronized (this.monitor) {
            this.persistentDivDataObservers.add(observer);
        }
    }

    /* JADX INFO: renamed from: G */
    public void m120988G(String id, String command) {
        Intrinsics.m151744j(id, "id");
        Intrinsics.m151744j(command, "command");
        DivTimerEventDispatcher divTimerEventDispatcher = getDivTimerEventDispatcher();
        if (divTimerEventDispatcher != null) {
            divTimerEventDispatcher.m120607b(id, command);
        }
    }

    /* JADX INFO: renamed from: H */
    public boolean m120989H(String divId, String command, ExpressionResolver expressionResolver) {
        Intrinsics.m151744j(divId, "divId");
        Intrinsics.m151744j(command, "command");
        Intrinsics.m151744j(expressionResolver, "expressionResolver");
        return getDivVideoActionHandler().m120539b(this, divId, command, expressionResolver);
    }

    /* JADX INFO: renamed from: J */
    public void m120990J(View view, Div div) {
        Intrinsics.m151744j(view, "view");
        Intrinsics.m151744j(div, "div");
        this.viewToDivBindings.put(view, div);
    }

    /* JADX INFO: renamed from: O */
    public void m120991O(Function0 function) {
        Intrinsics.m151744j(function, "function");
        this.bulkActionsHandler.m121012a(function);
    }

    /* JADX INFO: renamed from: Q */
    public void m120992Q() {
        getTooltipController().m120689h(getBindingContext());
    }

    /* JADX INFO: renamed from: R */
    public void m120993R() {
        synchronized (this.monitor) {
            m120968S(true);
            Unit unit = Unit.f175455a;
        }
    }

    /* JADX INFO: renamed from: T */
    public void m120994T() {
        synchronized (this.monitor) {
            this.overflowMenuListeners.clear();
            Unit unit = Unit.f175455a;
        }
    }

    /* JADX INFO: renamed from: Z */
    public DivAccessibility.Mode m120995Z(View view) {
        Intrinsics.m151744j(view, "view");
        return (DivAccessibility.Mode) this.propagatedAccessibilityModes.get(view);
    }

    @Override // com.yandex.div.core.DivViewFacade
    /* JADX INFO: renamed from: a */
    public void mo120085a(String tooltipId, boolean multiple) {
        Intrinsics.m151744j(tooltipId, "tooltipId");
        getTooltipController().m120692n(tooltipId, getBindingContext(), multiple);
    }

    /* JADX INFO: renamed from: b0 */
    public void m120996b0(DivAction action, String reason, ExpressionResolver resolver) {
        Intrinsics.m151744j(action, "action");
        Intrinsics.m151744j(reason, "reason");
        Intrinsics.m151744j(resolver, "resolver");
        m120997c0(action, reason, resolver);
    }

    /* JADX INFO: renamed from: c0 */
    public boolean m120997c0(DivAction action, String reason, ExpressionResolver resolver) {
        Intrinsics.m151744j(action, "action");
        Intrinsics.m151744j(reason, "reason");
        Intrinsics.m151744j(resolver, "resolver");
        return getDiv2Component().mo120183p().m121443w(this, resolver, action, reason, null, getActionHandler());
    }

    @Override // com.yandex.div.core.DivViewFacade
    /* JADX INFO: renamed from: d */
    public void mo120086d(String tooltipId) {
        Intrinsics.m151744j(tooltipId, "tooltipId");
        getTooltipController().m120690k(tooltipId, this);
    }

    /* JADX INFO: renamed from: d0 */
    public boolean m120998d0(View view) {
        Intrinsics.m151744j(view, "view");
        Object parent = view.getParent();
        View view2 = parent instanceof View ? (View) parent : null;
        return view2 != null && this.propagatedAccessibilityModes.get(view2) == this.propagatedAccessibilityModes.get(view);
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void dispatchDraw(Canvas canvas) {
        Intrinsics.m151744j(canvas, "canvas");
        if (this.drawWasSkipped) {
            getHistogramReporter().m123151k();
        }
        BaseDivViewExtensionsKt.m121331K(this, canvas);
        super.dispatchDraw(canvas);
        if (this.drawWasSkipped) {
            getHistogramReporter().m123150j();
        }
    }

    @Override // android.view.View
    public void draw(Canvas canvas) {
        Intrinsics.m151744j(canvas, "canvas");
        this.drawWasSkipped = false;
        getHistogramReporter().m123151k();
        super.draw(canvas);
        getHistogramReporter().m123150j();
        this.drawWasSkipped = true;
    }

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
    @Override // com.yandex.div.core.DivViewFacade
    /* JADX INFO: renamed from: g */
    public void mo120087g(DivStatePath path, boolean temporary) {
        List list;
        Intrinsics.m151744j(path, "path");
        synchronized (this.monitor) {
            try {
                DivData divData = getDivData();
                DivData.State state = null;
                Object obj = null;
                state = null;
                if (divData != null && (list = divData.states) != null) {
                    for (Object obj2 : list) {
                        if (((DivData.State) obj2).stateId == path.getTopLevelStateId()) {
                            obj = obj2;
                            break;
                        }
                    }
                    state = (DivData.State) obj;
                }
                this.bulkActionsHandler.m121015e(state, path, temporary);
                Unit unit = Unit.f175455a;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Nullable
    public DivActionHandler getActionHandler() {
        return this.actionHandler;
    }

    @Nullable
    /* JADX INFO: renamed from: getBindOnAttachRunnable$div_release, reason: from getter */
    public SingleTimeOnAttachCallback getBindOnAttachRunnable() {
        return this.bindOnAttachRunnable;
    }

    @NotNull
    /* JADX INFO: renamed from: getBindingContext$div_release, reason: from getter */
    public BindingContext getBindingContext() {
        return this.bindingContext;
    }

    @Nullable
    /* JADX INFO: renamed from: getClearVariablesListener$div_release, reason: from getter */
    public ViewTreeObserver.OnPreDrawListener getClearVariablesListener() {
        return this.clearVariablesListener;
    }

    public boolean getComplexRebindInProgress$div_release() {
        RebindTask rebindTask = this.rebindTask;
        if (rebindTask != null) {
            return rebindTask.getRebindInProgress();
        }
        return false;
    }

    @Nullable
    public String getComponentName() {
        return getHistogramReporter().getComponent();
    }

    @NotNull
    public DivViewConfig getConfig() {
        DivViewConfig config = this.config;
        Intrinsics.m151743i(config, "config");
        return config;
    }

    @NotNull
    /* JADX INFO: renamed from: getContext$div_release, reason: from getter */
    public Div2Context getContext() {
        return this.context;
    }

    @Nullable
    public ReusableTokenList getCurrentRebindReusableList$div_release() {
        RebindTask rebindTask;
        if (getComplexRebindInProgress$div_release() && (rebindTask = this.rebindTask) != null) {
            return rebindTask.getReusableList();
        }
        return null;
    }

    @Nullable
    public DivViewState getCurrentState() {
        DivData divData = getDivData();
        if (divData == null) {
            return null;
        }
        DivViewState divViewStateM120564a = getDiv2Component().mo120162A().m120564a(getDataTag());
        List<DivData.State> list = divData.states;
        if ((list instanceof Collection) && list.isEmpty()) {
            return null;
        }
        for (DivData.State state : list) {
            if (divViewStateM120564a != null && state.stateId == divViewStateM120564a.m120596c()) {
                return divViewStateM120564a;
            }
        }
        return null;
    }

    public long getCurrentStateId() {
        return getStateId();
    }

    @NotNull
    public DivCustomContainerChildFactory getCustomContainerChildFactory$div_release() {
        DivCustomContainerChildFactory divCustomContainerChildFactoryMo120176i = getDiv2Component().mo120176i();
        Intrinsics.m151743i(divCustomContainerChildFactoryMo120176i, "div2Component.divCustomContainerChildFactory");
        return divCustomContainerChildFactoryMo120176i;
    }

    @NotNull
    public DivDataTag getDataTag() {
        return this.dataTag;
    }

    @NotNull
    /* JADX INFO: renamed from: getDiv2Component$div_release, reason: from getter */
    public Div2Component getDiv2Component() {
        return this.div2Component;
    }

    @Nullable
    public DivData getDivData() {
        return this.divData;
    }

    @NotNull
    public DivDataTag getDivTag() {
        return getDataTag();
    }

    @Nullable
    /* JADX INFO: renamed from: getDivTimerEventDispatcher$div_release, reason: from getter */
    public DivTimerEventDispatcher getDivTimerEventDispatcher() {
        return this.divTimerEventDispatcher;
    }

    @NotNull
    /* JADX INFO: renamed from: getDivTransitionHandler$div_release, reason: from getter */
    public DivTransitionHandler getDivTransitionHandler() {
        return this.divTransitionHandler;
    }

    @Override // com.yandex.div.core.DivViewFacade
    @NotNull
    public ExpressionResolver getExpressionResolver() {
        ExpressionResolver expressionResolverM120378c;
        ExpressionsRuntime expressionsRuntime = getExpressionsRuntime();
        return (expressionsRuntime == null || (expressionResolverM120378c = expressionsRuntime.getExpressionResolver()) == null) ? ExpressionResolver.f136345b : expressionResolverM120378c;
    }

    @Nullable
    /* JADX INFO: renamed from: getExpressionsRuntime$div_release, reason: from getter */
    public ExpressionsRuntime getExpressionsRuntime() {
        return this.expressionsRuntime;
    }

    @NotNull
    /* JADX INFO: renamed from: getInputFocusTracker$div_release, reason: from getter */
    public InputFocusTracker getInputFocusTracker() {
        return this.inputFocusTracker;
    }

    @NotNull
    public Map<String, Integer> getLayoutSizes$div_release() {
        return this.layoutSizes;
    }

    @NotNull
    public String getLogId() {
        String str;
        DivData divData = getDivData();
        return (divData == null || (str = divData.logId) == null) ? "" : str;
    }

    @NotNull
    public MediaReleaseViewVisitor getMediaReleaseViewVisitor$div_release() {
        return getViewComponent().mo120215j();
    }

    @NotNull
    public ExpressionResolver getOldExpressionResolver$div_release() {
        ExpressionResolver expressionResolverM120378c;
        ExpressionsRuntime expressionsRuntime = this.oldExpressionsRuntime;
        return (expressionsRuntime == null || (expressionResolverM120378c = expressionsRuntime.getExpressionResolver()) == null) ? ExpressionResolver.f136345b : expressionResolverM120378c;
    }

    @NotNull
    public DivDataTag getPrevDataTag() {
        return this.prevDataTag;
    }

    @NotNull
    public ReleaseViewVisitor getReleaseViewVisitor$div_release() {
        return getViewComponent().mo120213h();
    }

    /* JADX INFO: renamed from: getStateId$div_release, reason: from getter */
    public long getStateId() {
        return this.stateId;
    }

    @NotNull
    public Map<DivData, DivLayoutProviderVariablesHolder> getVariablesHolders$div_release() {
        return this.variablesHolders;
    }

    @Override // com.yandex.div.core.DivViewFacade
    @NotNull
    public Div2View getView() {
        return this;
    }

    @NotNull
    /* JADX INFO: renamed from: getViewComponent$div_release, reason: from getter */
    public Div2ViewComponent getViewComponent() {
        return this.viewComponent;
    }

    public boolean getVisualErrorsEnabled() {
        return getViewComponent().mo120209d().getEnabled();
    }

    /* JADX INFO: renamed from: h0 */
    public Div m120999h0() {
        DivData.State stateM120979n0;
        DivData divData = getDivData();
        if (divData == null || (stateM120979n0 = m120979n0(divData)) == null) {
            return null;
        }
        return stateM120979n0.com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode.TAG_DIV java.lang.String;
    }

    /* JADX INFO: renamed from: j0 */
    public boolean m121000j0(DivData data, DivDataTag tag) {
        Intrinsics.m151744j(tag, "tag");
        return m121001k0(data, getDivData(), tag);
    }

    /* JADX INFO: renamed from: k0 */
    public boolean m121001k0(DivData data, DivData oldDivData, DivDataTag tag) {
        Intrinsics.m151744j(tag, "tag");
        synchronized (this.monitor) {
            BindingEventReporter bindingEventReporterM122501a = this.bindingReporterProvider.m122501a(oldDivData, data);
            boolean zM120957B0 = false;
            if (data == null) {
                bindingEventReporterM122501a.mo122485x();
                return false;
            }
            if (getDivData() == data) {
                bindingEventReporterM122501a.mo122484g();
                return false;
            }
            Iterator it = this.persistentDivDataObservers.iterator();
            while (it.hasNext()) {
                ((PersistentDivDataObserver) it.next()).mo120349b();
            }
            SingleTimeOnAttachCallback bindOnAttachRunnable = getBindOnAttachRunnable();
            if (bindOnAttachRunnable != null) {
                bindOnAttachRunnable.m120809a();
            }
            getHistogramReporter().m123158r();
            DivData divData = getDivData();
            DivData divData2 = divData == null ? oldDivData : divData;
            m120985z0(data, tag);
            setDataTag$div_release(tag);
            for (DivData.State state : data.states) {
                DivPreloader divPreloaderMo120179l = getDiv2Component().mo120179l();
                Intrinsics.m151743i(divPreloaderMo120179l, "div2Component.preloader");
                DivPreloader.m120044i(divPreloaderMo120179l, state.com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode.TAG_DIV java.lang.String, getExpressionResolver(), null, 4, null);
            }
            boolean zM121220i = DivComparator.f132722a.m121220i(divData2, data, getStateId(), getOldExpressionResolver$div_release(), getExpressionResolver(), bindingEventReporterM122501a);
            if (divData2 == null || DivTransitionsKt.m121246a(data, getExpressionResolver())) {
                zM120957B0 = m120957B0(data, tag, bindingEventReporterM122501a);
            } else if (zM121220i || !this.complexRebindEnabled || !(getView().getChildAt(0) instanceof ViewGroup) || !m120969U(data, divData2, bindingEventReporterM122501a)) {
                if (zM121220i) {
                    m120977g0(data, false, bindingEventReporterM122501a);
                } else {
                    zM120957B0 = m120957B0(data, tag, bindingEventReporterM122501a);
                }
            }
            getDiv2Component().mo120166E().m121055a();
            m120978i0();
            this.oldExpressionsRuntime = getExpressionsRuntime();
            Iterator it2 = this.persistentDivDataObservers.iterator();
            while (it2.hasNext()) {
                ((PersistentDivDataObserver) it2.next()).mo120348a();
            }
            return zM120957B0;
        }
    }

    /* JADX INFO: renamed from: l0 */
    public void m121002l0(View view, DivAccessibility.Mode mode) {
        Intrinsics.m151744j(view, "view");
        Intrinsics.m151744j(mode, "mode");
        this.propagatedAccessibilityModes.put(view, mode);
    }

    /* JADX INFO: renamed from: m0 */
    public VariableMutationException m121003m0(String name, String value) {
        Variable variableMo120466a;
        Intrinsics.m151744j(name, "name");
        Intrinsics.m151744j(value, "value");
        VariableController variableController = getVariableController();
        if (variableController == null || (variableMo120466a = variableController.mo120466a(name)) == null) {
            VariableMutationException variableMutationException = new VariableMutationException("Variable '" + name + "' not defined!", null, 2, null);
            getViewComponent().mo120206a().m122383a(getDivTag(), getDivData()).m122380e(variableMutationException);
            return variableMutationException;
        }
        try {
            variableMo120466a.m122824l(value);
            return null;
        } catch (VariableMutationException e3) {
            VariableMutationException variableMutationException2 = new VariableMutationException("Variable '" + name + "' mutation failed!", e3);
            getViewComponent().mo120206a().m122383a(getDivTag(), getDivData()).m122380e(variableMutationException2);
            return variableMutationException2;
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        SingleTimeOnAttachCallback singleTimeOnAttachCallback = this.reportBindingResumedRunnable;
        if (singleTimeOnAttachCallback != null) {
            singleTimeOnAttachCallback.m120810b();
        }
        SingleTimeOnAttachCallback singleTimeOnAttachCallback2 = this.setActiveBindingRunnable;
        if (singleTimeOnAttachCallback2 != null) {
            singleTimeOnAttachCallback2.m120810b();
        }
        SingleTimeOnAttachCallback bindOnAttachRunnable = getBindOnAttachRunnable();
        if (bindOnAttachRunnable != null) {
            bindOnAttachRunnable.m120810b();
        }
        SingleTimeOnAttachCallback singleTimeOnAttachCallback3 = this.reportBindingFinishedRunnable;
        if (singleTimeOnAttachCallback3 != null) {
            singleTimeOnAttachCallback3.m120810b();
        }
        DivTimerEventDispatcher divTimerEventDispatcher = getDivTimerEventDispatcher();
        if (divTimerEventDispatcher != null) {
            divTimerEventDispatcher.m120609d(this);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        m120972X();
        DivTimerEventDispatcher divTimerEventDispatcher = getDivTimerEventDispatcher();
        if (divTimerEventDispatcher != null) {
            divTimerEventDispatcher.m120610e(this);
        }
    }

    @Override // com.yandex.div.internal.widget.FrameContainerLayout, android.view.ViewGroup, android.view.View
    protected void onLayout(boolean changed, int left, int top, int right, int bottom) {
        getHistogramReporter().m123153m();
        super.onLayout(changed, left, top, right, bottom);
        m121009x0();
        getHistogramReporter().m123152l();
    }

    @Override // com.yandex.div.internal.widget.FrameContainerLayout, android.view.View
    protected void onMeasure(int widthMeasureSpec, int heightMeasureSpec) {
        getHistogramReporter().m123155o();
        super.onMeasure(widthMeasureSpec, heightMeasureSpec);
        getHistogramReporter().m123154n();
    }

    /* JADX INFO: renamed from: p0 */
    public DivData.State m121004p0(DivData divData) {
        Intrinsics.m151744j(divData, "divData");
        return m120974a0(divData);
    }

    /* JADX INFO: renamed from: r0 */
    public void m121005r0(OverflowMenuSubscriber.Listener listener) {
        Intrinsics.m151744j(listener, "listener");
        synchronized (this.monitor) {
            this.overflowMenuListeners.add(listener);
        }
    }

    public void setActionHandler(@Nullable DivActionHandler divActionHandler) {
        this.actionHandler = divActionHandler;
    }

    public void setBindOnAttachRunnable$div_release(@Nullable SingleTimeOnAttachCallback singleTimeOnAttachCallback) {
        this.bindOnAttachRunnable = singleTimeOnAttachCallback;
    }

    public void setBindingContext$div_release(@NotNull BindingContext bindingContext) {
        Intrinsics.m151744j(bindingContext, "<set-?>");
        this.bindingContext = bindingContext;
    }

    public void setClearVariablesListener$div_release(@Nullable ViewTreeObserver.OnPreDrawListener onPreDrawListener) {
        this.clearVariablesListener = onPreDrawListener;
    }

    public void setComponentName(@Nullable String str) {
        getHistogramReporter().m123159u(str);
    }

    public void setConfig(@NotNull DivViewConfig viewConfig) {
        Intrinsics.m151744j(viewConfig, "viewConfig");
        this.config = viewConfig;
    }

    public void setDataTag$div_release(@NotNull DivDataTag value) {
        Intrinsics.m151744j(value, "value");
        setPrevDataTag$div_release(this.dataTag);
        this.dataTag = value;
        this.bindingProvider.m121208b(value, getDivData());
    }

    public void setDivData$div_release(@Nullable DivData divData) {
        this.divData = divData;
        m120955A0(this, null, null, 3, null);
        m120960D0();
        this.bindingProvider.m121208b(getDataTag(), this.divData);
    }

    public void setDivTimerEventDispatcher$div_release(@Nullable DivTimerEventDispatcher divTimerEventDispatcher) {
        this.divTimerEventDispatcher = divTimerEventDispatcher;
    }

    public void setExpressionsRuntime$div_release(@Nullable ExpressionsRuntime expressionsRuntime) {
        this.expressionsRuntime = expressionsRuntime;
    }

    public void setPrevDataTag$div_release(@NotNull DivDataTag divDataTag) {
        Intrinsics.m151744j(divDataTag, "<set-?>");
        this.prevDataTag = divDataTag;
    }

    public void setStateId$div_release(long j3) {
        this.stateId = j3;
    }

    public void setVisualErrorsEnabled(boolean z2) {
        getViewComponent().mo120209d().m122429e(z2);
    }

    /* JADX INFO: renamed from: t0 */
    public void m121006t0(long stateId, boolean temporary) {
        synchronized (this.monitor) {
            try {
                if (stateId != DivDataUtilsKt.m124463a(DivData.INSTANCE)) {
                    SingleTimeOnAttachCallback bindOnAttachRunnable = getBindOnAttachRunnable();
                    if (bindOnAttachRunnable != null) {
                        bindOnAttachRunnable.m120809a();
                    }
                    m120973Y(stateId, temporary);
                }
                Unit unit = Unit.f175455a;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: u0 */
    public Div m121007u0(View view) {
        Intrinsics.m151744j(view, "view");
        return (Div) this.viewToDivBindings.get(view);
    }

    /* JADX INFO: renamed from: v0 */
    public void m121008v0() {
        ExpressionResolver expressionResolverM120943b;
        DivVisibilityActionTracker divVisibilityActionTrackerMo120167F = getDiv2Component().mo120167F();
        Intrinsics.m151743i(divVisibilityActionTrackerMo120167F, "div2Component.visibilityActionTracker");
        for (Map.Entry entry : this.viewToDivBindings.entrySet()) {
            View view = (View) entry.getKey();
            Div div = (Div) entry.getValue();
            Intrinsics.m151743i(view, "view");
            BindingContext bindingContextM121346U = BaseDivViewExtensionsKt.m121346U(view);
            if (bindingContextM121346U != null && (expressionResolverM120943b = bindingContextM121346U.getExpressionResolver()) != null) {
                if (ViewCompat.m27908Y(view)) {
                    Intrinsics.m151743i(div, "div");
                    DivVisibilityActionTracker.m121167v(divVisibilityActionTrackerMo120167F, this, expressionResolverM120943b, view, div, null, 16, null);
                } else {
                    Intrinsics.m151743i(div, "div");
                    DivVisibilityActionTracker.m121167v(divVisibilityActionTrackerMo120167F, this, expressionResolverM120943b, null, div, null, 16, null);
                }
            }
        }
    }

    /* JADX INFO: renamed from: x0 */
    public void m121009x0() {
        List list;
        DivData divData = getDivData();
        DivData.State state = null;
        Object obj = null;
        state = null;
        if (divData != null && (list = divData.states) != null) {
            for (Object obj2 : list) {
                if (((DivData.State) obj2).stateId == getStateId()) {
                    obj = obj2;
                    break;
                }
            }
            state = (DivData.State) obj;
        }
        if (state != null) {
            m120983w0(state);
        }
        m121008v0();
    }

    /* JADX INFO: renamed from: y0 */
    public Div m121010y0(View view) {
        Intrinsics.m151744j(view, "view");
        return (Div) this.viewToDivBindings.remove(view);
    }
}
