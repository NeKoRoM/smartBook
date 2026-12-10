package org.apache.commons.p422io.function;

import java.util.Comparator;
import java.util.Objects;
import java.util.Spliterator;
import java.util.function.Consumer;

/* JADX INFO: loaded from: classes8.dex */
final class UncheckedIOSpliterator<T> implements Spliterator<T> {

    /* JADX INFO: renamed from: a */
    private final IOSpliterator f184860a;

    @Override // java.util.Spliterator
    public int characteristics() {
        return this.f184860a.characteristics();
    }

    @Override // java.util.Spliterator
    public long estimateSize() {
        return this.f184860a.estimateSize();
    }

    @Override // java.util.Spliterator
    public void forEachRemaining(final Consumer consumer) {
        final IOSpliterator iOSpliterator = this.f184860a;
        Objects.requireNonNull(iOSpliterator);
        IOConsumer iOConsumer = new IOConsumer() { // from class: org.apache.commons.io.function.x0
            @Override // org.apache.commons.p422io.function.IOConsumer
            /* JADX INFO: renamed from: a */
            public /* synthetic */ Consumer mo162527a() {
                return AbstractC25560t.m162600a(this);
            }

            @Override // org.apache.commons.p422io.function.IOConsumer
            public final void accept(Object obj) {
                iOSpliterator.mo162531a((IOConsumer) obj);
            }
        };
        Objects.requireNonNull(consumer);
        Uncheck.m162550a(iOConsumer, new IOConsumer() { // from class: org.apache.commons.io.function.y0
            @Override // org.apache.commons.p422io.function.IOConsumer
            /* JADX INFO: renamed from: a */
            public /* synthetic */ Consumer mo162527a() {
                return AbstractC25560t.m162600a(this);
            }

            @Override // org.apache.commons.p422io.function.IOConsumer
            public final void accept(Object obj) {
                consumer.accept(obj);
            }
        });
    }

    @Override // java.util.Spliterator
    public Comparator getComparator() {
        return this.f184860a.getComparator().m162526a();
    }

    @Override // java.util.Spliterator
    public long getExactSizeIfKnown() {
        return this.f184860a.getExactSizeIfKnown();
    }

    @Override // java.util.Spliterator
    public boolean hasCharacteristics(int i3) {
        return this.f184860a.hasCharacteristics(i3);
    }

    @Override // java.util.Spliterator
    public boolean tryAdvance(final Consumer consumer) {
        final IOSpliterator iOSpliterator = this.f184860a;
        Objects.requireNonNull(iOSpliterator);
        IOFunction iOFunction = new IOFunction() { // from class: org.apache.commons.io.function.u0
            @Override // org.apache.commons.p422io.function.IOFunction
            public final Object apply(Object obj) {
                return Boolean.valueOf(iOSpliterator.mo162532b((IOConsumer) obj));
            }
        };
        Objects.requireNonNull(consumer);
        return ((Boolean) Uncheck.m162552c(iOFunction, new IOConsumer() { // from class: org.apache.commons.io.function.v0
            @Override // org.apache.commons.p422io.function.IOConsumer
            /* JADX INFO: renamed from: a */
            public /* synthetic */ Consumer mo162527a() {
                return AbstractC25560t.m162600a(this);
            }

            @Override // org.apache.commons.p422io.function.IOConsumer
            public final void accept(Object obj) {
                consumer.accept(obj);
            }
        })).booleanValue();
    }

    @Override // java.util.Spliterator
    public Spliterator trySplit() {
        final IOSpliterator iOSpliterator = this.f184860a;
        Objects.requireNonNull(iOSpliterator);
        return ((IOSpliterator) Uncheck.m162554e(new IOSupplier() { // from class: org.apache.commons.io.function.w0
            @Override // org.apache.commons.p422io.function.IOSupplier
            public final Object get() {
                return iOSpliterator.trySplit();
            }
        })).mo162530C();
    }
}
