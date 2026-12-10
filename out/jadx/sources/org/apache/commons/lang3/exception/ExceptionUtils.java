package org.apache.commons.lang3.exception;

import java.io.PrintWriter;
import java.io.StringWriter;
import java.io.Writer;

/* JADX INFO: loaded from: classes10.dex */
public class ExceptionUtils {

    /* JADX INFO: renamed from: a */
    private static final String[] f185642a = {"getCause", "getNextException", "getTargetException", "getException", "getSourceException", "getRootCause", "getCausedByException", "getNested", "getLinkedException", "getNestedException", "getLinkedCause", "getThrowable"};

    /* JADX INFO: renamed from: a */
    public static String m163318a(Throwable th) {
        StringWriter stringWriter = new StringWriter();
        th.printStackTrace(new PrintWriter((Writer) stringWriter, true));
        return stringWriter.getBuffer().toString();
    }

    /* JADX INFO: renamed from: b */
    public static Object m163319b(Throwable th) {
        return m163320c(th);
    }

    /* JADX INFO: renamed from: c */
    private static Object m163320c(Throwable th) throws Throwable {
        throw th;
    }
}
