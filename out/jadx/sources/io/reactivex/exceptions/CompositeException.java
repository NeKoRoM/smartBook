package io.reactivex.exceptions;

import java.io.PrintStream;
import java.io.PrintWriter;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;

/* JADX INFO: loaded from: classes6.dex */
public final class CompositeException extends RuntimeException {

    /* JADX INFO: renamed from: b */
    private final List f170702b;

    /* JADX INFO: renamed from: c */
    private final String f170703c;

    /* JADX INFO: renamed from: d */
    private Throwable f170704d;

    static final class CompositeExceptionCausalChain extends RuntimeException {
        CompositeExceptionCausalChain() {
        }

        @Override // java.lang.Throwable
        public String getMessage() {
            return "Chain of Causes for CompositeException In Order Received =>";
        }
    }

    /* JADX INFO: loaded from: classes10.dex */
    static abstract class PrintStreamOrWriter {
        PrintStreamOrWriter() {
        }

        /* JADX INFO: renamed from: a */
        abstract void mo149472a(Object obj);
    }

    /* JADX INFO: loaded from: classes12.dex */
    static final class WrappedPrintStream extends PrintStreamOrWriter {

        /* JADX INFO: renamed from: a */
        private final PrintStream f170705a;

        WrappedPrintStream(PrintStream printStream) {
            this.f170705a = printStream;
        }

        @Override // io.reactivex.exceptions.CompositeException.PrintStreamOrWriter
        /* JADX INFO: renamed from: a */
        void mo149472a(Object obj) {
            this.f170705a.println(obj);
        }
    }

    /* JADX INFO: loaded from: classes10.dex */
    static final class WrappedPrintWriter extends PrintStreamOrWriter {

        /* JADX INFO: renamed from: a */
        private final PrintWriter f170706a;

        WrappedPrintWriter(PrintWriter printWriter) {
            this.f170706a = printWriter;
        }

        @Override // io.reactivex.exceptions.CompositeException.PrintStreamOrWriter
        /* JADX INFO: renamed from: a */
        void mo149472a(Object obj) {
            this.f170706a.println(obj);
        }
    }

    public CompositeException(Iterable iterable) {
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        ArrayList arrayList = new ArrayList();
        if (iterable != null) {
            Iterator it = iterable.iterator();
            while (it.hasNext()) {
                Throwable th = (Throwable) it.next();
                if (th instanceof CompositeException) {
                    linkedHashSet.addAll(((CompositeException) th).m149470b());
                } else if (th != null) {
                    linkedHashSet.add(th);
                } else {
                    linkedHashSet.add(new NullPointerException("Throwable was null!"));
                }
            }
        } else {
            linkedHashSet.add(new NullPointerException("errors was null"));
        }
        if (linkedHashSet.isEmpty()) {
            throw new IllegalArgumentException("errors is empty");
        }
        arrayList.addAll(linkedHashSet);
        List listUnmodifiableList = Collections.unmodifiableList(arrayList);
        this.f170702b = listUnmodifiableList;
        this.f170703c = listUnmodifiableList.size() + " exceptions occurred. ";
    }

    public CompositeException(Throwable... thArr) {
        this(thArr == null ? Collections.singletonList(new NullPointerException("exceptions was null")) : Arrays.asList(thArr));
    }

    /* JADX INFO: renamed from: a */
    private void m149467a(StringBuilder sb, Throwable th, String str) {
        sb.append(str);
        sb.append(th);
        sb.append('\n');
        for (StackTraceElement stackTraceElement : th.getStackTrace()) {
            sb.append("\t\tat ");
            sb.append(stackTraceElement);
            sb.append('\n');
        }
        if (th.getCause() != null) {
            sb.append("\tCaused by: ");
            m149467a(sb, th.getCause(), "");
        }
    }

    /* JADX INFO: renamed from: c */
    private List m149468c(Throwable th) {
        ArrayList arrayList = new ArrayList();
        Throwable cause = th.getCause();
        if (cause != null && cause != th) {
            while (true) {
                arrayList.add(cause);
                Throwable cause2 = cause.getCause();
                if (cause2 == null || cause2 == cause) {
                    break;
                }
                cause = cause2;
            }
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: e */
    private void m149469e(PrintStreamOrWriter printStreamOrWriter) {
        StringBuilder sb = new StringBuilder(128);
        sb.append(this);
        sb.append('\n');
        for (StackTraceElement stackTraceElement : getStackTrace()) {
            sb.append("\tat ");
            sb.append(stackTraceElement);
            sb.append('\n');
        }
        int i3 = 1;
        for (Throwable th : this.f170702b) {
            sb.append("  ComposedException ");
            sb.append(i3);
            sb.append(" :\n");
            m149467a(sb, th, "\t");
            i3++;
        }
        printStreamOrWriter.mo149472a(sb.toString());
    }

    /* JADX INFO: renamed from: b */
    public List m149470b() {
        return this.f170702b;
    }

    /* JADX INFO: renamed from: d */
    Throwable m149471d(Throwable th) {
        Throwable cause = th.getCause();
        if (cause == null || th == cause) {
            return th;
        }
        while (true) {
            Throwable cause2 = cause.getCause();
            if (cause2 == null || cause2 == cause) {
                break;
            }
            cause = cause2;
        }
        return cause;
    }

    @Override // java.lang.Throwable
    public synchronized Throwable getCause() {
        try {
            if (this.f170704d == null) {
                CompositeExceptionCausalChain compositeExceptionCausalChain = new CompositeExceptionCausalChain();
                HashSet hashSet = new HashSet();
                Throwable thM149471d = compositeExceptionCausalChain;
                for (Throwable runtimeException : this.f170702b) {
                    if (!hashSet.contains(runtimeException)) {
                        hashSet.add(runtimeException);
                        for (Throwable th : m149468c(runtimeException)) {
                            if (hashSet.contains(th)) {
                                runtimeException = new RuntimeException("Duplicate found in causal chain so cropping to prevent loop ...");
                            } else {
                                hashSet.add(th);
                            }
                        }
                        try {
                            thM149471d.initCause(runtimeException);
                        } catch (Throwable unused) {
                        }
                        thM149471d = m149471d(thM149471d);
                    }
                }
                this.f170704d = compositeExceptionCausalChain;
            }
        } catch (Throwable th2) {
            throw th2;
        }
        return this.f170704d;
    }

    @Override // java.lang.Throwable
    public String getMessage() {
        return this.f170703c;
    }

    @Override // java.lang.Throwable
    public void printStackTrace() {
        printStackTrace(System.err);
    }

    @Override // java.lang.Throwable
    public void printStackTrace(PrintStream printStream) {
        m149469e(new WrappedPrintStream(printStream));
    }

    @Override // java.lang.Throwable
    public void printStackTrace(PrintWriter printWriter) {
        m149469e(new WrappedPrintWriter(printWriter));
    }
}
