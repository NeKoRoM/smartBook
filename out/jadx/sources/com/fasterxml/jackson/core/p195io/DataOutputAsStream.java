package com.fasterxml.jackson.core.p195io;

import java.io.DataOutput;
import java.io.IOException;
import java.io.OutputStream;

/* JADX INFO: loaded from: classes4.dex */
public class DataOutputAsStream extends OutputStream {

    /* JADX INFO: renamed from: b */
    protected final DataOutput f69634b;

    @Override // java.io.OutputStream
    public void write(int i3) throws IOException {
        this.f69634b.write(i3);
    }

    @Override // java.io.OutputStream
    public void write(byte[] bArr) throws IOException {
        this.f69634b.write(bArr, 0, bArr.length);
    }

    @Override // java.io.OutputStream
    public void write(byte[] bArr, int i3, int i4) throws IOException {
        this.f69634b.write(bArr, i3, i4);
    }
}
