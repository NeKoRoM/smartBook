package com.google.common.util.concurrent;

import com.google.common.annotations.GwtIncompatible;
import com.google.common.annotations.VisibleForTesting;
import java.io.PrintStream;
import java.util.Locale;
import java.util.logging.Level;
import java.util.logging.Logger;

/* JADX INFO: loaded from: classes6.dex */
@ElementTypesAreNonnullByDefault
@GwtIncompatible
public final class UncaughtExceptionHandlers {

    /* JADX INFO: loaded from: classes7.dex */
    @VisibleForTesting
    static final class Exiter implements Thread.UncaughtExceptionHandler {

        /* JADX INFO: renamed from: b */
        private static final Logger f88615b = Logger.getLogger(Exiter.class.getName());

        /* JADX INFO: renamed from: a */
        private final Runtime f88616a;

        @Override // java.lang.Thread.UncaughtExceptionHandler
        public void uncaughtException(Thread thread, Throwable th) {
            try {
                f88615b.log(Level.SEVERE, String.format(Locale.ROOT, "Caught an exception in %s.  Shutting down.", thread), th);
            } catch (Throwable th2) {
                try {
                    PrintStream printStream = System.err;
                    printStream.println(th.getMessage());
                    printStream.println(th2.getMessage());
                } finally {
                    this.f88616a.exit(1);
                }
            }
        }
    }
}
