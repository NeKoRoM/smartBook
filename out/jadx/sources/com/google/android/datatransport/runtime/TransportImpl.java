package com.google.android.datatransport.runtime;

import com.google.android.datatransport.Encoding;
import com.google.android.datatransport.Event;
import com.google.android.datatransport.Transformer;
import com.google.android.datatransport.Transport;
import com.google.android.datatransport.TransportScheduleCallback;

/* JADX INFO: loaded from: classes2.dex */
final class TransportImpl<T> implements Transport<T> {

    /* JADX INFO: renamed from: a */
    private final TransportContext f73038a;

    /* JADX INFO: renamed from: b */
    private final String f73039b;

    /* JADX INFO: renamed from: c */
    private final Encoding f73040c;

    /* JADX INFO: renamed from: d */
    private final Transformer f73041d;

    /* JADX INFO: renamed from: e */
    private final TransportInternal f73042e;

    TransportImpl(TransportContext transportContext, String str, Encoding encoding, Transformer transformer, TransportInternal transportInternal) {
        this.f73038a = transportContext;
        this.f73039b = str;
        this.f73040c = encoding;
        this.f73041d = transformer;
        this.f73042e = transportInternal;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: e */
    public static /* synthetic */ void m66815e(Exception exc) {
    }

    @Override // com.google.android.datatransport.Transport
    /* JADX INFO: renamed from: a */
    public void mo66592a(Event event, TransportScheduleCallback transportScheduleCallback) {
        this.f73042e.mo66817a(SendRequest.m66809a().mo66775e(this.f73038a).mo66773c(event).mo66776f(this.f73039b).mo66774d(this.f73041d).mo66772b(this.f73040c).mo66771a(), transportScheduleCallback);
    }

    @Override // com.google.android.datatransport.Transport
    /* JADX INFO: renamed from: b */
    public void mo66593b(Event event) {
        mo66592a(event, new TransportScheduleCallback() { // from class: com.google.android.datatransport.runtime.a
            @Override // com.google.android.datatransport.TransportScheduleCallback
            /* JADX INFO: renamed from: a */
            public final void mo66595a(Exception exc) {
                TransportImpl.m66815e(exc);
            }
        });
    }

    /* JADX INFO: renamed from: d */
    TransportContext m66816d() {
        return this.f73038a;
    }
}
