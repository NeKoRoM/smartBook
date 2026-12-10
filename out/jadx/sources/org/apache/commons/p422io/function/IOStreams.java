package org.apache.commons.p422io.function;

import java.io.IOException;
import java.util.function.BiFunction;
import java.util.function.Consumer;
import java.util.stream.Stream;
import java.util.stream.StreamSupport;

/* JADX INFO: loaded from: classes2.dex */
final class IOStreams {

    /* JADX INFO: renamed from: a */
    static final Object f184857a = new Object();

    /* JADX INFO: renamed from: c */
    static void m162539c(Stream stream, IOConsumer iOConsumer) {
        m162540d(stream, iOConsumer, new BiFunction() { // from class: org.apache.commons.io.function.n0
            @Override // java.util.function.BiFunction
            public final Object apply(Object obj, Object obj2) {
                return IOStreams.m162542f((Integer) obj, (IOException) obj2);
            }
        });
    }

    /* JADX INFO: renamed from: d */
    static void m162540d(Stream stream, IOConsumer iOConsumer, BiFunction biFunction) {
        AbstractC25541j0.m162581b(stream).mo162534N0(iOConsumer, new C25558s());
    }

    /* JADX INFO: renamed from: e */
    static void m162541e(Stream stream, IOConsumer iOConsumer) {
        final IOConsumer iOConsumerM162547k = m162547k(iOConsumer);
        m162545i(stream).forEach(new Consumer() { // from class: org.apache.commons.io.function.m0
            @Override // java.util.function.Consumer
            public final void accept(Object obj) throws Throwable {
                Erase.m162520a(iOConsumerM162547k, obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: f */
    public static /* synthetic */ IOException m162542f(Integer num, IOException iOException) {
        return iOException;
    }

    /* JADX INFO: renamed from: h */
    static Stream m162544h(Iterable iterable) {
        return iterable == null ? Stream.empty() : StreamSupport.stream(iterable.spliterator(), false);
    }

    /* JADX INFO: renamed from: i */
    static Stream m162545i(Stream stream) {
        return stream == null ? Stream.empty() : stream;
    }

    /* JADX INFO: renamed from: j */
    static Stream m162546j(Object... objArr) {
        return objArr == null ? Stream.empty() : Stream.of(objArr);
    }

    /* JADX INFO: renamed from: k */
    static IOConsumer m162547k(IOConsumer iOConsumer) {
        return iOConsumer != null ? iOConsumer : AbstractC25560t.m162607h();
    }
}
