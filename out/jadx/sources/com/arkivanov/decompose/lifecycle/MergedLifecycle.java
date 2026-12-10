package com.arkivanov.decompose.lifecycle;

import com.arkivanov.decompose.InternalDecomposeApi;
import com.arkivanov.essenty.lifecycle.Lifecycle;
import com.arkivanov.essenty.lifecycle.LifecycleRegistry;
import com.arkivanov.essenty.lifecycle.LifecycleRegistryExtKt;
import com.arkivanov.essenty.lifecycle.LifecycleRegistryKt;
import com.json.C14170v8;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.comparisons.ComparisonsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: classes4.dex */
@InternalDecomposeApi
@Metadata(m150670d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\t\b\u0007\u0018\u00002\u00020\u0001:\u0001\u001bB!\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0001\u0012\u0006\u0010\u0005\u001a\u00020\u0001¢\u0006\u0004\b\u0006\u0010\u0007B\u0019\b\u0016\u0012\u0006\u0010\u0004\u001a\u00020\u0001\u0012\u0006\u0010\u0005\u001a\u00020\u0001¢\u0006\u0004\b\u0006\u0010\bJ\u0017\u0010\f\u001a\u00020\u000b2\u0006\u0010\n\u001a\u00020\tH\u0002¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000e\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0010\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\u0010\u0010\u000fJ\u000f\u0010\u0011\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\u0011\u0010\u000fJ\u000f\u0010\u0012\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\u0012\u0010\u000fJ\u0018\u0010\u0015\u001a\u00020\u000b2\u0006\u0010\u0014\u001a\u00020\u0013H\u0096\u0001¢\u0006\u0004\b\u0015\u0010\u0016J\u0018\u0010\u0017\u001a\u00020\u000b2\u0006\u0010\u0014\u001a\u00020\u0013H\u0096\u0001¢\u0006\u0004\b\u0017\u0010\u0016R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010\u0018R\u0014\u0010\n\u001a\u00020\t8\u0016X\u0096\u0005¢\u0006\u0006\u001a\u0004\b\u0019\u0010\u001a¨\u0006\u001c"}, m150671d2 = {"Lcom/arkivanov/decompose/lifecycle/MergedLifecycle;", "Lcom/arkivanov/essenty/lifecycle/Lifecycle;", "Lcom/arkivanov/essenty/lifecycle/LifecycleRegistry;", "registry", "lifecycle1", "lifecycle2", "<init>", "(Lcom/arkivanov/essenty/lifecycle/LifecycleRegistry;Lcom/arkivanov/essenty/lifecycle/Lifecycle;Lcom/arkivanov/essenty/lifecycle/Lifecycle;)V", "(Lcom/arkivanov/essenty/lifecycle/Lifecycle;Lcom/arkivanov/essenty/lifecycle/Lifecycle;)V", "Lcom/arkivanov/essenty/lifecycle/Lifecycle$State;", "state", "", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "(Lcom/arkivanov/essenty/lifecycle/Lifecycle$State;)V", "f", "()V", "e", "h", "g", "Lcom/arkivanov/essenty/lifecycle/Lifecycle$Callbacks;", "callbacks", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(Lcom/arkivanov/essenty/lifecycle/Lifecycle$Callbacks;)V", "a", "Lcom/arkivanov/essenty/lifecycle/LifecycleRegistry;", "getState", "()Lcom/arkivanov/essenty/lifecycle/Lifecycle$State;", "CallbacksImpl", "decompose_release"}, m150672k = 1, m150673mv = {1, 9, 0}, m150675xi = 48)
@SourceDebugExtension
public final class MergedLifecycle implements Lifecycle {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private final LifecycleRegistry registry;

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: loaded from: classes7.dex */
    @Metadata(m150670d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\r\b\u0002\u0018\u00002\u00020\u0001B\u001b\u0012\u0012\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u0002¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\b\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\n\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\n\u0010\tJ\u000f\u0010\u000b\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u000b\u0010\tJ\u000f\u0010\f\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\f\u0010\tJ\u000f\u0010\r\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\r\u0010\tJ\u000f\u0010\u000e\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u000e\u0010\tR \u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0010¨\u0006\u0011"}, m150671d2 = {"Lcom/arkivanov/decompose/lifecycle/MergedLifecycle$CallbacksImpl;", "Lcom/arkivanov/essenty/lifecycle/Lifecycle$Callbacks;", "Lkotlin/Function1;", "Lcom/arkivanov/essenty/lifecycle/Lifecycle$State;", "", "onStateChanged", "<init>", "(Lkotlin/jvm/functions/Function1;)V", "onCreate", "()V", "onStart", C14170v8.h.f104203u0, C14170v8.h.f104201t0, "onStop", "onDestroy", "a", "Lkotlin/jvm/functions/Function1;", "decompose_release"}, m150672k = 1, m150673mv = {1, 9, 0}, m150675xi = 48)
    static final class CallbacksImpl implements Lifecycle.Callbacks {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata */
        private final Function1 onStateChanged;

        public CallbacksImpl(Function1 onStateChanged) {
            Intrinsics.m151744j(onStateChanged, "onStateChanged");
            this.onStateChanged = onStateChanged;
        }

        @Override // com.arkivanov.essenty.lifecycle.Lifecycle.Callbacks
        public void onCreate() {
            this.onStateChanged.invoke(Lifecycle.State.CREATED);
        }

        @Override // com.arkivanov.essenty.lifecycle.Lifecycle.Callbacks
        public void onDestroy() {
            this.onStateChanged.invoke(Lifecycle.State.DESTROYED);
        }

        @Override // com.arkivanov.essenty.lifecycle.Lifecycle.Callbacks
        public void onPause() {
            this.onStateChanged.invoke(Lifecycle.State.STARTED);
        }

        @Override // com.arkivanov.essenty.lifecycle.Lifecycle.Callbacks
        public void onResume() {
            this.onStateChanged.invoke(Lifecycle.State.RESUMED);
        }

        @Override // com.arkivanov.essenty.lifecycle.Lifecycle.Callbacks
        public void onStart() {
            this.onStateChanged.invoke(Lifecycle.State.STARTED);
        }

        @Override // com.arkivanov.essenty.lifecycle.Lifecycle.Callbacks
        public void onStop() {
            this.onStateChanged.invoke(Lifecycle.State.CREATED);
        }
    }

    /* JADX INFO: loaded from: classes11.dex */
    @Metadata(m150672k = 3, m150673mv = {1, 9, 0}, m150675xi = 48)
    public /* synthetic */ class WhenMappings {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f61502a;

        static {
            int[] iArr = new int[Lifecycle.State.values().length];
            try {
                iArr[Lifecycle.State.DESTROYED.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[Lifecycle.State.INITIALIZED.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[Lifecycle.State.CREATED.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[Lifecycle.State.STARTED.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[Lifecycle.State.RESUMED.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            f61502a = iArr;
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public MergedLifecycle(Lifecycle lifecycle1, Lifecycle lifecycle2) {
        this(LifecycleRegistryKt.m55140a(), lifecycle1, lifecycle2);
        Intrinsics.m151744j(lifecycle1, "lifecycle1");
        Intrinsics.m151744j(lifecycle2, "lifecycle2");
    }

    private MergedLifecycle(LifecycleRegistry lifecycleRegistry, final Lifecycle lifecycle, final Lifecycle lifecycle2) {
        this.registry = lifecycleRegistry;
        final Ref.ObjectRef objectRef = new Ref.ObjectRef();
        Lifecycle.State state = lifecycle.get_state();
        Lifecycle.State state2 = Lifecycle.State.DESTROYED;
        objectRef.f175969b = state == state2 ? state2 : Lifecycle.State.INITIALIZED;
        final Ref.ObjectRef objectRef2 = new Ref.ObjectRef();
        Lifecycle.State state3 = lifecycle2.get_state() == state2 ? state2 : Lifecycle.State.INITIALIZED;
        objectRef2.f175969b = state3;
        m54876d((Lifecycle.State) ComparisonsKt.m151402l((Comparable) objectRef.f175969b, state3));
        if (objectRef.f175969b == state2 || objectRef2.f175969b == state2) {
            return;
        }
        final CallbacksImpl callbacksImpl = new CallbacksImpl(new Function1<Lifecycle.State, Unit>() { // from class: com.arkivanov.decompose.lifecycle.MergedLifecycle$observer1$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            /* JADX INFO: renamed from: b */
            public final void m54883b(Lifecycle.State state4) {
                Intrinsics.m151744j(state4, "state");
                objectRef.f175969b = state4;
                this.m54876d((Lifecycle.State) ComparisonsKt.m151402l(state4, (Comparable) objectRef2.f175969b));
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                m54883b((Lifecycle.State) obj);
                return Unit.f175455a;
            }
        });
        final CallbacksImpl callbacksImpl2 = new CallbacksImpl(new Function1<Lifecycle.State, Unit>() { // from class: com.arkivanov.decompose.lifecycle.MergedLifecycle$observer2$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            /* JADX INFO: renamed from: b */
            public final void m54884b(Lifecycle.State state4) {
                Intrinsics.m151744j(state4, "state");
                objectRef2.f175969b = state4;
                this.m54876d((Lifecycle.State) ComparisonsKt.m151402l(state4, (Comparable) objectRef.f175969b));
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                m54884b((Lifecycle.State) obj);
                return Unit.f175455a;
            }
        });
        lifecycle.mo54882b(callbacksImpl);
        lifecycle2.mo54882b(callbacksImpl2);
        if (lifecycleRegistry.get_state() != state2) {
            lifecycleRegistry.mo54882b(new Lifecycle.Callbacks() { // from class: com.arkivanov.decompose.lifecycle.MergedLifecycle$special$$inlined$doOnDestroy$1
                @Override // com.arkivanov.essenty.lifecycle.Lifecycle.Callbacks
                public void onCreate() {
                    Lifecycle.Callbacks.DefaultImpls.m55124a(this);
                }

                @Override // com.arkivanov.essenty.lifecycle.Lifecycle.Callbacks
                public void onDestroy() {
                    lifecycle.mo54881a(callbacksImpl);
                    lifecycle2.mo54881a(callbacksImpl2);
                }

                @Override // com.arkivanov.essenty.lifecycle.Lifecycle.Callbacks
                public void onPause() {
                    Lifecycle.Callbacks.DefaultImpls.m55126c(this);
                }

                @Override // com.arkivanov.essenty.lifecycle.Lifecycle.Callbacks
                public void onResume() {
                    Lifecycle.Callbacks.DefaultImpls.m55127d(this);
                }

                @Override // com.arkivanov.essenty.lifecycle.Lifecycle.Callbacks
                public void onStart() {
                    Lifecycle.Callbacks.DefaultImpls.m55128e(this);
                }

                @Override // com.arkivanov.essenty.lifecycle.Lifecycle.Callbacks
                public void onStop() {
                    Lifecycle.Callbacks.DefaultImpls.m55129f(this);
                }
            });
        } else {
            lifecycle.mo54881a(callbacksImpl);
            lifecycle2.mo54881a(callbacksImpl2);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: d */
    public final void m54876d(Lifecycle.State state) {
        int i3 = WhenMappings.f61502a[state.ordinal()];
        if (i3 == 1) {
            m54878f();
            return;
        }
        if (i3 == 3) {
            m54877e();
        } else if (i3 == 4) {
            m54880h();
        } else {
            if (i3 != 5) {
                return;
            }
            m54879g();
        }
    }

    /* JADX INFO: renamed from: e */
    private final void m54877e() {
        int i3 = WhenMappings.f61502a[this.registry.get_state().ordinal()];
        if (i3 == 2) {
            LifecycleRegistryExtKt.m55133a(this.registry);
        } else if (i3 == 4 || i3 == 5) {
            LifecycleRegistryExtKt.m55138f(this.registry);
        }
    }

    /* JADX INFO: renamed from: f */
    private final void m54878f() {
        int i3 = WhenMappings.f61502a[this.registry.get_state().ordinal()];
        if (i3 == 2) {
            LifecycleRegistryExtKt.m55133a(this.registry);
            LifecycleRegistryExtKt.m55134b(this.registry);
        } else if (i3 == 3 || i3 == 4 || i3 == 5) {
            LifecycleRegistryExtKt.m55134b(this.registry);
        }
    }

    /* JADX INFO: renamed from: g */
    private final void m54879g() {
        int i3 = WhenMappings.f61502a[this.registry.get_state().ordinal()];
        if (i3 == 2 || i3 == 3 || i3 == 4) {
            LifecycleRegistryExtKt.m55136d(this.registry);
        }
    }

    /* JADX INFO: renamed from: h */
    private final void m54880h() {
        int i3 = WhenMappings.f61502a[this.registry.get_state().ordinal()];
        if (i3 == 2 || i3 == 3) {
            LifecycleRegistryExtKt.m55137e(this.registry);
        } else {
            if (i3 != 5) {
                return;
            }
            LifecycleRegistryExtKt.m55135c(this.registry);
        }
    }

    @Override // com.arkivanov.essenty.lifecycle.Lifecycle
    /* JADX INFO: renamed from: a */
    public void mo54881a(Lifecycle.Callbacks callbacks) {
        Intrinsics.m151744j(callbacks, "callbacks");
        this.registry.mo54881a(callbacks);
    }

    @Override // com.arkivanov.essenty.lifecycle.Lifecycle
    /* JADX INFO: renamed from: b */
    public void mo54882b(Lifecycle.Callbacks callbacks) {
        Intrinsics.m151744j(callbacks, "callbacks");
        this.registry.mo54882b(callbacks);
    }

    @Override // com.arkivanov.essenty.lifecycle.Lifecycle
    /* JADX INFO: renamed from: getState */
    public Lifecycle.State get_state() {
        return this.registry.get_state();
    }
}
