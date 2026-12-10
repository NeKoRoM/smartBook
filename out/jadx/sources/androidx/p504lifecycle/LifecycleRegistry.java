package androidx.p504lifecycle;

import androidx.arch.core.internal.FastSafeIterableMap;
import androidx.arch.core.internal.SafeIterableMap;
import androidx.core.app.NotificationCompat;
import com.json.C13832nb;
import com.json.mediationsdk.utils.IronSourceConstants;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.StateFlowKt;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(m150670d1 = {"\u0000j\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\b\u0016\u0018\u0000 \f2\u00020\u0001:\u0002ABB\u0019\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007B\u0011\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0006\u0010\bJ\u0017\u0010\f\u001a\u00020\u000b2\u0006\u0010\n\u001a\u00020\tH\u0002¢\u0006\u0004\b\f\u0010\rJ\u0017\u0010\u0010\u001a\u00020\t2\u0006\u0010\u000f\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u0010\u0010\u0011J\u000f\u0010\u0012\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\u0012\u0010\u0013J\u0017\u0010\u0015\u001a\u00020\u000b2\u0006\u0010\u0014\u001a\u00020\tH\u0002¢\u0006\u0004\b\u0015\u0010\rJ\u0017\u0010\u0017\u001a\u00020\u000b2\u0006\u0010\u0016\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\u0017\u0010\bJ\u0017\u0010\u0018\u001a\u00020\u000b2\u0006\u0010\u0016\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\u0018\u0010\bJ\u000f\u0010\u0019\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\u0019\u0010\u0013J\u0017\u0010\u001c\u001a\u00020\u000b2\u0006\u0010\u001b\u001a\u00020\u001aH\u0002¢\u0006\u0004\b\u001c\u0010\u001dJ\u0017\u0010 \u001a\u00020\u000b2\u0006\u0010\u001f\u001a\u00020\u001eH\u0016¢\u0006\u0004\b \u0010!J\u0017\u0010\"\u001a\u00020\u000b2\u0006\u0010\u000f\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\"\u0010#J\u0017\u0010$\u001a\u00020\u000b2\u0006\u0010\u000f\u001a\u00020\u000eH\u0016¢\u0006\u0004\b$\u0010#R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b%\u0010&R\"\u0010+\u001a\u000e\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020(0'8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b)\u0010*R\u0016\u0010\u0014\u001a\u00020\t8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b$\u0010,R\u001a\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00020-8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0018\u0010.R\u0016\u00101\u001a\u00020/8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0010\u00100R\u0016\u00102\u001a\u00020\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001c\u0010&R\u0016\u00103\u001a\u00020\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0017\u0010&R&\u00107\u001a\u0012\u0012\u0004\u0012\u00020\t04j\b\u0012\u0004\u0012\u00020\t`58\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b \u00106R\u001a\u0010;\u001a\b\u0012\u0004\u0012\u00020\t088\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b9\u0010:R\u0014\u0010=\u001a\u00020\u00048BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b9\u0010<R$\u0010@\u001a\u00020\t2\u0006\u0010\u0014\u001a\u00020\t8V@VX\u0096\u000e¢\u0006\f\u001a\u0004\b%\u0010>\"\u0004\b?\u0010\r¨\u0006C"}, m150671d2 = {"Landroidx/lifecycle/LifecycleRegistry;", "Landroidx/lifecycle/Lifecycle;", "Landroidx/lifecycle/LifecycleOwner;", IronSourceConstants.EVENTS_PROVIDER, "", "enforceMainThread", "<init>", "(Landroidx/lifecycle/LifecycleOwner;Z)V", "(Landroidx/lifecycle/LifecycleOwner;)V", "Landroidx/lifecycle/Lifecycle$State;", "next", "", CampaignEx.JSON_KEY_AD_K, "(Landroidx/lifecycle/Lifecycle$State;)V", "Landroidx/lifecycle/LifecycleObserver;", "observer", "f", "(Landroidx/lifecycle/LifecycleObserver;)Landroidx/lifecycle/Lifecycle$State;", "l", "()V", "state", "m", "lifecycleOwner", "h", "e", "o", "", "methodName", "g", "(Ljava/lang/String;)V", "Landroidx/lifecycle/Lifecycle$Event;", NotificationCompat.CATEGORY_EVENT, "i", "(Landroidx/lifecycle/Lifecycle$Event;)V", "a", "(Landroidx/lifecycle/LifecycleObserver;)V", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Z", "Landroidx/arch/core/internal/FastSafeIterableMap;", "Landroidx/lifecycle/LifecycleRegistry$ObserverWithState;", "c", "Landroidx/arch/core/internal/FastSafeIterableMap;", "observerMap", "Landroidx/lifecycle/Lifecycle$State;", "Ljava/lang/ref/WeakReference;", "Ljava/lang/ref/WeakReference;", "", "I", "addingObserverCounter", "handlingEvent", "newEventOccurred", "Ljava/util/ArrayList;", "Lkotlin/collections/ArrayList;", "Ljava/util/ArrayList;", "parentStates", "Lkotlinx/coroutines/flow/MutableStateFlow;", "j", "Lkotlinx/coroutines/flow/MutableStateFlow;", "_currentStateFlow", "()Z", "isSynced", "()Landroidx/lifecycle/Lifecycle$State;", C13832nb.f102296q, "currentState", "Companion", "ObserverWithState", "lifecycle-runtime_release"}, m150672k = 1, m150673mv = {1, 8, 0}, m150675xi = 48)
public class LifecycleRegistry extends Lifecycle {

    /* JADX INFO: renamed from: k, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private final boolean enforceMainThread;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private FastSafeIterableMap observerMap;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    private Lifecycle.State state;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    private final WeakReference lifecycleOwner;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    private int addingObserverCounter;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    private boolean handlingEvent;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    private boolean newEventOccurred;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    private ArrayList parentStates;

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    private final MutableStateFlow _currentStateFlow;

    @Metadata(m150670d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J!\u0010\u0007\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\u0006\u001a\u0004\u0018\u00010\u0004H\u0001¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, m150671d2 = {"Landroidx/lifecycle/LifecycleRegistry$Companion;", "", "<init>", "()V", "Landroidx/lifecycle/Lifecycle$State;", "state1", "state2", "a", "(Landroidx/lifecycle/Lifecycle$State;Landroidx/lifecycle/Lifecycle$State;)Landroidx/lifecycle/Lifecycle$State;", "lifecycle-runtime_release"}, m150672k = 1, m150673mv = {1, 8, 0}, m150675xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: renamed from: a */
        public final Lifecycle.State m31362a(Lifecycle.State state1, Lifecycle.State state2) {
            Intrinsics.m151744j(state1, "state1");
            return (state2 == null || state2.compareTo(state1) >= 0) ? state1 : state2;
        }
    }

    /* JADX INFO: loaded from: classes10.dex */
    @Metadata(m150670d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0000\u0018\u00002\u00020\u0001B\u0019\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u001f\u0010\r\u001a\u00020\f2\b\u0010\t\u001a\u0004\u0018\u00010\b2\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\r\u0010\u000eR\"\u0010\u0014\u001a\u00020\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\r\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011\"\u0004\b\u0012\u0010\u0013R\"\u0010\u001b\u001a\u00020\u00158\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0010\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018\"\u0004\b\u0019\u0010\u001a¨\u0006\u001c"}, m150671d2 = {"Landroidx/lifecycle/LifecycleRegistry$ObserverWithState;", "", "Landroidx/lifecycle/LifecycleObserver;", "observer", "Landroidx/lifecycle/Lifecycle$State;", "initialState", "<init>", "(Landroidx/lifecycle/LifecycleObserver;Landroidx/lifecycle/Lifecycle$State;)V", "Landroidx/lifecycle/LifecycleOwner;", "owner", "Landroidx/lifecycle/Lifecycle$Event;", NotificationCompat.CATEGORY_EVENT, "", "a", "(Landroidx/lifecycle/LifecycleOwner;Landroidx/lifecycle/Lifecycle$Event;)V", "Landroidx/lifecycle/Lifecycle$State;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "()Landroidx/lifecycle/Lifecycle$State;", "setState", "(Landroidx/lifecycle/Lifecycle$State;)V", "state", "Landroidx/lifecycle/LifecycleEventObserver;", "Landroidx/lifecycle/LifecycleEventObserver;", "getLifecycleObserver", "()Landroidx/lifecycle/LifecycleEventObserver;", "setLifecycleObserver", "(Landroidx/lifecycle/LifecycleEventObserver;)V", "lifecycleObserver", "lifecycle-runtime_release"}, m150672k = 1, m150673mv = {1, 8, 0}, m150675xi = 48)
    public static final class ObserverWithState {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata */
        private Lifecycle.State state;

        /* JADX INFO: renamed from: b, reason: from kotlin metadata */
        private LifecycleEventObserver lifecycleObserver;

        public ObserverWithState(LifecycleObserver lifecycleObserver, Lifecycle.State initialState) {
            Intrinsics.m151744j(initialState, "initialState");
            Intrinsics.m151741g(lifecycleObserver);
            this.lifecycleObserver = Lifecycling.m31371f(lifecycleObserver);
            this.state = initialState;
        }

        /* JADX INFO: renamed from: a */
        public final void m31363a(LifecycleOwner owner, Lifecycle.Event event) {
            Intrinsics.m151744j(event, "event");
            Lifecycle.State stateM31334c = event.m31334c();
            this.state = LifecycleRegistry.INSTANCE.m31362a(this.state, stateM31334c);
            LifecycleEventObserver lifecycleEventObserver = this.lifecycleObserver;
            Intrinsics.m151741g(owner);
            lifecycleEventObserver.onStateChanged(owner, event);
            this.state = stateM31334c;
        }

        /* JADX INFO: renamed from: b, reason: from getter */
        public final Lifecycle.State getState() {
            return this.state;
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public LifecycleRegistry(LifecycleOwner provider) {
        this(provider, true);
        Intrinsics.m151744j(provider, "provider");
    }

    private LifecycleRegistry(LifecycleOwner lifecycleOwner, boolean z2) {
        this.enforceMainThread = z2;
        this.observerMap = new FastSafeIterableMap();
        Lifecycle.State state = Lifecycle.State.INITIALIZED;
        this.state = state;
        this.parentStates = new ArrayList();
        this.lifecycleOwner = new WeakReference(lifecycleOwner);
        this._currentStateFlow = StateFlowKt.m159308a(state);
    }

    /* JADX INFO: renamed from: e */
    private final void m31351e(LifecycleOwner lifecycleOwner) {
        Iterator itDescendingIterator = this.observerMap.descendingIterator();
        Intrinsics.m151743i(itDescendingIterator, "observerMap.descendingIterator()");
        while (itDescendingIterator.hasNext() && !this.newEventOccurred) {
            Map.Entry entry = (Map.Entry) itDescendingIterator.next();
            Intrinsics.m151743i(entry, "next()");
            LifecycleObserver lifecycleObserver = (LifecycleObserver) entry.getKey();
            ObserverWithState observerWithState = (ObserverWithState) entry.getValue();
            while (observerWithState.getState().compareTo(this.state) > 0 && !this.newEventOccurred && this.observerMap.contains(lifecycleObserver)) {
                Lifecycle.Event eventM31335a = Lifecycle.Event.INSTANCE.m31335a(observerWithState.getState());
                if (eventM31335a == null) {
                    throw new IllegalStateException("no event down from " + observerWithState.getState());
                }
                m31358m(eventM31335a.m31334c());
                observerWithState.m31363a(lifecycleOwner, eventM31335a);
                m31357l();
            }
        }
    }

    /* JADX INFO: renamed from: f */
    private final Lifecycle.State m31352f(LifecycleObserver observer) {
        ObserverWithState observerWithState;
        Map.Entry entryM1965k = this.observerMap.m1965k(observer);
        Lifecycle.State state = null;
        Lifecycle.State state2 = (entryM1965k == null || (observerWithState = (ObserverWithState) entryM1965k.getValue()) == null) ? null : observerWithState.getState();
        if (!this.parentStates.isEmpty()) {
            ArrayList arrayList = this.parentStates;
            state = (Lifecycle.State) arrayList.get(arrayList.size() - 1);
        }
        Companion companion = INSTANCE;
        return companion.m31362a(companion.m31362a(this.state, state2), state);
    }

    /* JADX INFO: renamed from: g */
    private final void m31353g(String methodName) {
        if (!this.enforceMainThread || LifecycleRegistry_androidKt.m31365a()) {
            return;
        }
        throw new IllegalStateException(("Method " + methodName + " must be called on the main thread").toString());
    }

    /* JADX INFO: renamed from: h */
    private final void m31354h(LifecycleOwner lifecycleOwner) {
        SafeIterableMap.IteratorWithAdditions iteratorWithAdditionsM1967e = this.observerMap.m1967e();
        Intrinsics.m151743i(iteratorWithAdditionsM1967e, "observerMap.iteratorWithAdditions()");
        while (iteratorWithAdditionsM1967e.hasNext() && !this.newEventOccurred) {
            Map.Entry next = iteratorWithAdditionsM1967e.next();
            LifecycleObserver lifecycleObserver = (LifecycleObserver) next.getKey();
            ObserverWithState observerWithState = (ObserverWithState) next.getValue();
            while (observerWithState.getState().compareTo(this.state) < 0 && !this.newEventOccurred && this.observerMap.contains(lifecycleObserver)) {
                m31358m(observerWithState.getState());
                Lifecycle.Event eventM31336b = Lifecycle.Event.INSTANCE.m31336b(observerWithState.getState());
                if (eventM31336b == null) {
                    throw new IllegalStateException("no event up from " + observerWithState.getState());
                }
                observerWithState.m31363a(lifecycleOwner, eventM31336b);
                m31357l();
            }
        }
    }

    /* JADX INFO: renamed from: j */
    private final boolean m31355j() {
        if (this.observerMap.size() == 0) {
            return true;
        }
        Map.Entry entryM1966b = this.observerMap.m1966b();
        Intrinsics.m151741g(entryM1966b);
        Lifecycle.State state = ((ObserverWithState) entryM1966b.getValue()).getState();
        Map.Entry entryM1968f = this.observerMap.m1968f();
        Intrinsics.m151741g(entryM1968f);
        Lifecycle.State state2 = ((ObserverWithState) entryM1968f.getValue()).getState();
        return state == state2 && this.state == state2;
    }

    /* JADX INFO: renamed from: k */
    private final void m31356k(Lifecycle.State next) {
        Lifecycle.State state = this.state;
        if (state == next) {
            return;
        }
        if (state == Lifecycle.State.INITIALIZED && next == Lifecycle.State.DESTROYED) {
            throw new IllegalStateException(("State must be at least CREATED to move to " + next + ", but was " + this.state + " in component " + this.lifecycleOwner.get()).toString());
        }
        this.state = next;
        if (this.handlingEvent || this.addingObserverCounter != 0) {
            this.newEventOccurred = true;
            return;
        }
        this.handlingEvent = true;
        m31359o();
        this.handlingEvent = false;
        if (this.state == Lifecycle.State.DESTROYED) {
            this.observerMap = new FastSafeIterableMap();
        }
    }

    /* JADX INFO: renamed from: l */
    private final void m31357l() {
        ArrayList arrayList = this.parentStates;
        arrayList.remove(arrayList.size() - 1);
    }

    /* JADX INFO: renamed from: m */
    private final void m31358m(Lifecycle.State state) {
        this.parentStates.add(state);
    }

    /* JADX INFO: renamed from: o */
    private final void m31359o() {
        LifecycleOwner lifecycleOwner = (LifecycleOwner) this.lifecycleOwner.get();
        if (lifecycleOwner == null) {
            throw new IllegalStateException("LifecycleOwner of this LifecycleRegistry is already garbage collected. It is too late to change lifecycle state.");
        }
        while (!m31355j()) {
            this.newEventOccurred = false;
            Lifecycle.State state = this.state;
            Map.Entry entryM1966b = this.observerMap.m1966b();
            Intrinsics.m151741g(entryM1966b);
            if (state.compareTo(((ObserverWithState) entryM1966b.getValue()).getState()) < 0) {
                m31351e(lifecycleOwner);
            }
            Map.Entry entryM1968f = this.observerMap.m1968f();
            if (!this.newEventOccurred && entryM1968f != null && this.state.compareTo(((ObserverWithState) entryM1968f.getValue()).getState()) > 0) {
                m31354h(lifecycleOwner);
            }
        }
        this.newEventOccurred = false;
        this._currentStateFlow.setValue(getState());
    }

    @Override // androidx.p504lifecycle.Lifecycle
    /* JADX INFO: renamed from: a */
    public void mo31327a(LifecycleObserver observer) {
        LifecycleOwner lifecycleOwner;
        Intrinsics.m151744j(observer, "observer");
        m31353g("addObserver");
        Lifecycle.State state = this.state;
        Lifecycle.State state2 = Lifecycle.State.DESTROYED;
        if (state != state2) {
            state2 = Lifecycle.State.INITIALIZED;
        }
        ObserverWithState observerWithState = new ObserverWithState(observer, state2);
        if (((ObserverWithState) this.observerMap.mo1963h(observer, observerWithState)) == null && (lifecycleOwner = (LifecycleOwner) this.lifecycleOwner.get()) != null) {
            boolean z2 = this.addingObserverCounter != 0 || this.handlingEvent;
            Lifecycle.State stateM31352f = m31352f(observer);
            this.addingObserverCounter++;
            while (observerWithState.getState().compareTo(stateM31352f) < 0 && this.observerMap.contains(observer)) {
                m31358m(observerWithState.getState());
                Lifecycle.Event eventM31336b = Lifecycle.Event.INSTANCE.m31336b(observerWithState.getState());
                if (eventM31336b == null) {
                    throw new IllegalStateException("no event up from " + observerWithState.getState());
                }
                observerWithState.m31363a(lifecycleOwner, eventM31336b);
                m31357l();
                stateM31352f = m31352f(observer);
            }
            if (!z2) {
                m31359o();
            }
            this.addingObserverCounter--;
        }
    }

    @Override // androidx.p504lifecycle.Lifecycle
    /* JADX INFO: renamed from: b, reason: from getter */
    public Lifecycle.State getState() {
        return this.state;
    }

    @Override // androidx.p504lifecycle.Lifecycle
    /* JADX INFO: renamed from: d */
    public void mo31330d(LifecycleObserver observer) {
        Intrinsics.m151744j(observer, "observer");
        m31353g("removeObserver");
        this.observerMap.mo1964j(observer);
    }

    /* JADX INFO: renamed from: i */
    public void m31360i(Lifecycle.Event event) {
        Intrinsics.m151744j(event, "event");
        m31353g("handleLifecycleEvent");
        m31356k(event.m31334c());
    }

    /* JADX INFO: renamed from: n */
    public void m31361n(Lifecycle.State state) {
        Intrinsics.m151744j(state, "state");
        m31353g("setCurrentState");
        m31356k(state);
    }
}
