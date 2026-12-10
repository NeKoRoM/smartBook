package com.google.common.util.concurrent;

import com.google.common.annotations.GwtIncompatible;
import com.google.common.base.Preconditions;
import com.json.C14170v8;

/* JADX INFO: loaded from: classes8.dex */
@ElementTypesAreNonnullByDefault
@GwtIncompatible
public abstract class AbstractService implements Service {

    /* JADX INFO: renamed from: d */
    private static final ListenerCallQueue.Event f88310d = new ListenerCallQueue.Event<Service.Listener>() { // from class: com.google.common.util.concurrent.AbstractService.1
        @Override // com.google.common.util.concurrent.ListenerCallQueue.Event
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void mo81996a(Service.Listener listener) {
            listener.mo82194c();
        }

        public String toString() {
            return "starting()";
        }
    };

    /* JADX INFO: renamed from: e */
    private static final ListenerCallQueue.Event f88311e = new ListenerCallQueue.Event<Service.Listener>() { // from class: com.google.common.util.concurrent.AbstractService.2
        @Override // com.google.common.util.concurrent.ListenerCallQueue.Event
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void mo81996a(Service.Listener listener) {
            listener.mo82193b();
        }

        public String toString() {
            return "running()";
        }
    };

    /* JADX INFO: renamed from: f */
    private static final ListenerCallQueue.Event f88312f;

    /* JADX INFO: renamed from: g */
    private static final ListenerCallQueue.Event f88313g;

    /* JADX INFO: renamed from: h */
    private static final ListenerCallQueue.Event f88314h;

    /* JADX INFO: renamed from: i */
    private static final ListenerCallQueue.Event f88315i;

    /* JADX INFO: renamed from: j */
    private static final ListenerCallQueue.Event f88316j;

    /* JADX INFO: renamed from: k */
    private static final ListenerCallQueue.Event f88317k;

    /* JADX INFO: renamed from: a */
    private final Monitor f88318a;

    /* JADX INFO: renamed from: b */
    private final ListenerCallQueue f88319b;

    /* JADX INFO: renamed from: c */
    private volatile StateSnapshot f88320c;

