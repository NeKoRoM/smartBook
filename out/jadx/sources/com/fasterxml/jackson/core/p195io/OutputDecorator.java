package com.fasterxml.jackson.core.p195io;

import java.io.OutputStream;
import java.io.Serializable;
import java.io.Writer;

/* JADX INFO: loaded from: classes4.dex */
public abstract class OutputDecorator implements Serializable {
    /* JADX INFO: renamed from: a */
    public abstract OutputStream m62326a(IOContext iOContext, OutputStream outputStream);

    /* JADX INFO: renamed from: b */
    public abstract Writer m62327b(IOContext iOContext, Writer writer);
}
