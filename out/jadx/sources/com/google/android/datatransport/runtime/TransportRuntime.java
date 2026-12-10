package com.google.android.datatransport.runtime;

import android.content.Context;
import com.google.android.datatransport.Encoding;
import com.google.android.datatransport.EventContext;
import com.google.android.datatransport.TransportFactory;
import com.google.android.datatransport.TransportScheduleCallback;
import com.google.android.datatransport.runtime.scheduling.Scheduler;
import com.google.android.datatransport.runtime.scheduling.jobscheduling.Uploader;
import com.google.android.datatransport.runtime.scheduling.jobscheduling.WorkInitializer;
import com.google.android.datatransport.runtime.time.Clock;
import java.util.Collections;
import java.util.Set;
import javax.inject.Singleton;

/* JADX INFO: loaded from: classes9.dex */
@Singleton
public class TransportRuntime implements TransportInternal {

    /* JADX INFO: renamed from: e */
    private static volatile TransportRuntimeComponent f73043e;

    /* JADX INFO: renamed from: a */
    private final Clock f73044a;

    /* JADX INFO: renamed from: b */
    private final Clock f73045b;

    /* JADX INFO: renamed from: c */
    private final Scheduler f73046c;

    /* JADX INFO: renamed from: d */
    private final Uploader f73047d;

    TransportRuntime(Clock clock, Clock clock2, Scheduler scheduler, Uploader uploader, WorkInitializer workInitializer) {
        this.f73044a = clock;
        this.f73045b = clock2;
        this.f73046c = scheduler;
        this.f73047d = uploader;
        workInitializer.m66984c();
    }

    /* JADX INFO: renamed from: b */
    private EventInternal m66818b(SendRequest sendRequest) {
        EventInternal.Builder builderMo66757g = EventInternal.m66792a().mo66759i(this.f73044a.mo67133a()).mo66765o(this.f73045b.mo67133a()).mo66764n(sendRequest.mo66770g()).mo66758h(new EncodedPayload(sendRequest.mo66766b(), sendRequest.m66810d())).mo66757g(sendRequest.mo66767c().mo66576a());
        if (sendRequest.mo66767c().mo66580e() != null && sendRequest.mo66767c().mo66580e().mo66584a() != null) {
            builderMo66757g.mo66762l(sendRequest.mo66767c().mo66580e().mo66584a());
        }
        if (sendRequest.mo66767c().mo66577b() != null) {
            EventContext eventContextMo66577b = sendRequest.mo66767c().mo66577b();
            if (eventContextMo66577b.mo66583c() != null) {
                builderMo66757g.mo66763m(eventContextMo66577b.mo66583c());
            }
            if (eventContextMo66577b.mo66581a() != null) {
                builderMo66757g.mo66760j(eventContextMo66577b.mo66581a());
            }
            if (eventContextMo66577b.mo66582b() != null) {
                builderMo66757g.mo66761k(eventContextMo66577b.mo66582b());
            }
        }
        return builderMo66757g.mo66754d();
    }

    /* JADX INFO: renamed from: c */
    public static TransportRuntime m66819c() {
        TransportRuntimeComponent transportRuntimeComponent = f73043e;
        if (transportRuntimeComponent != null) {
            return transportRuntimeComponent.mo66789b();
        }
        throw new IllegalStateException("Not initialized!");
    }

    /* JADX INFO: renamed from: d */
    private static Set m66820d(Destination destination) {
        return destination instanceof EncodedDestination ? Collections.unmodifiableSet(((EncodedDestination) destination).mo66597a()) : Collections.singleton(Encoding.m66585b("proto"));
    }

    /* JADX INFO: renamed from: f */
    public static void m66821f(Context context) {
        if (f73043e == null) {
            synchronized (TransportRuntime.class) {
                try {
                    if (f73043e == null) {
                        f73043e = DaggerTransportRuntimeComponent.m66784a().mo66785a(context).build();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }

    @Override // com.google.android.datatransport.runtime.TransportInternal
    /* JADX INFO: renamed from: a */
    public void mo66817a(SendRequest sendRequest, TransportScheduleCallback transportScheduleCallback) {
        this.f73046c.mo66913a(sendRequest.mo66769f().m66813f(sendRequest.mo66767c().mo66579d()), m66818b(sendRequest), transportScheduleCallback);
    }

    /* JADX INFO: renamed from: e */
    public Uploader m66822e() {
        return this.f73047d;
    }

    /* JADX INFO: renamed from: g */
    public TransportFactory m66823g(Destination destination) {
        return new TransportFactoryImpl(m66820d(destination), TransportContext.m66811a().mo66781b(destination.getName()).mo66782c(destination.getExtras()).mo66780a(), this);
    }
}
