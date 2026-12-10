package org.apache.commons.p422io.function;

import java.util.function.Consumer;

/* JADX INFO: loaded from: classes11.dex */
@FunctionalInterface
public interface IOConsumer<T> {

    /* JADX INFO: renamed from: a */
    public static final IOConsumer f184851a = new IOConsumer() { // from class: org.apache.commons.io.function.q
        @Override // org.apache.commons.p422io.function.IOConsumer
        /* JADX INFO: renamed from: a */
        public /* synthetic */ Consumer mo162527a() {
            return AbstractC25560t.m162600a(this);
        }

        @Override // org.apache.commons.p422io.function.IOConsumer
        public final void accept(Object obj) {
            AbstractC25560t.m162606g(obj);
        }
    };

    /* JADX INFO: renamed from: a */
    Consumer mo162527a();

    void accept(Object obj);
}
