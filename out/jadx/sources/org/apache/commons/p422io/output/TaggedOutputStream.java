package org.apache.commons.p422io.output;

import java.io.IOException;
import java.io.Serializable;
import org.apache.commons.p422io.TaggedIOException;

/* JADX INFO: loaded from: classes8.dex */
public class TaggedOutputStream extends ProxyOutputStream {

    /* JADX INFO: renamed from: b */
    private final Serializable f185209b;

    @Override // org.apache.commons.p422io.output.ProxyOutputStream
    /* JADX INFO: renamed from: c */
    protected void mo162931c(IOException iOException) throws TaggedIOException {
        throw new TaggedIOException(iOException, this.f185209b);
    }
}
