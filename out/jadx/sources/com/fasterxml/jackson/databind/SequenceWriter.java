package com.fasterxml.jackson.databind;

import com.fasterxml.jackson.core.JsonGenerator;
import com.fasterxml.jackson.core.Versioned;
import java.io.Closeable;
import java.io.Flushable;

/* JADX INFO: loaded from: classes8.dex */
public class SequenceWriter implements Versioned, Closeable, Flushable {

    /* JADX INFO: renamed from: b */
    protected final JsonGenerator f70191b;

    /* JADX INFO: renamed from: c */
    protected final boolean f70192c;

    /* JADX INFO: renamed from: d */
    protected boolean f70193d;

    /* JADX INFO: renamed from: f */
    protected boolean f70194f;

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        if (this.f70194f) {
            return;
        }
        this.f70194f = true;
        if (this.f70193d) {
            this.f70193d = false;
            this.f70191b.mo61962s0();
        }
        if (this.f70192c) {
            this.f70191b.close();
        }
    }

    @Override // java.io.Flushable
    public void flush() {
        if (this.f70194f) {
            return;
        }
        this.f70191b.flush();
    }
}
