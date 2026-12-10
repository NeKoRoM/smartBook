package org.jose4j.json.internal.json_simple.parser;

/* JADX INFO: loaded from: classes6.dex */
public class ParseException extends Exception {

    /* JADX INFO: renamed from: b */
    private int f186304b;

    /* JADX INFO: renamed from: c */
    private Object f186305c;

    /* JADX INFO: renamed from: d */
    private int f186306d;

    public ParseException(int i3, int i4, Object obj) {
        this.f186306d = i3;
        this.f186304b = i4;
        this.f186305c = obj;
    }

    @Override // java.lang.Throwable
    public String getMessage() {
        StringBuilder sb = new StringBuilder();
        int i3 = this.f186304b;
        if (i3 == 0) {
            sb.append("Unexpected character (");
            sb.append(this.f186305c);
            sb.append(") at position ");
            sb.append(this.f186306d);
            sb.append(".");
        } else if (i3 == 1) {
            sb.append("Unexpected token ");
            sb.append(this.f186305c);
            sb.append(" at position ");
            sb.append(this.f186306d);
            sb.append(".");
        } else if (i3 != 2) {
            sb.append("Unknown error at position ");
            sb.append(this.f186306d);
            sb.append(".");
        } else {
            sb.append("Unexpected exception at position ");
            sb.append(this.f186306d);
            sb.append(": ");
            sb.append(this.f186305c);
        }
        return sb.toString();
    }
}
