package ru.yoomoney.sdk.auth.api.serverTime;

import com.json.C14170v8;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.threeten.p424bp.Instant;
import org.threeten.p424bp.OffsetDateTime;
import org.threeten.p424bp.ZoneOffset;
import ru.yoomoney.sdk.auth.api.Result;
import ru.yoomoney.sdk.auth.api.core.CoreApiRepository;
import ru.yoomoney.sdk.auth.api.core.model.UnixTime;

/* JADX INFO: loaded from: classes12.dex */
@Metadata(m150670d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\b\u0000\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\b\u0010\u0007\u001a\u00020\bH\u0016J\b\u0010\t\u001a\u00020\u0006H\u0016J\u0011\u0010\n\u001a\u00020\u000bH\u0096@ø\u0001\u0000¢\u0006\u0002\u0010\fR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u000e¢\u0006\u0002\n\u0000\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\r"}, m150671d2 = {"Lru/yoomoney/sdk/auth/api/serverTime/ServerTimeRepositoryImpl;", "Lru/yoomoney/sdk/auth/api/serverTime/ServerTimeRepository;", "coreApiRepository", "Lru/yoomoney/sdk/auth/api/core/CoreApiRepository;", "(Lru/yoomoney/sdk/auth/api/core/CoreApiRepository;)V", "deviceTimeDiff", "", "getCurrentDateTime", "Lorg/threeten/bp/OffsetDateTime;", "getCurrentTimeMillis", C14170v8.a.f103990e, "", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "auth_release"}, m150672k = 1, m150673mv = {1, 7, 1}, m150675xi = 48)
public final class ServerTimeRepositoryImpl implements ServerTimeRepository {

    @NotNull
    private final CoreApiRepository coreApiRepository;
    private long deviceTimeDiff;

    /* JADX INFO: renamed from: ru.yoomoney.sdk.auth.api.serverTime.ServerTimeRepositoryImpl$a */
    /* JADX INFO: loaded from: classes7.dex */
    @DebugMetadata(m151440c = "ru.yoomoney.sdk.auth.api.serverTime.ServerTimeRepositoryImpl", m151441f = "ServerTimeRepositoryImpl.kt", m151442l = {16}, m151443m = C14170v8.a.f103990e)
    public static final class C26294a extends ContinuationImpl {

        /* JADX INFO: renamed from: a */
        public ServerTimeRepositoryImpl f188731a;

        /* JADX INFO: renamed from: b */
        public /* synthetic */ Object f188732b;

        /* JADX INFO: renamed from: d */
        public int f188734d;

        public C26294a(Continuation<? super C26294a> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.f188732b = obj;
            this.f188734d |= Integer.MIN_VALUE;
            return ServerTimeRepositoryImpl.this.init(this);
        }
    }

    public ServerTimeRepositoryImpl(@NotNull CoreApiRepository coreApiRepository) {
        Intrinsics.m151744j(coreApiRepository, "coreApiRepository");
        this.coreApiRepository = coreApiRepository;
    }

    @Override // ru.yoomoney.sdk.auth.api.serverTime.ServerTimeRepository
    @NotNull
    public OffsetDateTime getCurrentDateTime() {
        Instant instantOfEpochMilli = Instant.ofEpochMilli(getCurrentTimeMillis());
        ZoneOffset zoneOffset = ZoneOffset.UTC;
        OffsetDateTime offsetDateTimeM165367of = OffsetDateTime.m165367of(instantOfEpochMilli.atZone(zoneOffset).toLocalDateTime(), zoneOffset);
        Intrinsics.m151743i(offsetDateTimeM165367of, "of(localDateTime, ZoneOffset.UTC)");
        return offsetDateTimeM165367of;
    }

    @Override // ru.yoomoney.sdk.auth.api.serverTime.ServerTimeRepository
    public long getCurrentTimeMillis() {
        return System.currentTimeMillis() + this.deviceTimeDiff;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // ru.yoomoney.sdk.auth.api.serverTime.ServerTimeRepository
    @Nullable
    public Object init(@NotNull Continuation<? super Unit> continuation) {
        C26294a c26294a;
        ServerTimeRepositoryImpl serverTimeRepositoryImpl;
        long value;
        if (continuation instanceof C26294a) {
            c26294a = (C26294a) continuation;
            int i3 = c26294a.f188734d;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                c26294a.f188734d = i3 - Integer.MIN_VALUE;
            } else {
                c26294a = new C26294a(continuation);
            }
        } else {
            c26294a = new C26294a(continuation);
        }
        Object unixTime = c26294a.f188732b;
        Object objF = IntrinsicsKt.m151432f();
        int i4 = c26294a.f188734d;
        if (i4 == 0) {
            ResultKt.m150695b(unixTime);
            CoreApiRepository coreApiRepository = this.coreApiRepository;
            c26294a.f188731a = this;
            c26294a.f188734d = 1;
            unixTime = coreApiRepository.getUnixTime(c26294a);
            if (unixTime == objF) {
                return objF;
            }
            serverTimeRepositoryImpl = this;
        } else {
            if (i4 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            serverTimeRepositoryImpl = c26294a.f188731a;
            ResultKt.m150695b(unixTime);
        }
        Result result = (Result) unixTime;
        if (result instanceof Result.Success) {
            UnixTime unixTime2 = (UnixTime) ((Result.Success) result).getValue();
            value = (unixTime2.getValue() * ((long) 1000)) - System.currentTimeMillis();
        } else {
            if (!(result instanceof Result.Fail)) {
                throw new NoWhenBranchMatchedException();
            }
            value = 0;
        }
        serverTimeRepositoryImpl.deviceTimeDiff = value;
        return Unit.f175455a;
    }
}
