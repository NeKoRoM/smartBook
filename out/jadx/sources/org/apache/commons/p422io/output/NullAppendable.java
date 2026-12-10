package org.apache.commons.p422io.output;

/* JADX INFO: loaded from: classes5.dex */
public class NullAppendable implements Appendable {

    /* JADX INFO: renamed from: b */
    public static final NullAppendable f185200b = new NullAppendable();

    private NullAppendable() {
    }

    @Override // java.lang.Appendable
    public Appendable append(char c3) {
        return this;
    }

    @Override // java.lang.Appendable
    public Appendable append(CharSequence charSequence) {
        return this;
    }

    @Override // java.lang.Appendable
    public Appendable append(CharSequence charSequence, int i3, int i4) {
        return this;
    }
}
