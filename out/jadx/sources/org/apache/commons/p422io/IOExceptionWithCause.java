package org.apache.commons.p422io;

import java.io.IOException;

/* JADX INFO: loaded from: classes2.dex */
@Deprecated
public class IOExceptionWithCause extends IOException {
    public IOExceptionWithCause(String str, Throwable th) {
        super(str, th);
    }
}
