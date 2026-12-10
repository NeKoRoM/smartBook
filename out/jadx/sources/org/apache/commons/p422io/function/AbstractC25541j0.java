package org.apache.commons.p422io.function;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;
import java.util.function.BiFunction;
import java.util.function.Consumer;
import java.util.stream.Stream;
import org.apache.commons.p422io.IOExceptionList;

/* JADX INFO: renamed from: org.apache.commons.io.function.j0 */
/* JADX INFO: loaded from: classes9.dex */
public abstract /* synthetic */ class AbstractC25541j0 {
    /* JADX INFO: renamed from: a */
    public static void m162580a(IOStream iOStream, IOConsumer iOConsumer, final BiFunction biFunction) throws IOExceptionList {
        final AtomicReference atomicReference = new AtomicReference();
        final AtomicInteger atomicInteger = new AtomicInteger();
        final IOConsumer iOConsumerM162547k = IOStreams.m162547k(iOConsumer);
        AbstractC25533f0.m162573a(iOStream.mo162523C()).forEach(new Consumer() { // from class: org.apache.commons.io.function.i0
            @Override // java.util.function.Consumer
            public final void accept(Object obj) {
                AbstractC25541j0.m162583d(iOConsumerM162547k, atomicReference, biFunction, atomicInteger, obj);
            }
        });
        IOExceptionList.m162240a((List) atomicReference.get(), null);
    }

    /* JADX INFO: renamed from: b */
    public static IOStream m162581b(Stream stream) {
        return IOStreamAdapter.m162535a(stream);
    }

    /* JADX INFO: renamed from: c */
    public static IOStream m162582c() {
        return IOStreamAdapter.m162535a(Stream.empty());
    }

    /* JADX INFO: renamed from: d */
    public static /* synthetic */ void m162583d(IOConsumer iOConsumer, AtomicReference atomicReference, BiFunction biFunction, AtomicInteger atomicInteger, Object obj) {
        try {
            iOConsumer.accept(obj);
        } catch (IOException e3) {
            if (atomicReference.get() == null) {
                atomicReference.set(new ArrayList());
            }
            if (biFunction != null) {
                ((List) atomicReference.get()).add((IOException) biFunction.apply(Integer.valueOf(atomicInteger.get()), e3));
            }
        }
        atomicInteger.incrementAndGet();
    }
}
