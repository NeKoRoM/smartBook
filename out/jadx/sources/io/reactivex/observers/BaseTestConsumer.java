package io.reactivex.observers;

import io.reactivex.disposables.Disposable;
import io.reactivex.observers.BaseTestConsumer;
import java.util.List;
import java.util.concurrent.CountDownLatch;

/* JADX INFO: loaded from: classes8.dex */
public abstract class BaseTestConsumer<T, U extends BaseTestConsumer<T, U>> implements Disposable {

    /* JADX INFO: renamed from: b */
    protected final CountDownLatch f175071b;

    /* JADX INFO: renamed from: c */
    protected final List f175072c;

    /* JADX INFO: renamed from: d */
    protected final List f175073d;

    /* JADX INFO: renamed from: f */
    protected long f175074f;

    /* JADX INFO: renamed from: g */
    protected Thread f175075g;

    /* JADX INFO: renamed from: h */
    protected boolean f175076h;

    /* JADX INFO: renamed from: i */
    protected int f175077i;

    /* JADX INFO: renamed from: j */
    protected int f175078j;

    /* JADX INFO: loaded from: classes7.dex */
    public enum TestWaitStrategy implements Runnable {
        SPIN { // from class: io.reactivex.observers.BaseTestConsumer.TestWaitStrategy.1
            @Override // java.lang.Runnable
            public void run() {
            }
        },
        YIELD { // from class: io.reactivex.observers.BaseTestConsumer.TestWaitStrategy.2
            @Override // java.lang.Runnable
            public void run() {
                Thread.yield();
            }
        },
        SLEEP_1MS { // from class: io.reactivex.observers.BaseTestConsumer.TestWaitStrategy.3
            @Override // java.lang.Runnable
            public void run() {
                TestWaitStrategy.m150503a(1);
            }
        },
        SLEEP_10MS { // from class: io.reactivex.observers.BaseTestConsumer.TestWaitStrategy.4
            @Override // java.lang.Runnable
            public void run() {
                TestWaitStrategy.m150503a(10);
            }
        },
        SLEEP_100MS { // from class: io.reactivex.observers.BaseTestConsumer.TestWaitStrategy.5
            @Override // java.lang.Runnable
            public void run() {
                TestWaitStrategy.m150503a(100);
            }
        },
        SLEEP_1000MS { // from class: io.reactivex.observers.BaseTestConsumer.TestWaitStrategy.6
            @Override // java.lang.Runnable
            public void run() {
                TestWaitStrategy.m150503a(1000);
            }
        };

        /* JADX INFO: renamed from: a */
        static void m150503a(int i3) {
            try {
                Thread.sleep(i3);
            } catch (InterruptedException e3) {
                throw new RuntimeException(e3);
            }
        }
    }
}
