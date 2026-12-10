package com.fasterxml.jackson.core.p195io;

import java.io.InputStream;
import java.io.Reader;
import java.io.Serializable;

/* JADX INFO: loaded from: classes4.dex */
public abstract class InputDecorator implements Serializable {
    /* JADX INFO: renamed from: a */
    public abstract InputStream m62275a(IOContext iOContext, InputStream inputStream);

    /* JADX INFO: renamed from: b */
    public abstract Reader m62276b(IOContext iOContext, Reader reader);
}
