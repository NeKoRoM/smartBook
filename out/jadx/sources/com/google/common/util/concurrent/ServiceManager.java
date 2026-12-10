package com.google.common.util.concurrent;

import com.google.common.annotations.GwtIncompatible;
import com.google.common.base.Function;
import com.google.common.base.MoreObjects;
import com.google.common.base.Preconditions;
import com.google.common.base.Predicates;
import com.google.common.base.Stopwatch;
import com.google.common.collect.Collections2;
import com.google.common.collect.ImmutableList;
import com.google.common.collect.Multiset;
import com.google.common.collect.SetMultimap;
import java.lang.ref.WeakReference;
import java.util.Map;
import java.util.logging.Level;
import java.util.logging.Logger;

/* JADX INFO: loaded from: classes11.dex */
@ElementTypesAreNonnullByDefault
@GwtIncompatible
public final class ServiceManager implements ServiceManagerBridge {

    /* JADX INFO: renamed from: b */
    private static final Logger f88567b = Logger.getLogger(ServiceManager.class.getName());

    /* JADX INFO: renamed from: c */
    private static final ListenerCallQueue.Event f88568c = new ListenerCallQueue.Event<Listener>() { // from class: com.google.common.util.concurrent.ServiceManager.1
        @Override // com.google.common.util.concurrent.ListenerCallQueue.Event
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void mo81996a(Listener listener) {
            listener.m82203b();
        }

        public String toString() {
            return "healthy()";
        }
    };

    /* JADX INFO: renamed from: d */
    private static final ListenerCallQueue.Event f88569d = new ListenerCallQueue.Event<Listener>() { // from class: com.google.common.util.concurrent.ServiceManager.2
        @Override // com.google.common.util.concurrent.ListenerCallQueue.Event
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void mo81996a(Listener listener) {
            listener.m82204c();
        }

        public String toString() {
            return "stopped()";
        }
    };

    /* JADX INFO: renamed from: a */
    private final ImmutableList f88570a;

    /* JADX INFO: loaded from: classes9.dex */
    private static final class EmptyServiceManagerWarning extends Throwable {
    }

    /* JADX INFO: loaded from: classes9.dex */
    public static abstract class Listener {
        /* JADX INFO: renamed from: a */
        public void m82202a(Service service) {
        }

        /* JADX INFO: renamed from: b */
        public void m82203b() {
        }

        /* JADX INFO: renamed from: c */
        public void m82204c() {
        }
    }

    /* JADX INFO: loaded from: classes.dex */
    private static final class NoOpService extends AbstractService {
        @Override // com.google.common.util.concurrent.AbstractService
        /* JADX INFO: renamed from: c */
        protected void mo81914c() {
            m81995j();
        }
    }

    /* JADX INFO: loaded from: classes7.dex */
    private static final class ServiceListener extends Service.Listener {

        /* JADX INFO: renamed from: a */
        final Service f88571a;

        /* JADX INFO: renamed from: b */
        final WeakReference f88572b;

        @Override // com.google.common.util.concurrent.Service.Listener
        /* JADX INFO: renamed from: a */
        public void mo81968a(Service.State state, Throwable th) {
            ServiceManagerState serviceManagerState = (ServiceManagerState) this.f88572b.get();
            if (serviceManagerState != null) {
                if (!(this.f88571a instanceof NoOpService)) {
                    Logger logger = ServiceManager.f88567b;
                    Level level = Level.SEVERE;
                    String strValueOf = String.valueOf(this.f88571a);
                    String strValueOf2 = String.valueOf(state);
                    StringBuilder sb = new StringBuilder(strValueOf.length() + 34 + strValueOf2.length());
                    sb.append("Service ");
                    sb.append(strValueOf);
                    sb.append(" has failed in the ");
                    sb.append(strValueOf2);
                    sb.append(" state.");
                    logger.log(level, sb.toString(), th);
                }
                serviceManagerState.m82209e(this.f88571a, state, Service.State.FAILED);
            }
        }

