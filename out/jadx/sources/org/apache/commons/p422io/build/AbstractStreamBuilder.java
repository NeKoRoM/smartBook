package org.apache.commons.p422io.build;

import java.io.InputStream;
import java.io.OutputStream;
import java.io.Writer;
import java.nio.charset.Charset;
import java.nio.file.OpenOption;
import java.nio.file.Path;
import java.util.function.IntUnaryOperator;
import okio.Segment;
import org.apache.commons.p422io.Charsets;
import org.apache.commons.p422io.build.AbstractStreamBuilder;
import org.apache.commons.p422io.file.PathUtils;

/* JADX INFO: loaded from: classes4.dex */
public abstract class AbstractStreamBuilder<T, B extends AbstractStreamBuilder<T, B>> extends AbstractOriginSupplier<T, B> {

    /* JADX INFO: renamed from: j */
    private static final OpenOption[] f184664j = PathUtils.f184746j;

    /* JADX INFO: renamed from: b */
    private int f184665b = Segment.SIZE;

    /* JADX INFO: renamed from: c */
    private int f184666c = Segment.SIZE;

    /* JADX INFO: renamed from: d */
    private int f184667d = Integer.MAX_VALUE;

    /* JADX INFO: renamed from: e */
    private Charset f184668e = Charset.defaultCharset();

    /* JADX INFO: renamed from: f */
    private Charset f184669f = Charset.defaultCharset();

    /* JADX INFO: renamed from: g */
    private OpenOption[] f184670g = f184664j;

    /* JADX INFO: renamed from: h */
    private final IntUnaryOperator f184671h;

    /* JADX INFO: renamed from: i */
    private IntUnaryOperator f184672i;

    public AbstractStreamBuilder() {
        IntUnaryOperator intUnaryOperator = new IntUnaryOperator() { // from class: org.apache.commons.io.build.c
            @Override // java.util.function.IntUnaryOperator
            public final int applyAsInt(int i3) {
                return this.f184673a.m162307r(i3);
            }
        };
        this.f184671h = intUnaryOperator;
        this.f184672i = intUnaryOperator;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: r */
    public /* synthetic */ int m162307r(int i3) {
        int i4 = this.f184667d;
        return i3 > i4 ? m162308t(i3, i4) : i3;
    }

    /* JADX INFO: renamed from: t */
    private int m162308t(int i3, int i4) {
        throw new IllegalArgumentException(String.format("Request %,d exceeds maximum %,d", Integer.valueOf(i3), Integer.valueOf(i4)));
    }

    /* JADX INFO: renamed from: j */
    protected int m162309j() {
        return this.f184665b;
    }

    /* JADX INFO: renamed from: k */
    protected CharSequence m162310k() {
        return m162301b().mo162292c(m162311l());
    }

    /* JADX INFO: renamed from: l */
    public Charset m162311l() {
        return this.f184668e;
    }

    /* JADX INFO: renamed from: m */
    protected InputStream m162312m() {
        return m162301b().mo162294e(m162313n());
    }

    /* JADX INFO: renamed from: n */
    protected OpenOption[] m162313n() {
        return this.f184670g;
    }

    /* JADX INFO: renamed from: o */
    protected OutputStream m162314o() {
        return m162301b().mo162295f(m162313n());
    }

    /* JADX INFO: renamed from: p */
    protected Path m162315p() {
        return m162301b().mo162296g();
    }

    /* JADX INFO: renamed from: q */
    protected Writer m162316q() {
        return m162301b().mo162298i(m162311l(), m162313n());
    }

    /* JADX INFO: renamed from: s */
    public AbstractStreamBuilder m162317s(Charset charset) {
        this.f184668e = Charsets.m162180b(charset, this.f184669f);
        return (AbstractStreamBuilder) m162318a();
    }
}
