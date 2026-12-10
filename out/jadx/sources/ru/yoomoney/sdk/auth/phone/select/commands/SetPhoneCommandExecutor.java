package ru.yoomoney.sdk.auth.phone.select.commands;

import com.json.sdk.controller.InterfaceC14040f;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import ru.yoomoney.sdk.auth.api.Result;
import ru.yoomoney.sdk.auth.api.migration.MigrationRepository;
import ru.yoomoney.sdk.auth.api.migration.method.MigrationSetPhoneSuggestionRequest;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m150670d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0000\u0018\u0000*\b\b\u0000\u0010\u0001*\u00020\u00022\u0014\u0012\u0004\u0012\u0002H\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u0002H\u00010\u00040\u0003B\r\u0012\u0006\u0010\u0005\u001a\u00020\u0006¢\u0006\u0002\u0010\u0007J\u001f\u0010\b\u001a\u00028\u00002\f\u0010\t\u001a\b\u0012\u0004\u0012\u00028\u00000\u0004H\u0096@ø\u0001\u0000¢\u0006\u0002\u0010\nR\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u0004¢\u0006\u0002\n\u0000\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\u000b"}, m150671d2 = {"Lru/yoomoney/sdk/auth/phone/select/commands/SetPhoneCommandExecutor;", "ACTION", "", "Lru/yoomoney/sdk/auth/phone/select/commands/CommandExecutor;", "Lru/yoomoney/sdk/auth/phone/select/commands/SetPhoneCommand;", "migrationRepository", "Lru/yoomoney/sdk/auth/api/migration/MigrationRepository;", "(Lru/yoomoney/sdk/auth/api/migration/MigrationRepository;)V", "execute", InterfaceC14040f.b.COMMAND, "(Lru/yoomoney/sdk/auth/phone/select/commands/SetPhoneCommand;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "auth_release"}, m150672k = 1, m150673mv = {1, 7, 1}, m150675xi = 48)
public final class SetPhoneCommandExecutor<ACTION> implements CommandExecutor<ACTION, SetPhoneCommand<ACTION>> {

    @NotNull
    private final MigrationRepository migrationRepository;

    /* JADX INFO: renamed from: ru.yoomoney.sdk.auth.phone.select.commands.SetPhoneCommandExecutor$a */
    /* JADX INFO: loaded from: classes14.dex */
    @DebugMetadata(m151440c = "ru.yoomoney.sdk.auth.phone.select.commands.SetPhoneCommandExecutor", m151441f = "PhoneSelectCommands.kt", m151442l = {23}, m151443m = "execute")
    public static final class C26747a extends ContinuationImpl {

        /* JADX INFO: renamed from: a */
        public SetPhoneCommand f189448a;

        /* JADX INFO: renamed from: b */
        public /* synthetic */ Object f189449b;

        /* JADX INFO: renamed from: c */
        public final /* synthetic */ SetPhoneCommandExecutor<ACTION> f189450c;

        /* JADX INFO: renamed from: d */
        public int f189451d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C26747a(SetPhoneCommandExecutor<ACTION> setPhoneCommandExecutor, Continuation<? super C26747a> continuation) {
            super(continuation);
            this.f189450c = setPhoneCommandExecutor;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.f189449b = obj;
            this.f189451d |= Integer.MIN_VALUE;
            return this.f189450c.execute((SetPhoneCommand) null, (Continuation) this);
        }
    }

    public SetPhoneCommandExecutor(@NotNull MigrationRepository migrationRepository) {
        Intrinsics.m151744j(migrationRepository, "migrationRepository");
        this.migrationRepository = migrationRepository;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // ru.yoomoney.sdk.auth.phone.select.commands.CommandExecutor
    @Nullable
    public Object execute(@NotNull SetPhoneCommand<ACTION> setPhoneCommand, @NotNull Continuation<? super ACTION> continuation) {
        C26747a c26747a;
        if (continuation instanceof C26747a) {
            c26747a = (C26747a) continuation;
            int i3 = c26747a.f189451d;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                c26747a.f189451d = i3 - Integer.MIN_VALUE;
            } else {
                c26747a = new C26747a(this, continuation);
            }
        } else {
            c26747a = new C26747a(this, continuation);
        }
        Object phone = c26747a.f189449b;
        Object objF = IntrinsicsKt.m151432f();
        int i4 = c26747a.f189451d;
        if (i4 == 0) {
            ResultKt.m150695b(phone);
            MigrationRepository migrationRepository = this.migrationRepository;
            String processId = setPhoneCommand.getProcessId();
            MigrationSetPhoneSuggestionRequest migrationSetPhoneSuggestionRequest = new MigrationSetPhoneSuggestionRequest(setPhoneCommand.getSuggestionId());
            c26747a.f189448a = setPhoneCommand;
            c26747a.f189451d = 1;
            phone = migrationRepository.setPhone(processId, migrationSetPhoneSuggestionRequest, c26747a);
            if (phone == objF) {
                return objF;
            }
        } else {
            if (i4 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            setPhoneCommand = c26747a.f189448a;
            ResultKt.m150695b(phone);
        }
        return setPhoneCommand.getTransform().invoke((Result) phone);
    }
}
