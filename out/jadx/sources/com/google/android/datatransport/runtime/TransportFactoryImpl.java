package com.google.android.datatransport.runtime;

import com.google.android.datatransport.Encoding;
import com.google.android.datatransport.Transformer;
import com.google.android.datatransport.Transport;
import com.google.android.datatransport.TransportFactory;
import java.util.Set;

/* JADX INFO: loaded from: classes9.dex */
final class TransportFactoryImpl implements TransportFactory {

    /* JADX INFO: renamed from: a */
    private final Set f73035a;

    /* JADX INFO: renamed from: b */
    private final TransportContext f73036b;

    /* JADX INFO: renamed from: c */
    private final TransportInternal f73037c;

    TransportFactoryImpl(Set set, TransportContext transportContext, TransportInternal transportInternal) {
        this.f73035a = set;
        this.f73036b = transportContext;
        this.f73037c = transportInternal;
    }

    @Override // com.google.android.datatransport.TransportFactory
    /* JADX INFO: renamed from: a */
    public Transport mo66594a(String str, Class cls, Encoding encoding, Transformer transformer) {
        if (this.f73035a.contains(encoding)) {
            return new TransportImpl(this.f73036b, str, encoding, transformer, this.f73037c);
        }
        throw new IllegalArgumentException(String.format("%s is not supported byt this factory. Supported encodings are: %s.", encoding, this.f73035a));
    }
}
