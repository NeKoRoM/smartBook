package ru.yoomoney.sdk.auth.events;

import androidx.core.app.NotificationCompat;
import java.util.Iterator;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(m150670d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0000\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u0010\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\bH\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\t"}, m150671d2 = {"Lru/yoomoney/sdk/auth/events/BusinessLogicEventSenderImpl;", "Lru/yoomoney/sdk/auth/events/BusinessLogicEventSender;", "eventSubscriber", "Lru/yoomoney/sdk/auth/events/BusinessLogicEventSubscriber;", "(Lru/yoomoney/sdk/auth/events/BusinessLogicEventSubscriber;)V", "send", "", NotificationCompat.CATEGORY_EVENT, "Lru/yoomoney/sdk/auth/events/BusinessLogicEvent;", "auth_release"}, m150672k = 1, m150673mv = {1, 7, 1}, m150675xi = 48)
public final class BusinessLogicEventSenderImpl implements BusinessLogicEventSender {

    @NotNull
    private final BusinessLogicEventSubscriber eventSubscriber;

    public BusinessLogicEventSenderImpl(@NotNull BusinessLogicEventSubscriber eventSubscriber) {
        Intrinsics.m151744j(eventSubscriber, "eventSubscriber");
        this.eventSubscriber = eventSubscriber;
    }

    @Override // ru.yoomoney.sdk.auth.events.BusinessLogicEventSender
    public void send(@NotNull BusinessLogicEvent event) {
        Intrinsics.m151744j(event, "event");
        Iterator<T> it = this.eventSubscriber.getSubscribers().iterator();
        while (it.hasNext()) {
            ((BusinessLogicEventListener) it.next()).onNewEvent(event);
        }
    }
}