    /* JADX INFO: renamed from: com.google.common.util.concurrent.AbstractService$6 */
    /* JADX INFO: loaded from: classes6.dex */
    static /* synthetic */ class C114246 {

        /* JADX INFO: renamed from: a */
        static final /* synthetic */ int[] f88325a;

        static {
            int[] iArr = new int[Service.State.values().length];
            f88325a = iArr;
            try {
                iArr[Service.State.NEW.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f88325a[Service.State.STARTING.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f88325a[Service.State.RUNNING.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f88325a[Service.State.STOPPING.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f88325a[Service.State.TERMINATED.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f88325a[Service.State.FAILED.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
        }
    }

    /* JADX INFO: loaded from: classes13.dex */
    private final class HasReachedRunningGuard extends Monitor.Guard {

        /* JADX INFO: renamed from: c */
        final /* synthetic */ AbstractService f88326c;

        @Override // com.google.common.util.concurrent.Monitor.Guard
        /* JADX INFO: renamed from: a */
        public boolean mo82002a() {
            return this.f88326c.mo81908a().compareTo(Service.State.RUNNING) >= 0;
        }
    }

    /* JADX INFO: loaded from: classes14.dex */
    private final class IsStartableGuard extends Monitor.Guard {

        /* JADX INFO: renamed from: c */
        final /* synthetic */ AbstractService f88327c;

        @Override // com.google.common.util.concurrent.Monitor.Guard
        /* JADX INFO: renamed from: a */
        public boolean mo82002a() {
            return this.f88327c.mo81908a() == Service.State.NEW;
        }
    }

    /* JADX INFO: loaded from: classes12.dex */
    private final class IsStoppableGuard extends Monitor.Guard {

        /* JADX INFO: renamed from: c */
        final /* synthetic */ AbstractService f88328c;

        @Override // com.google.common.util.concurrent.Monitor.Guard
        /* JADX INFO: renamed from: a */
        public boolean mo82002a() {
            return this.f88328c.mo81908a().compareTo(Service.State.RUNNING) <= 0;
        }
    }

    /* JADX INFO: loaded from: classes13.dex */
    private final class IsStoppedGuard extends Monitor.Guard {

        /* JADX INFO: renamed from: c */
        final /* synthetic */ AbstractService f88329c;

        @Override // com.google.common.util.concurrent.Monitor.Guard
        /* JADX INFO: renamed from: a */
        public boolean mo82002a() {
            return this.f88329c.mo81908a().compareTo(Service.State.TERMINATED) >= 0;
        }
    }

    private static final class StateSnapshot {

        /* JADX INFO: renamed from: a */
        final Service.State f88330a;

        /* JADX INFO: renamed from: b */
        final boolean f88331b;

        /* JADX INFO: renamed from: c */
        final Throwable f88332c;

        StateSnapshot(Service.State state) {
            this(state, false, null);
        }

        StateSnapshot(Service.State state, boolean z2, Throwable th) {
            Preconditions.m79296j(!z2 || state == Service.State.STARTING, "shutdownWhenStartupFinishes can only be set if state is STARTING. Got %s instead.", state);
            Preconditions.m79298l((th != null) == (state == Service.State.FAILED), "A failure cause should be set if and only if the state is failed.  Got %s and %s instead.", state, th);
            this.f88330a = state;
            this.f88331b = z2;
            this.f88332c = th;
        }

        /* JADX INFO: renamed from: a */
        Service.State m82003a() {
            return (this.f88331b && this.f88330a == Service.State.STARTING) ? Service.State.STOPPING : this.f88330a;
        }
    }

    static {
        Service.State state = Service.State.STARTING;
        f88312f = m81990k(state);
        Service.State state2 = Service.State.RUNNING;
        f88313g = m81990k(state2);
        f88314h = m81991l(Service.State.NEW);
        f88315i = m81991l(state);
        f88316j = m81991l(state2);
        f88317k = m81991l(Service.State.STOPPING);
    }

    /* JADX INFO: renamed from: b */
    private void m81986b() {
        if (this.f88318a.m82161b()) {
            return;
        }
        this.f88319b.m82153b();
    }

    /* JADX INFO: renamed from: d */
    private void m81987d(final Service.State state, final Throwable th) {
        this.f88319b.m82154c(new ListenerCallQueue.Event<Service.Listener>(this) { // from class: com.google.common.util.concurrent.AbstractService.5
            @Override // com.google.common.util.concurrent.ListenerCallQueue.Event
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public void mo81996a(Service.Listener listener) {
                listener.mo81968a(state, th);
            }

            public String toString() {
                String strValueOf = String.valueOf(state);
                String strValueOf2 = String.valueOf(th);
                StringBuilder sb = new StringBuilder(strValueOf.length() + 27 + strValueOf2.length());
                sb.append("failed({from = ");
                sb.append(strValueOf);
                sb.append(", cause = ");
                sb.append(strValueOf2);
                sb.append("})");
                return sb.toString();
            }
        });
    }

    /* JADX INFO: renamed from: e */
    private void m81988e() {
        this.f88319b.m82154c(f88311e);
    }

    /* JADX INFO: renamed from: f */
    private void m81989f(Service.State state) {
        switch (C114246.f88325a[state.ordinal()]) {
            case 1:
                this.f88319b.m82154c(f88314h);
                return;
            case 2:
                this.f88319b.m82154c(f88315i);
                return;
            case 3:
                this.f88319b.m82154c(f88316j);
                return;
            case 4:
                this.f88319b.m82154c(f88317k);
                return;
            case 5:
            case 6:
                throw new AssertionError();
            default:
                return;
        }
    }

    /* JADX INFO: renamed from: k */
    private static ListenerCallQueue.Event m81990k(final Service.State state) {
        return new ListenerCallQueue.Event<Service.Listener>() { // from class: com.google.common.util.concurrent.AbstractService.4
            @Override // com.google.common.util.concurrent.ListenerCallQueue.Event
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public void mo81996a(Service.Listener listener) {
                listener.mo82195d(state);
            }

            public String toString() {
                String strValueOf = String.valueOf(state);
                StringBuilder sb = new StringBuilder(strValueOf.length() + 19);
                sb.append("stopping({from = ");
                sb.append(strValueOf);
                sb.append("})");
                return sb.toString();
            }
        };
    }

    /* JADX INFO: renamed from: l */
    private static ListenerCallQueue.Event m81991l(final Service.State state) {
        return new ListenerCallQueue.Event<Service.Listener>() { // from class: com.google.common.util.concurrent.AbstractService.3
            @Override // com.google.common.util.concurrent.ListenerCallQueue.Event
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public void mo81996a(Service.Listener listener) {
                listener.mo81969e(state);
            }

            public String toString() {
                String strValueOf = String.valueOf(state);
                StringBuilder sb = new StringBuilder(strValueOf.length() + 21);
                sb.append("terminated({from = ");
                sb.append(strValueOf);
                sb.append("})");
                return sb.toString();
            }
        };
    }

    @Override // com.google.common.util.concurrent.Service
    /* JADX INFO: renamed from: a */
    public final Service.State mo81908a() {
        return this.f88320c.m82003a();
    }

    /* JADX INFO: renamed from: c */
    protected abstract void mo81914c();

    /* JADX INFO: renamed from: g */
    public final boolean m81992g() {
        return mo81908a() == Service.State.RUNNING;
    }

    /* JADX INFO: renamed from: h */
    protected final void m81993h(Throwable th) {
        Preconditions.m79303q(th);
        this.f88318a.m82160a();
        try {
            Service.State stateMo81908a = mo81908a();
            int i3 = C114246.f88325a[stateMo81908a.ordinal()];
            if (i3 != 1) {
                if (i3 == 2 || i3 == 3 || i3 == 4) {
                    this.f88320c = new StateSnapshot(Service.State.FAILED, false, th);
                    m81987d(stateMo81908a, th);
                } else if (i3 != 5) {
                }
                this.f88318a.m82162d();
                m81986b();
                return;
            }
            String strValueOf = String.valueOf(stateMo81908a);
            StringBuilder sb = new StringBuilder(strValueOf.length() + 22);
            sb.append("Failed while in state:");
            sb.append(strValueOf);
            throw new IllegalStateException(sb.toString(), th);
        } catch (Throwable th2) {
            this.f88318a.m82162d();
            m81986b();
            throw th2;
        }
    }

    /* JADX INFO: renamed from: i */
    protected final void m81994i() {
        this.f88318a.m82160a();
        try {
            if (this.f88320c.f88330a != Service.State.STARTING) {
                String strValueOf = String.valueOf(this.f88320c.f88330a);
                StringBuilder sb = new StringBuilder(strValueOf.length() + 43);
                sb.append("Cannot notifyStarted() when the service is ");
                sb.append(strValueOf);
                IllegalStateException illegalStateException = new IllegalStateException(sb.toString());
                m81993h(illegalStateException);
                throw illegalStateException;
            }
            if (this.f88320c.f88331b) {
                this.f88320c = new StateSnapshot(Service.State.STOPPING);
                mo81914c();
            } else {
                this.f88320c = new StateSnapshot(Service.State.RUNNING);
                m81988e();
            }
            this.f88318a.m82162d();
            m81986b();
        } catch (Throwable th) {
            this.f88318a.m82162d();
            m81986b();
            throw th;
        }
    }

    /* JADX INFO: renamed from: j */
    protected final void m81995j() {
        this.f88318a.m82160a();
        try {
            Service.State stateMo81908a = mo81908a();
            switch (C114246.f88325a[stateMo81908a.ordinal()]) {
                case 1:
                case 5:
                case 6:
                    String strValueOf = String.valueOf(stateMo81908a);
                    StringBuilder sb = new StringBuilder(strValueOf.length() + 43);
                    sb.append("Cannot notifyStopped() when the service is ");
                    sb.append(strValueOf);
                    throw new IllegalStateException(sb.toString());
                case 2:
                case 3:
                case 4:
                    this.f88320c = new StateSnapshot(Service.State.TERMINATED);
                    m81989f(stateMo81908a);
                    break;
            }
            this.f88318a.m82162d();
            m81986b();
        } catch (Throwable th) {
            this.f88318a.m82162d();
            m81986b();
            throw th;
        }
    }

    public String toString() {
        String simpleName = getClass().getSimpleName();
        String strValueOf = String.valueOf(mo81908a());
        StringBuilder sb = new StringBuilder(simpleName.length() + 3 + strValueOf.length());
        sb.append(simpleName);
        sb.append(" [");
        sb.append(strValueOf);
        sb.append(C14170v8.i.f104248e);
        return sb.toString();
    }
}
