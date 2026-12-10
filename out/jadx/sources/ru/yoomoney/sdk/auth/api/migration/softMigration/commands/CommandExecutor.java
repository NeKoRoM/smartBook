package ru.yoomoney.sdk.auth.api.migration.softMigration.commands;

import com.json.sdk.controller.InterfaceC14040f;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import ru.yoomoney.sdk.march.Command;

/* JADX INFO: loaded from: classes12.dex */
@Metadata(m150670d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b`\u0018\u0000*\b\b\u0000\u0010\u0001*\u00020\u0002*\u0012\b\u0001\u0010\u0003*\f\u0012\u0002\b\u0003\u0012\u0004\u0012\u0002H\u00010\u00042\u00020\u0002J\u0019\u0010\u0005\u001a\u00028\u00002\u0006\u0010\u0006\u001a\u00028\u0001H¦@ø\u0001\u0000¢\u0006\u0002\u0010\u0007\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\b"}, m150671d2 = {"Lru/yoomoney/sdk/auth/api/migration/softMigration/commands/CommandExecutor;", "ACTION", "", "COMMAND", "Lru/yoomoney/sdk/march/Command;", "execute", InterfaceC14040f.b.f103172g, "(Lru/yoomoney/sdk/march/Command;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "auth_release"}, m150672k = 1, m150673mv = {1, 7, 1}, m150675xi = 48)
public interface CommandExecutor<ACTION, COMMAND extends Command<?, ? extends ACTION>> {
    @Nullable
    Object execute(@NotNull COMMAND command, @NotNull Continuation<? super ACTION> continuation);
}
