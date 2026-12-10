package ru.yoomoney.sdk.auth.events;

import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import java.util.List;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes12.dex */
@Metadata(m150670d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J\u000e\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003H&J\u0010\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u0004H&J\u0010\u0010\b\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u0004H&¨\u0006\t"}, m150671d2 = {"Lru/yoomoney/sdk/auth/events/BusinessLogicEventSubscriber;", "", "getSubscribers", "", "Lru/yoomoney/sdk/auth/events/BusinessLogicEventListener;", "subscribe", "", ServiceSpecificExtraArgs.CastExtraArgs.LISTENER, "unsubscribe", "auth_release"}, m150672k = 1, m150673mv = {1, 7, 1}, m150675xi = 48)
public interface BusinessLogicEventSubscriber {
    @NotNull
    List<BusinessLogicEventListener> getSubscribers();

    void subscribe(@NotNull BusinessLogicEventListener listener);

    void unsubscribe(@NotNull BusinessLogicEventListener listener);
}
