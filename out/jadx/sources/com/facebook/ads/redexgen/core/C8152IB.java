package com.facebook.ads.redexgen.core;

import java.io.BufferedOutputStream;
import java.io.OutputStream;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.IB */
/* JADX INFO: loaded from: assets/audience_network.dex */
public final class C8152IB extends BufferedOutputStream {
    public boolean A00;

    public C8152IB(OutputStream outputStream) {
        super(outputStream);
    }

    public C8152IB(OutputStream outputStream, int i3) {
        super(outputStream, i3);
    }

    public final void A00(OutputStream outputStream) {
        AbstractC8120Hf.A04(this.A00);
        this.out = outputStream;
        this.count = 0;
        this.A00 = false;
    }

    @Override // java.io.FilterOutputStream, java.io.OutputStream, java.io.Closeable, java.lang.AutoCloseable
    public final void close() throws Throwable {
        this.A00 = true;
        Throwable e3 = null;
        try {
            flush();
        } catch (Throwable th) {
            e3 = th;
        }
        try {
            this.out.close();
        } catch (Throwable thrown) {
            if (e3 == null) {
                e3 = thrown;
            }
        }
        if (e3 != null) {
            AbstractC8161IK.A0Y(e3);
            throw null;
        }
    }
}
