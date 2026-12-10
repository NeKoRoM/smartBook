package ru.yoomoney.sdk.auth.transferData;

import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import ru.yoomoney.sdk.auth.YooMoneyAuth;
import ru.yoomoney.sdk.auth.api.Result;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(m150670d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\bf\u0018\u00002\u00020\u0001J\u0016\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\u0006\u0010\u0005\u001a\u00020\u0004H&J\u0016\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\u0006\u0010\u0007\u001a\u00020\u0004H&¨\u0006\b"}, m150671d2 = {"Lru/yoomoney/sdk/auth/transferData/TransferDataRepository;", "", "getData", "Lru/yoomoney/sdk/auth/api/Result;", "", YooMoneyAuth.KEY_CRYPTOGRAM, "prepareData", "json", "auth_release"}, m150672k = 1, m150673mv = {1, 7, 1}, m150675xi = 48)
public interface TransferDataRepository {
    @NotNull
    Result<String> getData(@NotNull String cryptogram);

    @NotNull
    Result<String> prepareData(@NotNull String json);
}
