package androidx.compose.p005ui.platform;

import android.content.ContentResolver;
import android.content.Context;
import android.database.ContentObserver;
import android.net.Uri;
import android.os.Handler;
import android.os.Looper;
import android.provider.Settings;
import android.view.View;
import android.view.ViewParent;
import androidx.compose.p005ui.MotionDurationScale;
import androidx.compose.p005ui.R;
import androidx.compose.p005ui.internal.InlineClassHelperKt;
import androidx.compose.runtime.CompositionContext;
import androidx.compose.runtime.MonotonicFrameClock;
import androidx.compose.runtime.PausableMonotonicFrameClock;
import androidx.compose.runtime.Recomposer;
import androidx.core.os.HandlerCompat;
import androidx.p504lifecycle.Lifecycle;
import androidx.p504lifecycle.LifecycleEventObserver;
import androidx.p504lifecycle.LifecycleOwner;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.KotlinNothingValueException;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.ContinuationInterceptor;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.channels.Channel;
import kotlinx.coroutines.channels.ChannelKt;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.SharingStarted;
import kotlinx.coroutines.flow.StateFlow;

/* JADX INFO: loaded from: classes12.dex */
@Metadata(m150670d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010%\n\u0002\b\u0011\u001a\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0001*\u00020\u0000¢\u0006\u0004\b\u0002\u0010\u0003\u001a\u001d\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\b\u0010\t\u001a)\u0010\u000f\u001a\u00020\u000e*\u00020\u00002\b\b\u0002\u0010\u000b\u001a\u00020\n2\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\fH\u0007¢\u0006\u0004\b\u000f\u0010\u0010\"&\u0010\u0014\u001a\u0014\u0012\u0004\u0012\u00020\u0004\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00070\u00060\u00118\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010\u0013\",\u0010\u0019\u001a\u0004\u0018\u00010\u0001*\u00020\u00002\b\u0010\u0015\u001a\u0004\u0018\u00010\u00018F@FX\u0086\u000e¢\u0006\f\u001a\u0004\b\u0016\u0010\u0003\"\u0004\b\u0017\u0010\u0018\"\u0018\u0010\u001c\u001a\u00020\u0000*\u00020\u00008BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u001a\u0010\u001b\"\u001e\u0010!\u001a\u00020\u000e*\u00020\u00008@X\u0080\u0004¢\u0006\f\u0012\u0004\b\u001f\u0010 \u001a\u0004\b\u001d\u0010\u001e¨\u0006\""}, m150671d2 = {"Landroid/view/View;", "Landroidx/compose/runtime/CompositionContext;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "(Landroid/view/View;)Landroidx/compose/runtime/CompositionContext;", "Landroid/content/Context;", "applicationContext", "Lkotlinx/coroutines/flow/StateFlow;", "", "e", "(Landroid/content/Context;)Lkotlinx/coroutines/flow/StateFlow;", "Lkotlin/coroutines/CoroutineContext;", "coroutineContext", "Landroidx/lifecycle/Lifecycle;", "lifecycle", "Landroidx/compose/runtime/Recomposer;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(Landroid/view/View;Lkotlin/coroutines/CoroutineContext;Landroidx/lifecycle/Lifecycle;)Landroidx/compose/runtime/Recomposer;", "", "a", "Ljava/util/Map;", "animationScale", "value", "f", "i", "(Landroid/view/View;Landroidx/compose/runtime/CompositionContext;)V", "compositionContext", "g", "(Landroid/view/View;)Landroid/view/View;", "contentChild", "h", "(Landroid/view/View;)Landroidx/compose/runtime/Recomposer;", "getWindowRecomposer$annotations", "(Landroid/view/View;)V", "windowRecomposer", "ui_release"}, m150672k = 2, m150673mv = {1, 8, 0}, m150675xi = 48)
@SourceDebugExtension
public final class WindowRecomposer_androidKt {

    /* JADX INFO: renamed from: a */
    private static final Map f29349a = new LinkedHashMap();

    /* JADX INFO: renamed from: b */
    public static final Recomposer m21457b(final View view, CoroutineContext coroutineContext, Lifecycle lifecycle) {
        final PausableMonotonicFrameClock pausableMonotonicFrameClock;
        if (coroutineContext.get(ContinuationInterceptor.INSTANCE) == null || coroutineContext.get(MonotonicFrameClock.INSTANCE) == null) {
            coroutineContext = AndroidUiDispatcher.INSTANCE.m21122a().plus(coroutineContext);
        }
        MonotonicFrameClock monotonicFrameClock = (MonotonicFrameClock) coroutineContext.get(MonotonicFrameClock.INSTANCE);
        if (monotonicFrameClock != null) {
            PausableMonotonicFrameClock pausableMonotonicFrameClock2 = new PausableMonotonicFrameClock(monotonicFrameClock);
            pausableMonotonicFrameClock2.m15349f();
            pausableMonotonicFrameClock = pausableMonotonicFrameClock2;
        } else {
            pausableMonotonicFrameClock = null;
        }
        final Ref.ObjectRef objectRef = new Ref.ObjectRef();
        CoroutineContext motionDurationScaleImpl = (MotionDurationScale) coroutineContext.get(MotionDurationScale.INSTANCE);
        if (motionDurationScaleImpl == null) {
            motionDurationScaleImpl = new MotionDurationScaleImpl();
            objectRef.f175969b = motionDurationScaleImpl;
        }
        CoroutineContext coroutineContextPlus = coroutineContext.plus(pausableMonotonicFrameClock != null ? pausableMonotonicFrameClock : EmptyCoroutineContext.f175698b).plus(motionDurationScaleImpl);
        final Recomposer recomposer = new Recomposer(coroutineContextPlus);
        recomposer.m15503w0();
        final CoroutineScope coroutineScopeM158407a = CoroutineScopeKt.m158407a(coroutineContextPlus);
        if (lifecycle == null) {
            LifecycleOwner lifecycleOwnerM31491a = androidx.p504lifecycle.View.m31491a(view);
            lifecycle = lifecycleOwnerM31491a != null ? lifecycleOwnerM31491a.getLifecycle() : null;
        }
        if (lifecycle != null) {
            view.addOnAttachStateChangeListener(new View.OnAttachStateChangeListener() { // from class: androidx.compose.ui.platform.WindowRecomposer_androidKt$createLifecycleAwareWindowRecomposer$1
                @Override // android.view.View.OnAttachStateChangeListener
                public void onViewAttachedToWindow(View v2) {
                }

                @Override // android.view.View.OnAttachStateChangeListener
                public void onViewDetachedFromWindow(View v2) {
                    view.removeOnAttachStateChangeListener(this);
                    recomposer.m15498h0();
                }
            });
            lifecycle.mo31327a(new LifecycleEventObserver() { // from class: androidx.compose.ui.platform.WindowRecomposer_androidKt$createLifecycleAwareWindowRecomposer$2

                /* JADX INFO: renamed from: androidx.compose.ui.platform.WindowRecomposer_androidKt$createLifecycleAwareWindowRecomposer$2$WhenMappings */
                /* JADX INFO: loaded from: classes12.dex */
                @Metadata(m150672k = 3, m150673mv = {1, 8, 0}, m150675xi = 48)
                public /* synthetic */ class WhenMappings {

                    /* JADX INFO: renamed from: a */
                    public static final /* synthetic */ int[] f29357a;

                    static {
                        int[] iArr = new int[Lifecycle.Event.values().length];
                        try {
                            iArr[Lifecycle.Event.ON_CREATE.ordinal()] = 1;
                        } catch (NoSuchFieldError unused) {
                        }
                        try {
                            iArr[Lifecycle.Event.ON_START.ordinal()] = 2;
                        } catch (NoSuchFieldError unused2) {
                        }
                        try {
                            iArr[Lifecycle.Event.ON_STOP.ordinal()] = 3;
                        } catch (NoSuchFieldError unused3) {
                        }
                        try {
                            iArr[Lifecycle.Event.ON_DESTROY.ordinal()] = 4;
                        } catch (NoSuchFieldError unused4) {
                        }
                        try {
                            iArr[Lifecycle.Event.ON_PAUSE.ordinal()] = 5;
                        } catch (NoSuchFieldError unused5) {
                        }
                        try {
                            iArr[Lifecycle.Event.ON_RESUME.ordinal()] = 6;
                        } catch (NoSuchFieldError unused6) {
                        }
                        try {
                            iArr[Lifecycle.Event.ON_ANY.ordinal()] = 7;
                        } catch (NoSuchFieldError unused7) {
                        }
                        f29357a = iArr;
                    }
                }

                @Override // androidx.p504lifecycle.LifecycleEventObserver
                public void onStateChanged(LifecycleOwner source, Lifecycle.Event event) {
                    int i3 = WhenMappings.f29357a[event.ordinal()];
                    if (i3 == 1) {
                        BuildersKt__Builders_commonKt.m158294d(coroutineScopeM158407a, null, CoroutineStart.UNDISPATCHED, new C1692x149b840a(objectRef, recomposer, source, this, view, null), 1, null);
                        return;
                    }
                    if (i3 == 2) {
                        PausableMonotonicFrameClock pausableMonotonicFrameClock3 = pausableMonotonicFrameClock;
                        if (pausableMonotonicFrameClock3 != null) {
                            pausableMonotonicFrameClock3.m15350h();
                        }
                        recomposer.m15496J0();
                        return;
                    }
                    if (i3 == 3) {
                        recomposer.m15503w0();
                    } else {
                        if (i3 != 4) {
                            return;
                        }
                        recomposer.m15498h0();
                    }
                }
            });
            return recomposer;
        }
        InlineClassHelperKt.m19570c("ViewTreeLifecycleOwner not found from " + view);
        throw new KotlinNothingValueException();
    }

    /* JADX INFO: renamed from: c */
    public static /* synthetic */ Recomposer m21458c(View view, CoroutineContext coroutineContext, Lifecycle lifecycle, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            coroutineContext = EmptyCoroutineContext.f175698b;
        }
        if ((i3 & 2) != 0) {
            lifecycle = null;
        }
        return m21457b(view, coroutineContext, lifecycle);
    }

    /* JADX INFO: renamed from: d */
    public static final CompositionContext m21459d(View view) {
        CompositionContext compositionContextM21461f = m21461f(view);
        if (compositionContextM21461f != null) {
            return compositionContextM21461f;
        }
        for (ViewParent parent = view.getParent(); compositionContextM21461f == null && (parent instanceof View); parent = parent.getParent()) {
            compositionContextM21461f = m21461f((View) parent);
        }
        return compositionContextM21461f;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Type inference failed for: r5v1, types: [androidx.compose.ui.platform.WindowRecomposer_androidKt$getAnimationScaleFlowFor$1$1$contentObserver$1] */
    /* JADX INFO: renamed from: e */
    public static final StateFlow m21460e(Context context) {
        StateFlow stateFlow;
        Map map = f29349a;
        synchronized (map) {
            try {
                Object objM159094Z = map.get(context);
                if (objM159094Z == null) {
                    ContentResolver contentResolver = context.getContentResolver();
                    Uri uriFor = Settings.Global.getUriFor("animator_duration_scale");
                    final Channel channelM158891b = ChannelKt.m158891b(-1, null, null, 6, null);
                    final Handler handlerM27433a = HandlerCompat.m27433a(Looper.getMainLooper());
                    objM159094Z = FlowKt.m159094Z(FlowKt.m159074F(new WindowRecomposer_androidKt$getAnimationScaleFlowFor$1$1$1(contentResolver, uriFor, new ContentObserver(handlerM27433a) { // from class: androidx.compose.ui.platform.WindowRecomposer_androidKt$getAnimationScaleFlowFor$1$1$contentObserver$1
                        @Override // android.database.ContentObserver
                        public void onChange(boolean selfChange, Uri uri) {
                            channelM158891b.mo147629A(Unit.f175455a);
                        }
                    }, channelM158891b, context, null)), CoroutineScopeKt.m158408b(), SharingStarted.Companion.m159295b(SharingStarted.INSTANCE, 0L, 0L, 3, null), Float.valueOf(Settings.Global.getFloat(context.getContentResolver(), "animator_duration_scale", 1.0f)));
                    map.put(context, objM159094Z);
                }
                stateFlow = (StateFlow) objM159094Z;
            } catch (Throwable th) {
                throw th;
            }
        }
        return stateFlow;
    }

    /* JADX INFO: renamed from: f */
    public static final CompositionContext m21461f(View view) {
        Object tag = view.getTag(R.id.f25961G);
        if (tag instanceof CompositionContext) {
            return (CompositionContext) tag;
        }
        return null;
    }

    /* JADX INFO: renamed from: g */
    private static final View m21462g(View view) {
        Object parent = view.getParent();
        while (parent instanceof View) {
            View view2 = (View) parent;
            if (view2.getId() == 16908290) {
                return view;
            }
            parent = view2.getParent();
            view = view2;
        }
        return view;
    }

    /* JADX INFO: renamed from: h */
    public static final Recomposer m21463h(View view) {
        if (!view.isAttachedToWindow()) {
            InlineClassHelperKt.m19569b("Cannot locate windowRecomposer; View " + view + " is not attached to a window");
        }
        View viewM21462g = m21462g(view);
        CompositionContext compositionContextM21461f = m21461f(viewM21462g);
        if (compositionContextM21461f == null) {
            return WindowRecomposerPolicy.f29342a.m21455a(viewM21462g);
        }
        if (compositionContextM21461f instanceof Recomposer) {
            return (Recomposer) compositionContextM21461f;
        }
        throw new IllegalStateException("root viewTreeParentCompositionContext is not a Recomposer");
    }

    /* JADX INFO: renamed from: i */
    public static final void m21464i(View view, CompositionContext compositionContext) {
        view.setTag(R.id.f25961G, compositionContext);
    }
}
