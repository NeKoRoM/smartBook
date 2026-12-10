package org.apache.commons.p422io.build;

import java.io.Reader;
import java.io.Writer;
import org.apache.commons.p422io.build.AbstractOriginSupplier;

/* JADX INFO: loaded from: classes10.dex */
public abstract class AbstractOriginSupplier<T, B extends AbstractOriginSupplier<T, B>> extends AbstractSupplier<T, B> {

    /* JADX INFO: renamed from: a */
    private AbstractOrigin f184663a;

    /* JADX INFO: renamed from: d */
    protected static AbstractOrigin.ReaderOrigin m162299d(Reader reader) {
        return new AbstractOrigin.ReaderOrigin(reader);
    }

    /* JADX INFO: renamed from: e */
    protected static AbstractOrigin.WriterOrigin m162300e(Writer writer) {
        return new AbstractOrigin.WriterOrigin(writer);
    }

    /* JADX INFO: renamed from: b */
    protected AbstractOrigin m162301b() {
        AbstractOrigin abstractOrigin = this.f184663a;
        if (abstractOrigin != null) {
            return abstractOrigin;
        }
        throw new IllegalStateException("origin == null");
    }

    /* JADX INFO: renamed from: c */
    protected AbstractOrigin m162302c() {
        return this.f184663a;
    }

    /* JADX INFO: renamed from: f */
    protected AbstractOriginSupplier mo162303f(AbstractOrigin abstractOrigin) {
        this.f184663a = abstractOrigin;
        return (AbstractOriginSupplier) m162318a();
    }

    /* JADX INFO: renamed from: g */
    public AbstractOriginSupplier m162304g(Reader reader) {
        return mo162303f(m162299d(reader));
    }

    /* JADX INFO: renamed from: h */
    public AbstractOriginSupplier m162305h(Writer writer) {
        return mo162303f(m162300e(writer));
    }
}
