package org.apache.commons.p422io.input;

import java.io.IOException;
import java.io.Serializable;
import org.apache.commons.p422io.TaggedIOException;

/* JADX INFO: loaded from: classes2.dex */
public class TaggedReader extends ProxyReader {

    /* JADX INFO: renamed from: b */
    private final Serializable f185012b;

    @Override // org.apache.commons.p422io.input.ProxyReader
    /* JADX INFO: renamed from: c */
    protected void mo162682c(IOException iOException) throws TaggedIOException {
        throw new TaggedIOException(iOException, this.f185012b);
    }
}
