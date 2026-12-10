package org.apache.commons.p422io.input;

import java.io.FilterReader;

/* JADX INFO: loaded from: classes7.dex */
public class CloseShieldReader extends ProxyReader {
    @Override // org.apache.commons.p422io.input.ProxyReader, java.io.FilterReader, java.io.Reader, java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        ((FilterReader) this).in = ClosedReader.f184930b;
    }
}
