package org.apache.commons.p422io;

import java.io.IOException;
import java.io.Serializable;

/* JADX INFO: loaded from: classes13.dex */
public class TaggedIOException extends IOExceptionWithCause {

    /* JADX INFO: renamed from: b */
    private final Serializable f184659b;

    public TaggedIOException(IOException iOException, Serializable serializable) {
        super(iOException.getMessage(), iOException);
        this.f184659b = serializable;
    }

    @Override // java.lang.Throwable
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public synchronized IOException getCause() {
        return (IOException) super.getCause();
    }
}
