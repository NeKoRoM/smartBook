package ru.yoomoney.sdk.auth.loading.commands;

import com.json.sdk.controller.InterfaceC14040f;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import ru.yoomoney.sdk.auth.api.enrollment.EnrollmentRepository;
import ru.yoomoney.sdk.auth.api.enrollment.method.EnrollmentSetPhoneRequest;

/* JADX INFO: loaded from: classes14.dex */
@Metadata(m150670d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0000\u0018\u0000*\b\b\u0000\u0010\u0001*\u00020\u00022\u0014\u0012\u0004\u0012\u0002H\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u0002H\u00010\u00040\u0003B\r\u0012\u0006\u0010\u0005\u001a\u00020\u0006¢\u0006\u0002\u0010\u0007J\u001f\u0010\b\u001a\u00028\u00002\f\u0010\t\u001a\b\u0012\u0004\u0012\u00028\u00000\u0004H\u0096@ø\u0001\u0000¢\u0006\u0002\u0010\nR\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u0004¢\u0006\u0002\n\u0000\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\u000b"}, m150671d2 = {"Lru/yoomoney/sdk/auth/loading/commands/EnrollmentSetPhoneCommandExecutor;", "ACTION", "", "Lru/yoomoney/sdk/auth/loading/commands/CommandExecutor;", "Lru/yoomoney/sdk/auth/loading/commands/EnrollmentSetPhoneCommand;", "enrollmentRepository", "Lru/yoomoney/sdk/auth/api/enrollment/EnrollmentRepository;", "(Lru/yoomoney/sdk/auth/api/enrollment/EnrollmentRepository;)V", "execute", InterfaceC14040f.b.COMMAND, "(Lru/yoomoney/sdk/auth/loading/commands/EnrollmentSetPhoneCommand;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "auth_release"}, m150672k = 1, m150673mv = {1, 7, 1}, m150675xi = 48)
public final class EnrollmentSetPhoneCommandExecutor<ACTION> implements CommandExecutor<ACTION, EnrollmentSetPhoneCommand<ACTION>> {

    @NotNull
    private final EnrollmentRepository enrollmentRepository;

    /* JADX INFO: renamed from: ru.yoomoney.sdk.auth.loading.commands.EnrollmentSetPhoneCommandExecutor$a */
    /* JADX INFO: loaded from: classes13.dex */
    @DebugMetadata(m151440c = "ru.yoomoney.sdk.auth.loading.commands.EnrollmentSetPhoneCommandExecutor", m151441f = "AuthLoadingCommands.kt", m151442l = {181, 188}, m151443m = "execute")
    public static final class C26483a extends ContinuationImpl {

        /* JADX INFO: renamed from: a */
        public EnrollmentSetPhoneCommandExecutor f189004a;

        /* JADX INFO: renamed from: b */
        public EnrollmentSetPhoneCommand f189005b;

        /* JADX INFO: renamed from: c */
        public EnrollmentSetPhoneRequest f189006c;

        /* JADX INFO: renamed from: d */
        public int f189007d;

        /* JADX INFO: renamed from: e */
        public /* synthetic */ Object f189008e;

        /* JADX INFO: renamed from: f */
        public final /* synthetic */ EnrollmentSetPhoneCommandExecutor<ACTION> f189009f;

        /* JADX INFO: renamed from: g */
        public int f189010g;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C26483a(EnrollmentSetPhoneCommandExecutor<ACTION> enrollmentSetPhoneCommandExecutor, Continuation<? super C26483a> continuation) {
            super(continuation);
            this.f189009f = enrollmentSetPhoneCommandExecutor;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.f189008e = obj;
            this.f189010g |= Integer.MIN_VALUE;
            return this.f189009f.execute((EnrollmentSetPhoneCommand) null, (Continuation) this);
        }
    }

    public EnrollmentSetPhoneCommandExecutor(@NotNull EnrollmentRepository enrollmentRepository) {
        Intrinsics.m151744j(enrollmentRepository, "enrollmentRepository");
        this.enrollmentRepository = enrollmentRepository;
    }

    /* JADX WARN: Code duplicated, block: B:20:0x0068  */
    /* JADX WARN: Code duplicated, block: B:22:0x007e A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:23:0x007f  */
    /* JADX WARN: Code duplicated, block: B:26:0x008f  */
    /* JADX WARN: Code duplicated, block: B:27:0x0092  */
    /* JADX WARN: Code duplicated, block: B:29:0x0095  */
    /* JADX WARN: Code duplicated, block: B:30:0x009a  */
    /* JADX WARN: Code duplicated, block: B:33:0x009f  */
    /* JADX WARN: Code duplicated, block: B:35:0x00a7  */
    /* JADX WARN: Code duplicated, block: B:36:0x00ac  */
    /* JADX WARN: Code duplicated, block: B:39:0x00be A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:41:0x00c4  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:38:0x00bc -> B:13:0x0034). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    @Override // ru.yoomoney.sdk.auth.loading.commands.CommandExecutor
    @org.jetbrains.annotations.Nullable
    public java.lang.Object execute(@org.jetbrains.annotations.NotNull ru.yoomoney.sdk.auth.loading.commands.EnrollmentSetPhoneCommand<ACTION> r12, @org.jetbrains.annotations.NotNull kotlin.coroutines.Continuation<? super ACTION> r13) {
        /*
            Method dump skipped, instruction units count: 220
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: ru.yoomoney.sdk.auth.loading.commands.EnrollmentSetPhoneCommandExecutor.execute(ru.yoomoney.sdk.auth.loading.commands.EnrollmentSetPhoneCommand, kotlin.coroutines.Continuation):java.lang.Object");
    }
}
