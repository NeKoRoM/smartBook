package ru.yoomoney.sdk.auth.events;

import androidx.core.app.NotificationCompat;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(m150670d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&¨\u0006\u0006"}, m150671d2 = {"Lru/yoomoney/sdk/auth/events/BusinessLogicEventListener;", "", "onNewEvent", "", NotificationCompat.CATEGORY_EVENT, "Lru/yoomoney/sdk/auth/events/BusinessLogicEvent;", "auth_release"}, m150672k = 1, m150673mv = {1, 7, 1}, m150675xi = 48)
public interface BusinessLogicEventListener {
    void onNewEvent(@NotNull BusinessLogicEvent event);
}