        @Override // com.google.common.util.concurrent.Service.Listener
        /* JADX INFO: renamed from: b */
        public void mo82193b() {
            ServiceManagerState serviceManagerState = (ServiceManagerState) this.f88572b.get();
            if (serviceManagerState != null) {
                serviceManagerState.m82209e(this.f88571a, Service.State.STARTING, Service.State.RUNNING);
            }
        }

        @Override // com.google.common.util.concurrent.Service.Listener
        /* JADX INFO: renamed from: c */
        public void mo82194c() {
            ServiceManagerState serviceManagerState = (ServiceManagerState) this.f88572b.get();
            if (serviceManagerState != null) {
                serviceManagerState.m82209e(this.f88571a, Service.State.NEW, Service.State.STARTING);
                if (this.f88571a instanceof NoOpService) {
                    return;
                }
                ServiceManager.f88567b.log(Level.FINE, "Starting {0}.", this.f88571a);
            }
        }

        @Override // com.google.common.util.concurrent.Service.Listener
        /* JADX INFO: renamed from: d */
        public void mo82195d(Service.State state) {
            ServiceManagerState serviceManagerState = (ServiceManagerState) this.f88572b.get();
            if (serviceManagerState != null) {
                serviceManagerState.m82209e(this.f88571a, state, Service.State.STOPPING);
            }
        }

        @Override // com.google.common.util.concurrent.Service.Listener
        /* JADX INFO: renamed from: e */
        public void mo81969e(Service.State state) {
            ServiceManagerState serviceManagerState = (ServiceManagerState) this.f88572b.get();
            if (serviceManagerState != null) {
                if (!(this.f88571a instanceof NoOpService)) {
                    ServiceManager.f88567b.log(Level.FINE, "Service {0} has terminated. Previous state was: {1}", new Object[]{this.f88571a, state});
                }
                serviceManagerState.m82209e(this.f88571a, state, Service.State.TERMINATED);
            }
        }
    }

    /* JADX INFO: loaded from: classes8.dex */
    private static final class ServiceManagerState {

        /* JADX INFO: renamed from: a */
        final Monitor f88573a;

        /* JADX INFO: renamed from: b */
        final SetMultimap f88574b;

        /* JADX INFO: renamed from: c */
        final Multiset f88575c;

        /* JADX INFO: renamed from: d */
        final Map f88576d;

        /* JADX INFO: renamed from: e */
        boolean f88577e;

        /* JADX INFO: renamed from: f */
        boolean f88578f;

        /* JADX INFO: renamed from: g */
        final int f88579g;

        /* JADX INFO: renamed from: h */
        final ListenerCallQueue f88580h;

        /* JADX INFO: renamed from: com.google.common.util.concurrent.ServiceManager$ServiceManagerState$1 */
        /* JADX INFO: loaded from: classes10.dex */
        class C114731 implements Function<Map.Entry<Service, Long>, Long> {
            @Override // com.google.common.base.Function
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public Long apply(Map.Entry entry) {
                return (Long) entry.getValue();
            }
        }

        /* JADX INFO: loaded from: classes.dex */
        final class AwaitHealthGuard extends Monitor.Guard {

            /* JADX INFO: renamed from: c */
            final /* synthetic */ ServiceManagerState f88582c;

            @Override // com.google.common.util.concurrent.Monitor.Guard
            /* JADX INFO: renamed from: a */
            public boolean mo82002a() {
                int iMo79679R1 = this.f88582c.f88575c.mo79679R1(Service.State.RUNNING);
                ServiceManagerState serviceManagerState = this.f88582c;
                return iMo79679R1 == serviceManagerState.f88579g || serviceManagerState.f88575c.contains(Service.State.STOPPING) || this.f88582c.f88575c.contains(Service.State.TERMINATED) || this.f88582c.f88575c.contains(Service.State.FAILED);
            }
        }

