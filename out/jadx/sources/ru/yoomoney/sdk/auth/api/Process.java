package ru.yoomoney.sdk.auth.api;

import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.threeten.p424bp.OffsetDateTime;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(m150670d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\b`\u0018\u00002\u00020\u0001R\u0012\u0010\u0002\u001a\u00020\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005R\u0012\u0010\u0006\u001a\u00020\u0007X¦\u0004¢\u0006\u0006\u001a\u0004\b\b\u0010\tR\u0012\u0010\n\u001a\u00020\u000bX¦\u0004¢\u0006\u0006\u001a\u0004\b\f\u0010\r¨\u0006\u000e"}, m150671d2 = {"Lru/yoomoney/sdk/auth/api/Process;", "", "addToBackStack", "", "getAddToBackStack", "()Z", "expireAt", "Lorg/threeten/bp/OffsetDateTime;", "getExpireAt", "()Lorg/threeten/bp/OffsetDateTime;", "id", "", "getId", "()Ljava/lang/String;", "auth_release"}, m150672k = 1, m150673mv = {1, 7, 1}, m150675xi = 48)
public interface Process {
    boolean getAddToBackStack();

    @NotNull
    OffsetDateTime getExpireAt();

    @NotNull
    String getId();
}
