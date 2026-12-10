package org.apache.commons.p422io.function;

import java.util.function.Consumer;
import java.util.stream.Stream;

/* JADX INFO: renamed from: org.apache.commons.io.function.t */
/* JADX INFO: loaded from: classes7.dex */
public abstract /* synthetic */ class AbstractC25560t {
    static {
        IOConsumer iOConsumer = IOConsumer.f184851a;
    }

    /* JADX INFO: renamed from: a */
    public static Consumer m162600a(final IOConsumer iOConsumer) {
        return new Consumer() { // from class: org.apache.commons.io.function.r
            @Override // java.util.function.Consumer
            public final void accept(Object obj) {
                Uncheck.m162550a(iOConsumer, obj);
            }
        };
    }

    /* JADX INFO: renamed from: c */
    public static void m162602c(IOConsumer iOConsumer, Iterable iterable) {
        IOStreams.m162539c(IOStreams.m162544h(iterable), iOConsumer);
    }

    /* JADX INFO: renamed from: d */
    public static void m162603d(IOConsumer iOConsumer, Stream stream) {
        IOStreams.m162540d(stream, iOConsumer, new C25558s());
    }

    /* JADX INFO: renamed from: e */
    public static void m162604e(IOConsumer iOConsumer, Object... objArr) {
        IOStreams.m162539c(IOStreams.m162546j(objArr), iOConsumer);
    }

    /* JADX INFO: renamed from: f */
    public static void m162605f(Stream stream, IOConsumer iOConsumer) {
        IOStreams.m162541e(stream, iOConsumer);
    }

    /* JADX INFO: renamed from: g */
    public static /* synthetic */ void m162606g(Object obj) {
    }

    /* JADX INFO: renamed from: h */
    public static IOConsumer m162607h() {
        return IOConsumer.f184851a;
    }
}
