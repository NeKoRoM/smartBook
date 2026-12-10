package androidx.constraintlayout.core.parser;

/* JADX INFO: loaded from: classes.dex */
public class CLParsingException extends Exception {

    /* JADX INFO: renamed from: b */
    private final String f32602b;

    /* JADX INFO: renamed from: c */
    private final int f32603c;

    /* JADX INFO: renamed from: d */
    private final String f32604d;

    public CLParsingException(String str, CLElement cLElement) {
        super(str);
        this.f32602b = str;
        if (cLElement != null) {
            this.f32604d = cLElement.m24781n();
            this.f32603c = cLElement.m24780m();
        } else {
            this.f32604d = "unknown";
            this.f32603c = 0;
        }
    }

    /* JADX INFO: renamed from: a */
    public String m24802a() {
        return this.f32602b + " (" + this.f32604d + " at line " + this.f32603c + ")";
    }

    @Override // java.lang.Throwable
    public String toString() {
        return "CLParsingException (" + hashCode() + ") : " + m24802a();
    }
}
