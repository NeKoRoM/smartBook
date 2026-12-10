package org.apache.commons.p422io.function;

import java.util.Objects;
import java.util.Spliterator;

/* JADX INFO: loaded from: classes10.dex */
final class IOSpliteratorAdapter<T> implements IOSpliterator<T> {

    /* JADX INFO: renamed from: a */
    private final Spliterator f184853a;

    IOSpliteratorAdapter(Spliterator spliterator) {
        Objects.requireNonNull(spliterator, "delegate");
        this.f184853a = AbstractC25529d0.m162570a(spliterator);
    }

    /* JADX INFO: renamed from: c */
    static IOSpliteratorAdapter m162533c(Spliterator spliterator) {
        return new IOSpliteratorAdapter(spliterator);
    }

    @Override // org.apache.commons.p422io.function.IOSpliterator
    /* JADX INFO: renamed from: C */
    public Spliterator mo162530C() {
        return this.f184853a;
    }

    @Override // org.apache.commons.p422io.function.IOSpliterator
    /* JADX INFO: renamed from: a */
    public /* synthetic */ void mo162531a(IOConsumer iOConsumer) {
        AbstractC25527c0.m162563c(this, iOConsumer);
    }

    @Override // org.apache.commons.p422io.function.IOSpliterator
    /* JADX INFO: renamed from: b */
    public /* synthetic */ boolean mo162532b(IOConsumer iOConsumer) {
        return AbstractC25527c0.m162567g(this, iOConsumer);
    }

    @Override // org.apache.commons.p422io.function.IOSpliterator
    public /* synthetic */ int characteristics() {
        return AbstractC25527c0.m162561a(this);
    }

    @Override // org.apache.commons.p422io.function.IOSpliterator
    public /* synthetic */ long estimateSize() {
        return AbstractC25527c0.m162562b(this);
    }

    @Override // org.apache.commons.p422io.function.IOSpliterator
    public /* synthetic */ IOComparator getComparator() {
        return AbstractC25527c0.m162564d(this);
    }

    @Override // org.apache.commons.p422io.function.IOSpliterator
    public /* synthetic */ long getExactSizeIfKnown() {
        return AbstractC25527c0.m162565e(this);
    }

    @Override // org.apache.commons.p422io.function.IOSpliterator
    public /* synthetic */ boolean hasCharacteristics(int i3) {
        return AbstractC25527c0.m162566f(this, i3);
    }

    @Override // org.apache.commons.p422io.function.IOSpliterator
    public /* synthetic */ IOSpliterator trySplit() {
        return AbstractC25527c0.m162568h(this);
    }
}
