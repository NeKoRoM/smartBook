package org.apache.commons.p422io.output;

import java.io.IOException;
import java.io.Serializable;
import org.apache.commons.p422io.TaggedIOException;

/* JADX INFO: loaded from: classes12.dex */
public class TaggedWriter extends ProxyWriter {

    /* JADX INFO: renamed from: b */
    private final Serializable f185210b;

    @Override // org.apache.commons.p422io.output.ProxyWriter
    /* JADX INFO: renamed from: c */
    protected void mo162934c(IOException iOException) throws TaggedIOException {
        throw new TaggedIOException(iOException, this.f185210b);
    }
}
