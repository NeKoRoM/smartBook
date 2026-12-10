package org.slf4j.helpers;

/* JADX INFO: loaded from: classes2.dex */
public class FormattingTuple {

    /* JADX INFO: renamed from: d */
    public static FormattingTuple f187549d = new FormattingTuple(null);

    /* JADX INFO: renamed from: a */
    private String f187550a;

    /* JADX INFO: renamed from: b */
    private Throwable f187551b;

    /* JADX INFO: renamed from: c */
    private Object[] f187552c;

    public FormattingTuple(String str) {
        this(str, null, null);
    }

    public FormattingTuple(String str, Object[] objArr, Throwable th) {
        this.f187550a = str;
        this.f187551b = th;
        this.f187552c = objArr;
    }

    /* JADX INFO: renamed from: a */
    public String m165298a() {
        return this.f187550a;
    }

    /* JADX INFO: renamed from: b */
    public Throwable m165299b() {
        return this.f187551b;
    }
}
