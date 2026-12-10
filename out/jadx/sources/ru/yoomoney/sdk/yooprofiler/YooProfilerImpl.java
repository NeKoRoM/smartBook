package ru.yoomoney.sdk.yooprofiler;

import android.app.Activity;
import android.content.Context;
import android.content.ContextWrapper;
import com.google.android.gms.common.Scopes;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import com.group_ib.sdk.C12508a0;
import com.group_ib.sdk.C12517c;
import com.group_ib.sdk.C12548i0;
import com.group_ib.sdk.C12572n1;
import com.group_ib.sdk.C12610x;
import com.group_ib.sdk.InterfaceC12537g;
import com.json.mediationsdk.utils.IronSourceConstants;
import com.unity3d.services.core.device.reader.JsonStorageKeyNames;
import java.util.UUID;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.DebugProbesKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt__BuildersKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CancellableContinuation;
import kotlinx.coroutines.CancellableContinuationImpl;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.DelayKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.GlobalScope;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.TimeoutCancellationException;
import kotlinx.coroutines.TimeoutKt;

/* JADX INFO: loaded from: classes14.dex */
@Metadata(m150670d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0000\u0018\u0000 \u001e2\u00020\u0001:\u0001\u001eB\u0019\u0012\u0006\u0010\u0014\u001a\u00020\u0013\u0012\b\b\u0002\u0010\u0017\u001a\u00020\u0016¢\u0006\u0004\b\u001c\u0010\u001dJ@\u0010\u000b\u001a\u00020\t2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\u0006\u001a\u0004\u0018\u00010\u00022\b\u0010\u0007\u001a\u0004\u0018\u00010\u00022\u0012\u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\t0\bH\u0002J\b\u0010\f\u001a\u00020\tH\u0002J\b\u0010\r\u001a\u00020\u0002H\u0002J\u0010\u0010\u000e\u001a\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u0002H\u0002J$\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\u0006\u001a\u0004\u0018\u00010\u00022\b\u0010\u0007\u001a\u0004\u0018\u00010\u0002H\u0016J,\u0010\u0011\u001a\u00020\u000f2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\u0006\u001a\u0004\u0018\u00010\u00022\b\u0010\u0007\u001a\u0004\u0018\u00010\u0002H\u0016J8\u0010\u0010\u001a\u00020\t2\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\u0006\u001a\u0004\u0018\u00010\u00022\b\u0010\u0007\u001a\u0004\u0018\u00010\u00022\u0012\u0010\u0012\u001a\u000e\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\t0\bH\u0016R\u0014\u0010\u0014\u001a\u00020\u00138\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010\u0015R\u0014\u0010\u0017\u001a\u00020\u00168\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010\u0018R\u0018\u0010\u001a\u001a\u0004\u0018\u00010\u00198\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001a\u0010\u001b¨\u0006\u001f"}, m150671d2 = {"Lru/yoomoney/sdk/yooprofiler/YooProfilerImpl;", "Lru/yoomoney/sdk/yooprofiler/YooProfiler;", "", JsonStorageKeyNames.SESSION_ID_KEY, "Lru/yoomoney/sdk/yooprofiler/ProfileEventType;", "eventType", "uid", "publicCardSynonym", "Lkotlin/Function1;", "", "block", "startGibSdk", "stopGibSdk", "generateSessionId", "prepareSessionId", "Lru/yoomoney/sdk/yooprofiler/YooProfiler$Result;", Scopes.PROFILE, "profileWithSessionId", ServiceSpecificExtraArgs.CastExtraArgs.LISTENER, "Landroid/content/Context;", "context", "Landroid/content/Context;", "Lkotlinx/coroutines/CoroutineDispatcher;", "timerDispatcher", "Lkotlinx/coroutines/CoroutineDispatcher;", "Lcom/group_ib/sdk/c;", "gibSdk", "Lcom/group_ib/sdk/c;", "<init>", "(Landroid/content/Context;Lkotlinx/coroutines/CoroutineDispatcher;)V", "Companion", "yooprofiler_release"}, m150672k = 1, m150673mv = {1, 6, 0})
public final class YooProfilerImpl implements YooProfiler {
    public static final String CUSTOMER_ID = "a-ymoney";
    public static final String EVENT_TYPE_ATTRIBUTE_NAME = "event_type";
    public static final String PUBLIC_CARD_SYNONYM_ATTRIBUTE_NAME = "hashed_sender_card";
    public static final String SESSION_PREFIX = "groupib-";
    public static final String TARGET_URL = "https://fl.yoomoney.ru";
    public static final long TIMER_LIMIT = 2000;
    private final Context context;
    private C12517c gibSdk;
    private final CoroutineDispatcher timerDispatcher;

    /* JADX INFO: renamed from: ru.yoomoney.sdk.yooprofiler.YooProfilerImpl$a */
    /* JADX INFO: loaded from: classes5.dex */
    @DebugMetadata(m151440c = "ru.yoomoney.sdk.yooprofiler.YooProfilerImpl$profile$1", m151441f = "YooProfilerImpl.kt", m151442l = {33}, m151443m = "invokeSuspend")
    public static final class C27892a extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super YooProfiler.Result>, Object> {

        /* JADX INFO: renamed from: a */
        public String f194342a;

        /* JADX INFO: renamed from: b */
        public int f194343b;

        /* JADX INFO: renamed from: d */
        public final /* synthetic */ ProfileEventType f194345d;

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ String f194346e;

        /* JADX INFO: renamed from: f */
        public final /* synthetic */ String f194347f;

        /* JADX INFO: renamed from: ru.yoomoney.sdk.yooprofiler.YooProfilerImpl$a$a */
        /* JADX INFO: loaded from: classes13.dex */
        @DebugMetadata(m151440c = "ru.yoomoney.sdk.yooprofiler.YooProfilerImpl$profile$1$1", m151441f = "YooProfilerImpl.kt", m151442l = {180}, m151443m = "invokeSuspend")
        public static final class a extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super YooProfiler.Result>, Object> {

            /* JADX INFO: renamed from: a */
            public int f194348a;

            /* JADX INFO: renamed from: b */
            public final /* synthetic */ YooProfilerImpl f194349b;

            /* JADX INFO: renamed from: c */
            public final /* synthetic */ String f194350c;

            /* JADX INFO: renamed from: d */
            public final /* synthetic */ ProfileEventType f194351d;

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ String f194352e;

            /* JADX INFO: renamed from: f */
            public final /* synthetic */ String f194353f;

            /* JADX INFO: renamed from: ru.yoomoney.sdk.yooprofiler.YooProfilerImpl$a$a$a, reason: collision with other inner class name */
            /* JADX INFO: loaded from: classes11.dex */
            public static final class C28407a extends Lambda implements Function1<String, Unit> {

                /* JADX INFO: renamed from: a */
                public final /* synthetic */ CancellableContinuation<YooProfiler.Result> f194354a;

                /* JADX INFO: renamed from: b */
                public final /* synthetic */ YooProfilerImpl f194355b;

                /* JADX INFO: renamed from: c */
                public final /* synthetic */ String f194356c;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public C28407a(CancellableContinuationImpl cancellableContinuationImpl, YooProfilerImpl yooProfilerImpl, String str) {
                    super(1);
                    this.f194354a = cancellableContinuationImpl;
                    this.f194355b = yooProfilerImpl;
                    this.f194356c = str;
                }

                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    String it = (String) obj;
                    Intrinsics.m151744j(it, "it");
                    CancellableContinuation<YooProfiler.Result> cancellableContinuation = this.f194354a;
                    Result.Companion companion = Result.INSTANCE;
                    cancellableContinuation.resumeWith(Result.m150685b(new YooProfiler.Result.Success(this.f194355b.prepareSessionId(this.f194356c))));
                    return Unit.f175455a;
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(YooProfilerImpl yooProfilerImpl, String str, ProfileEventType profileEventType, String str2, String str3, Continuation<? super a> continuation) {
                super(2, continuation);
                this.f194349b = yooProfilerImpl;
                this.f194350c = str;
                this.f194351d = profileEventType;
                this.f194352e = str2;
                this.f194353f = str3;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new a(this.f194349b, this.f194350c, this.f194351d, this.f194352e, this.f194353f, continuation);
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return ((a) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.f175455a);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                Object objF = IntrinsicsKt.m151432f();
                int i3 = this.f194348a;
                if (i3 == 0) {
                    ResultKt.m150695b(obj);
                    YooProfilerImpl yooProfilerImpl = this.f194349b;
                    String str = this.f194350c;
                    ProfileEventType profileEventType = this.f194351d;
                    String str2 = this.f194352e;
                    String str3 = this.f194353f;
                    this.f194348a = 1;
                    CancellableContinuationImpl cancellableContinuationImpl = new CancellableContinuationImpl(IntrinsicsKt.m151429c(this), 1);
                    cancellableContinuationImpl.m158328C();
                    yooProfilerImpl.startGibSdk(str, profileEventType, str2, str3, new C28407a(cancellableContinuationImpl, yooProfilerImpl, str));
                    obj = cancellableContinuationImpl.m158345v();
                    if (obj == IntrinsicsKt.m151432f()) {
                        DebugProbesKt.m151451c(this);
                    }
                    if (obj == objF) {
                        return objF;
                    }
                } else {
                    if (i3 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.m150695b(obj);
                }
                return obj;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C27892a(ProfileEventType profileEventType, String str, String str2, Continuation<? super C27892a> continuation) {
            super(2, continuation);
            this.f194345d = profileEventType;
            this.f194346e = str;
            this.f194347f = str2;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return YooProfilerImpl.this.new C27892a(this.f194345d, this.f194346e, this.f194347f, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((C27892a) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.f175455a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object fail;
            String strGenerateSessionId;
            String str;
            Object objF = IntrinsicsKt.m151432f();
            int i3 = this.f194343b;
            try {
                if (i3 == 0) {
                    ResultKt.m150695b(obj);
                    strGenerateSessionId = YooProfilerImpl.this.generateSessionId();
                    try {
                        a aVar = new a(YooProfilerImpl.this, strGenerateSessionId, this.f194345d, this.f194346e, this.f194347f, null);
                        this.f194342a = strGenerateSessionId;
                        this.f194343b = 1;
                        Object objM158662c = TimeoutKt.m158662c(2000L, aVar, this);
                        if (objM158662c == objF) {
                            return objF;
                        }
                        str = strGenerateSessionId;
                        obj = objM158662c;
                    } catch (TimeoutCancellationException unused) {
                        YooProfilerImpl.this.stopGibSdk();
                        fail = new YooProfiler.Result.Success(YooProfilerImpl.this.prepareSessionId(strGenerateSessionId));
                        return fail;
                    }
                } else {
                    if (i3 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    str = this.f194342a;
                    try {
                        ResultKt.m150695b(obj);
                    } catch (TimeoutCancellationException unused2) {
                        strGenerateSessionId = str;
                        YooProfilerImpl.this.stopGibSdk();
                        fail = new YooProfiler.Result.Success(YooProfilerImpl.this.prepareSessionId(strGenerateSessionId));
                        return fail;
                    }
                }
                return (YooProfiler.Result) obj;
            } catch (Exception e3) {
                YooProfilerImpl.this.stopGibSdk();
                e3.printStackTrace();
                String localizedMessage = e3.getLocalizedMessage();
                if (localizedMessage == null) {
                    localizedMessage = "CONNECTION_ERROR";
                }
                fail = new YooProfiler.Result.Fail(localizedMessage);
            }
        }
    }

    /* JADX INFO: renamed from: ru.yoomoney.sdk.yooprofiler.YooProfilerImpl$b */
    /* JADX INFO: loaded from: classes8.dex */
    public static final class C27893b extends Lambda implements Function1<String, Unit> {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ Job f194357a;

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ Function1<YooProfiler.Result, Unit> f194358b;

        /* JADX INFO: renamed from: c */
        public final /* synthetic */ YooProfilerImpl f194359c;

        /* JADX INFO: renamed from: d */
        public final /* synthetic */ String f194360d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public C27893b(Job job, Function1<? super YooProfiler.Result, Unit> function1, YooProfilerImpl yooProfilerImpl, String str) {
            super(1);
            this.f194357a = job;
            this.f194358b = function1;
            this.f194359c = yooProfilerImpl;
            this.f194360d = str;
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Object obj) {
            String it = (String) obj;
            Intrinsics.m151744j(it, "it");
            if (this.f194357a.isActive()) {
                Job.DefaultImpls.m158513a(this.f194357a, null, 1, null);
                this.f194358b.invoke(new YooProfiler.Result.Success(this.f194359c.prepareSessionId(this.f194360d)));
            }
            return Unit.f175455a;
        }
    }

    /* JADX INFO: renamed from: ru.yoomoney.sdk.yooprofiler.YooProfilerImpl$c */
    /* JADX INFO: loaded from: classes7.dex */
    @DebugMetadata(m151440c = "ru.yoomoney.sdk.yooprofiler.YooProfilerImpl$profile$job$1", m151441f = "YooProfilerImpl.kt", m151442l = {107}, m151443m = "invokeSuspend")
    public static final class C27894c extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a */
        public int f194361a;

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ Function1<YooProfiler.Result, Unit> f194362b;

        /* JADX INFO: renamed from: c */
        public final /* synthetic */ YooProfilerImpl f194363c;

        /* JADX INFO: renamed from: d */
        public final /* synthetic */ String f194364d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public C27894c(Function1<? super YooProfiler.Result, Unit> function1, YooProfilerImpl yooProfilerImpl, String str, Continuation<? super C27894c> continuation) {
            super(2, continuation);
            this.f194362b = function1;
            this.f194363c = yooProfilerImpl;
            this.f194364d = str;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new C27894c(this.f194362b, this.f194363c, this.f194364d, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((C27894c) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.f175455a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objF = IntrinsicsKt.m151432f();
            int i3 = this.f194361a;
            if (i3 == 0) {
                ResultKt.m150695b(obj);
                this.f194361a = 1;
                if (DelayKt.m158438b(2000L, this) == objF) {
                    return objF;
                }
            } else {
                if (i3 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.m150695b(obj);
            }
            this.f194362b.invoke(new YooProfiler.Result.Success(this.f194363c.prepareSessionId(this.f194364d)));
            this.f194363c.stopGibSdk();
            return Unit.f175455a;
        }
    }

    /* JADX INFO: renamed from: ru.yoomoney.sdk.yooprofiler.YooProfilerImpl$d */
    /* JADX INFO: loaded from: classes6.dex */
    @DebugMetadata(m151440c = "ru.yoomoney.sdk.yooprofiler.YooProfilerImpl$profileWithSessionId$1", m151441f = "YooProfilerImpl.kt", m151442l = {IronSourceConstants.TEST_SUITE_LAUNCH_TS}, m151443m = "invokeSuspend")
    public static final class C27895d extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super YooProfiler.Result>, Object> {

        /* JADX INFO: renamed from: a */
        public int f194365a;

        /* JADX INFO: renamed from: c */
        public final /* synthetic */ String f194367c;

        /* JADX INFO: renamed from: d */
        public final /* synthetic */ ProfileEventType f194368d;

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ String f194369e;

        /* JADX INFO: renamed from: f */
        public final /* synthetic */ String f194370f;

        /* JADX INFO: renamed from: ru.yoomoney.sdk.yooprofiler.YooProfilerImpl$d$a */
        /* JADX INFO: loaded from: classes3.dex */
        @DebugMetadata(m151440c = "ru.yoomoney.sdk.yooprofiler.YooProfilerImpl$profileWithSessionId$1$1", m151441f = "YooProfilerImpl.kt", m151442l = {180}, m151443m = "invokeSuspend")
        public static final class a extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super YooProfiler.Result>, Object> {

            /* JADX INFO: renamed from: a */
            public int f194371a;

            /* JADX INFO: renamed from: b */
            public final /* synthetic */ YooProfilerImpl f194372b;

            /* JADX INFO: renamed from: c */
            public final /* synthetic */ String f194373c;

            /* JADX INFO: renamed from: d */
            public final /* synthetic */ ProfileEventType f194374d;

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ String f194375e;

            /* JADX INFO: renamed from: f */
            public final /* synthetic */ String f194376f;

            /* JADX INFO: renamed from: ru.yoomoney.sdk.yooprofiler.YooProfilerImpl$d$a$a, reason: collision with other inner class name */
            /* JADX INFO: loaded from: classes9.dex */
            public static final class C28408a extends Lambda implements Function1<String, Unit> {

                /* JADX INFO: renamed from: a */
                public final /* synthetic */ CancellableContinuation<YooProfiler.Result> f194377a;

                /* JADX INFO: renamed from: b */
                public final /* synthetic */ YooProfilerImpl f194378b;

                /* JADX INFO: renamed from: c */
                public final /* synthetic */ String f194379c;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public C28408a(CancellableContinuationImpl cancellableContinuationImpl, YooProfilerImpl yooProfilerImpl, String str) {
                    super(1);
                    this.f194377a = cancellableContinuationImpl;
                    this.f194378b = yooProfilerImpl;
                    this.f194379c = str;
                }

                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    String it = (String) obj;
                    Intrinsics.m151744j(it, "it");
                    CancellableContinuation<YooProfiler.Result> cancellableContinuation = this.f194377a;
                    Result.Companion companion = Result.INSTANCE;
                    cancellableContinuation.resumeWith(Result.m150685b(new YooProfiler.Result.Success(this.f194378b.prepareSessionId(this.f194379c))));
                    return Unit.f175455a;
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(YooProfilerImpl yooProfilerImpl, String str, ProfileEventType profileEventType, String str2, String str3, Continuation<? super a> continuation) {
                super(2, continuation);
                this.f194372b = yooProfilerImpl;
                this.f194373c = str;
                this.f194374d = profileEventType;
                this.f194375e = str2;
                this.f194376f = str3;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new a(this.f194372b, this.f194373c, this.f194374d, this.f194375e, this.f194376f, continuation);
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return ((a) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.f175455a);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                Object objF = IntrinsicsKt.m151432f();
                int i3 = this.f194371a;
                if (i3 == 0) {
                    ResultKt.m150695b(obj);
                    YooProfilerImpl yooProfilerImpl = this.f194372b;
                    String str = this.f194373c;
                    ProfileEventType profileEventType = this.f194374d;
                    String str2 = this.f194375e;
                    String str3 = this.f194376f;
                    this.f194371a = 1;
                    CancellableContinuationImpl cancellableContinuationImpl = new CancellableContinuationImpl(IntrinsicsKt.m151429c(this), 1);
                    cancellableContinuationImpl.m158328C();
                    yooProfilerImpl.startGibSdk(str, profileEventType, str2, str3, new C28408a(cancellableContinuationImpl, yooProfilerImpl, str));
                    obj = cancellableContinuationImpl.m158345v();
                    if (obj == IntrinsicsKt.m151432f()) {
                        DebugProbesKt.m151451c(this);
                    }
                    if (obj == objF) {
                        return objF;
                    }
                } else {
                    if (i3 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.m150695b(obj);
                }
                return obj;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C27895d(String str, ProfileEventType profileEventType, String str2, String str3, Continuation<? super C27895d> continuation) {
            super(2, continuation);
            this.f194367c = str;
            this.f194368d = profileEventType;
            this.f194369e = str2;
            this.f194370f = str3;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return YooProfilerImpl.this.new C27895d(this.f194367c, this.f194368d, this.f194369e, this.f194370f, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((C27895d) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.f175455a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objF = IntrinsicsKt.m151432f();
            int i3 = this.f194365a;
            try {
                if (i3 == 0) {
                    ResultKt.m150695b(obj);
                    a aVar = new a(YooProfilerImpl.this, this.f194367c, this.f194368d, this.f194369e, this.f194370f, null);
                    this.f194365a = 1;
                    obj = TimeoutKt.m158662c(2000L, aVar, this);
                    if (obj == objF) {
                        return objF;
                    }
                } else {
                    if (i3 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.m150695b(obj);
                }
                return (YooProfiler.Result) obj;
            } catch (TimeoutCancellationException unused) {
                YooProfilerImpl.this.stopGibSdk();
                return new YooProfiler.Result.Success(YooProfilerImpl.this.prepareSessionId(this.f194367c));
            } catch (Exception e3) {
                YooProfilerImpl.this.stopGibSdk();
                e3.printStackTrace();
                String localizedMessage = e3.getLocalizedMessage();
                if (localizedMessage == null) {
                    localizedMessage = "CONNECTION_ERROR";
                }
                return new YooProfiler.Result.Fail(localizedMessage);
            }
        }
    }

    public YooProfilerImpl(Context context, CoroutineDispatcher timerDispatcher) {
        Intrinsics.m151744j(context, "context");
        Intrinsics.m151744j(timerDispatcher, "timerDispatcher");
        this.context = context;
        this.timerDispatcher = timerDispatcher;
    }

    public /* synthetic */ YooProfilerImpl(Context context, CoroutineDispatcher coroutineDispatcher, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i3 & 2) != 0 ? Dispatchers.m158454b() : coroutineDispatcher);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final String generateSessionId() {
        String string = UUID.randomUUID().toString();
        Intrinsics.m151743i(string, "randomUUID().toString()");
        return string;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final String prepareSessionId(String sessionId) {
        return SESSION_PREFIX + sessionId;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void startGibSdk(String sessionId, ProfileEventType eventType, String uid, String publicCardSynonym, final Function1<? super String, Unit> block) {
        Activity activity;
        C12517c c12517c = C12517c.f94185i;
        C12610x.f94495q = true;
        Context applicationContext = this.context.getApplicationContext();
        synchronized (C12610x.class) {
            String str = C12610x.f94479a;
            if (applicationContext != null) {
                C12610x.f94485g = applicationContext.getPackageName();
            }
        }
        String strM89044a = C12548i0.m89044a();
        boolean z2 = strM89044a == null || applicationContext.getPackageName().equals(strM89044a);
        C12517c.f94186j = z2;
        C12517c.f94187k = z2 && C12548i0.m89050g(applicationContext);
        if (C12517c.f94186j) {
            C12572n1.m89090d(applicationContext.getApplicationContext());
        }
        boolean z3 = C12508a0.f94169a;
        C12508a0.f94169a = C12548i0.m89047d(applicationContext);
        if (C12517c.f94185i == null) {
            C12517c c12517c2 = new C12517c(applicationContext);
            C12517c.f94185i = c12517c2;
            while (true) {
                if (!(applicationContext instanceof ContextWrapper)) {
                    activity = null;
                    break;
                } else {
                    if (applicationContext instanceof Activity) {
                        activity = (Activity) applicationContext;
                        break;
                    }
                    applicationContext = ((ContextWrapper) applicationContext).getBaseContext();
                }
            }
            c12517c2.f94193f = activity;
        }
        C12610x.m89176d("IMSI1", 2);
        C12610x.m89176d("IMSI2", 2);
        C12610x.m89176d("SubscriberID", 2);
        C12610x.m89176d("IMEI", 2);
        C12610x.m89176d("SIM1SerialNumber", 2);
        C12610x.m89176d("MobileEquipID", 2);
        C12610x.m89176d("PhoneSerial", 2);
        C12610x.m89176d("Serial", 2);
        C12610x.m89176d("AndroidID", 3);
        C12517c c12517c3 = C12517c.f94185i;
        c12517c3.getClass();
        C12572n1.m89098l("MobileSdk", "setCustomerId (a-ymoney)");
        C12610x.f94479a = CUSTOMER_ID;
        C12517c c12517cM88995b = c12517c3.m88997d().m88996c(sessionId).m88995b(C12517c.b.LocationCapability).m88995b(C12517c.b.MotionCollectionCapability);
        c12517cM88995b.f94191d.m89083d(EVENT_TYPE_ATTRIBUTE_NAME, eventType.getValue());
        C12610x.f94483e = new InterfaceC12537g() { // from class: ru.yoomoney.sdk.yooprofiler.a
            @Override // com.group_ib.sdk.InterfaceC12537g
            /* JADX INFO: renamed from: a */
            public final void mo89019a(String str2) {
                YooProfilerImpl.m168841startGibSdk$lambda0(block, this, str2);
            }
        };
        if (uid != null) {
            C12572n1.m89098l("MobileSdk", "setLogin (length " + uid.length() + ")");
            c12517cM88995b.f94191d.m89082c(uid);
        }
        if (publicCardSynonym != null) {
            c12517cM88995b.f94191d.m89083d(PUBLIC_CARD_SYNONYM_ATTRIBUTE_NAME, publicCardSynonym);
        }
        this.gibSdk = c12517cM88995b.m88994a();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: startGibSdk$lambda-0, reason: not valid java name */
    public static final void m168841startGibSdk$lambda0(Function1 block, YooProfilerImpl this$0, String id) {
        Intrinsics.m151744j(block, "$block");
        Intrinsics.m151744j(this$0, "this$0");
        Intrinsics.m151743i(id, "id");
        block.invoke(id);
        this$0.stopGibSdk();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void stopGibSdk() {
        try {
            C12517c c12517c = this.gibSdk;
            if (c12517c == null) {
                return;
            }
            c12517c.m88998e();
        } catch (Exception e3) {
            e3.printStackTrace();
        }
    }

    @Override // ru.yoomoney.sdk.yooprofiler.YooProfiler
    public synchronized YooProfiler.Result profile(ProfileEventType eventType, String uid, String publicCardSynonym) {
        Intrinsics.m151744j(eventType, "eventType");
        return (YooProfiler.Result) BuildersKt__BuildersKt.m158290b(null, new C27892a(eventType, uid, publicCardSynonym, null), 1, null);
    }

    @Override // ru.yoomoney.sdk.yooprofiler.YooProfiler
    public synchronized void profile(ProfileEventType eventType, String uid, String publicCardSynonym, Function1<? super YooProfiler.Result, Unit> listener) {
        Intrinsics.m151744j(eventType, "eventType");
        Intrinsics.m151744j(listener, "listener");
        String strGenerateSessionId = generateSessionId();
        try {
            startGibSdk(strGenerateSessionId, eventType, uid, publicCardSynonym, new C27893b(BuildersKt__Builders_commonKt.m158294d(GlobalScope.f180758b, this.timerDispatcher, null, new C27894c(listener, this, strGenerateSessionId, null), 2, null), listener, this, strGenerateSessionId));
        } catch (Exception e3) {
            e3.printStackTrace();
            String localizedMessage = e3.getLocalizedMessage();
            if (localizedMessage == null) {
                localizedMessage = "Library error";
            }
            listener.invoke(new YooProfiler.Result.Fail(localizedMessage));
            stopGibSdk();
        }
    }

    @Override // ru.yoomoney.sdk.yooprofiler.YooProfiler
    public synchronized YooProfiler.Result profileWithSessionId(String sessionId, ProfileEventType eventType, String uid, String publicCardSynonym) {
        Intrinsics.m151744j(sessionId, "sessionId");
        Intrinsics.m151744j(eventType, "eventType");
        return (YooProfiler.Result) BuildersKt__BuildersKt.m158290b(null, new C27895d(StringsKt.m157984D0(sessionId, SESSION_PREFIX), eventType, uid, publicCardSynonym, null), 1, null);
    }
}
