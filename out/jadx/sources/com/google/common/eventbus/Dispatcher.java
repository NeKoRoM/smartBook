package com.google.common.eventbus;

import com.google.common.collect.Queues;
import java.util.Queue;

/* JADX INFO: loaded from: classes2.dex */
@ElementTypesAreNonnullByDefault
abstract class Dispatcher {

    private static final class ImmediateDispatcher extends Dispatcher {

        /* JADX INFO: renamed from: a */
        private static final ImmediateDispatcher f87502a = new ImmediateDispatcher();

        private ImmediateDispatcher() {
        }
    }

    /* JADX INFO: loaded from: classes4.dex */
    private static final class LegacyAsyncDispatcher extends Dispatcher {

        private static final class EventWithSubscriber {
        }
    }

    /* JADX INFO: loaded from: classes.dex */
    private static final class PerThreadQueuedDispatcher extends Dispatcher {

        /* JADX INFO: renamed from: com.google.common.eventbus.Dispatcher$PerThreadQueuedDispatcher$1 */
        /* JADX INFO: loaded from: classes4.dex */
        class C112751 extends ThreadLocal<Queue<Event>> {
            /* JADX INFO: Access modifiers changed from: protected */
            @Override // java.lang.ThreadLocal
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public Queue initialValue() {
                return Queues.m80920a();
            }
        }

        /* JADX INFO: renamed from: com.google.common.eventbus.Dispatcher$PerThreadQueuedDispatcher$2 */
        /* JADX INFO: loaded from: classes6.dex */
        class C112762 extends ThreadLocal<Boolean> {
            /* JADX INFO: Access modifiers changed from: protected */
            @Override // java.lang.ThreadLocal
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public Boolean initialValue() {
                return Boolean.FALSE;
            }
        }

        private static final class Event {
        }
    }

    Dispatcher() {
    }
}
