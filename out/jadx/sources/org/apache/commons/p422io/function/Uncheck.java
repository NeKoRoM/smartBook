package org.apache.commons.p422io.function;

import java.io.IOException;
import java.io.UncheckedIOException;

/* JADX INFO: loaded from: classes7.dex */
public final class Uncheck {
    /* JADX INFO: renamed from: a */
    public static void m162550a(IOConsumer iOConsumer, Object obj) {
        try {
            iOConsumer.accept(obj);
        } catch (IOException e3) {
            throw m162556g(e3);
        }
    }

    /* JADX INFO: renamed from: b */
    public static void m162551b(IOTriConsumer iOTriConsumer, Object obj, Object obj2, Object obj3) {
        try {
            iOTriConsumer.mo162548a(obj, obj2, obj3);
        } catch (IOException e3) {
            throw m162556g(e3);
        }
    }

    /* JADX INFO: renamed from: c */
    public static Object m162552c(IOFunction iOFunction, Object obj) {
        try {
            return iOFunction.apply(obj);
        } catch (IOException e3) {
            throw m162556g(e3);
        }
    }

    /* JADX INFO: renamed from: d */
    public static Object m162553d(IOTriFunction iOTriFunction, Object obj, Object obj2, Object obj3) {
        try {
            return iOTriFunction.mo162549a(obj, obj2, obj3);
        } catch (IOException e3) {
            throw m162556g(e3);
        }
    }

    /* JADX INFO: renamed from: e */
    public static Object m162554e(IOSupplier iOSupplier) {
        try {
            return iOSupplier.get();
        } catch (IOException e3) {
            throw m162556g(e3);
        }
    }

    /* JADX INFO: renamed from: f */
    public static void m162555f(IORunnable iORunnable) {
        try {
            iORunnable.run();
        } catch (IOException e3) {
            throw m162556g(e3);
        }
    }

    /* JADX INFO: renamed from: g */
    private static UncheckedIOException m162556g(IOException iOException) {
        return AbstractC25551o0.m162598a(iOException);
    }
}