        /* JADX INFO: loaded from: classes10.dex */
        final class StoppedGuard extends Monitor.Guard {

            /* JADX INFO: renamed from: c */
            final /* synthetic */ ServiceManagerState f88583c;

            @Override // com.google.common.util.concurrent.Monitor.Guard
            /* JADX INFO: renamed from: a */
            public boolean mo82002a() {
                return this.f88583c.f88575c.mo79679R1(Service.State.TERMINATED) + this.f88583c.f88575c.mo79679R1(Service.State.FAILED) == this.f88583c.f88579g;
            }
        }

        /* JADX INFO: renamed from: a */
        void m82205a() {
            Preconditions.m79310x(!this.f88573a.m82161b(), "It is incorrect to execute listeners with the monitor held.");
            this.f88580h.m82153b();
        }

        /* JADX INFO: renamed from: b */
        void m82206b(final Service service) {
            this.f88580h.m82154c(new ListenerCallQueue.Event<Listener>(this) { // from class: com.google.common.util.concurrent.ServiceManager.ServiceManagerState.2
                @Override // com.google.common.util.concurrent.ListenerCallQueue.Event
                /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                public void mo81996a(Listener listener) {
                    listener.m82202a(service);
                }

                public String toString() {
                    String strValueOf = String.valueOf(service);
                    StringBuilder sb = new StringBuilder(strValueOf.length() + 18);
                    sb.append("failed({service=");
                    sb.append(strValueOf);
                    sb.append("})");
                    return sb.toString();
                }
            });
        }

        /* JADX INFO: renamed from: c */
        void m82207c() {
            this.f88580h.m82154c(ServiceManager.f88568c);
        }

        /* JADX INFO: renamed from: d */
        void m82208d() {
            this.f88580h.m82154c(ServiceManager.f88569d);
        }

        /* JADX INFO: renamed from: e */
        void m82209e(Service service, Service.State state, Service.State state2) {
            Preconditions.m79303q(service);
            Preconditions.m79290d(state != state2);
            this.f88573a.m82160a();
            try {
                this.f88578f = true;
                if (this.f88577e) {
                    Preconditions.m79286A(this.f88574b.remove(state, service), "Service %s not at the expected location in the state map %s", service, state);
                    Preconditions.m79286A(this.f88574b.put(state2, service), "Service %s in the state map unexpectedly at %s", service, state2);
                    Stopwatch stopwatchM79358c = (Stopwatch) this.f88576d.get(service);
                    if (stopwatchM79358c == null) {
                        stopwatchM79358c = Stopwatch.m79358c();
                        this.f88576d.put(service, stopwatchM79358c);
                    }
                    Service.State state3 = Service.State.RUNNING;
                    if (state2.compareTo(state3) >= 0 && stopwatchM79358c.m79362g()) {
                        stopwatchM79358c.m79364i();
                        if (!(service instanceof NoOpService)) {
                            ServiceManager.f88567b.log(Level.FINE, "Started {0} in {1}.", new Object[]{service, stopwatchM79358c});
                        }
                    }
                    Service.State state4 = Service.State.FAILED;
                    if (state2 == state4) {
                        m82206b(service);
                    }
                    if (this.f88575c.mo79679R1(state3) == this.f88579g) {
                        m82207c();
                    } else if (this.f88575c.mo79679R1(Service.State.TERMINATED) + this.f88575c.mo79679R1(state4) == this.f88579g) {
                        m82208d();
                    }
                }
            } finally {
                this.f88573a.m82162d();
                m82205a();
            }
        }
    }

    public String toString() {
        return MoreObjects.m79258b(ServiceManager.class).m79269d("services", Collections2.m79775d(this.f88570a, Predicates.m79322j(Predicates.m79320h(NoOpService.class)))).toString();
    }
}
