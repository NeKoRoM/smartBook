package com.google.firebase.perf.transport;

import com.google.android.datatransport.Encoding;
import com.google.android.datatransport.Event;
import com.google.android.datatransport.Transformer;
import com.google.android.datatransport.Transport;
import com.google.android.datatransport.TransportFactory;
import com.google.firebase.inject.Provider;
import com.google.firebase.perf.logging.AndroidLogger;
import com.google.firebase.perf.p201v1.PerfMetric;

/* JADX INFO: loaded from: classes2.dex */
final class FlgTransport {

    /* JADX INFO: renamed from: d */
    private static final AndroidLogger f91624d = AndroidLogger.m85770e();

    /* JADX INFO: renamed from: a */
    private final String f91625a;

    /* JADX INFO: renamed from: b */
    private final Provider f91626b;

    /* JADX INFO: renamed from: c */
    private Transport f91627c;

    FlgTransport(Provider provider, String str) {
        this.f91625a = str;
        this.f91626b = provider;
    }

    /* JADX INFO: renamed from: a */
    private boolean m86007a() {
        if (this.f91627c == null) {
            TransportFactory transportFactory = (TransportFactory) this.f91626b.get();
            if (transportFactory != null) {
                this.f91627c = transportFactory.mo66594a(this.f91625a, PerfMetric.class, Encoding.m66585b("proto"), new Transformer() { // from class: com.google.firebase.perf.transport.a
                    @Override // com.google.android.datatransport.Transformer
                    public final Object apply(Object obj) {
                        return ((PerfMetric) obj).toByteArray();
                    }
                });
            } else {
                f91624d.m85779j("Flg TransportFactory is not available at the moment");
            }
        }
        return this.f91627c != null;
    }

    /* JADX INFO: renamed from: b */
    public void m86008b(PerfMetric perfMetric) {
        if (m86007a()) {
            this.f91627c.mo66593b(Event.m66587f(perfMetric));
        } else {
            f91624d.m85779j("Unable to dispatch event because Flg Transport is not available");
        }
    }
}
