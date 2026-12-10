package org.jose4j.lang;

/* JADX INFO: loaded from: classes3.dex */
public class ExceptionHelp {
    /* JADX INFO: renamed from: a */
    public static String m164074a(Throwable th) {
        StringBuilder sb = new StringBuilder();
        sb.append(th);
        while (th.getCause() != null) {
            th = th.getCause();
            sb.append("; caused by: ");
            sb.append(th);
        }
        return sb.toString();
    }
}
