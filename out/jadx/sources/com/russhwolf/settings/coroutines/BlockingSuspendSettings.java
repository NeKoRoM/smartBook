package com.russhwolf.settings.coroutines;

import com.json.C14170v8;
import com.json.mediationsdk.utils.IronSourceConstants;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.russhwolf.settings.ExperimentalSettingsApi;
import com.russhwolf.settings.Settings;
import java.util.Set;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__BuildersKt;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: loaded from: classes3.dex */
@ExperimentalSettingsApi
@Metadata(m150670d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\b\n\u0002\u0010\t\n\u0002\b\f\n\u0002\u0010\u0007\n\u0002\b\u0006\n\u0002\u0010\u0006\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\"\n\u0002\b\u0007\b\u0013\u0018\u00002\u00020\u0001J\r\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u0015\u0010\u0007\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u0015\u0010\n\u001a\u00020\t2\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\n\u0010\u000bJ\u001d\u0010\u000e\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\r\u001a\u00020\f¢\u0006\u0004\b\u000e\u0010\u000fJ\u001d\u0010\u0011\u001a\u00020\f2\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0010\u001a\u00020\f¢\u0006\u0004\b\u0011\u0010\u0012J\u0017\u0010\u0013\u001a\u0004\u0018\u00010\f2\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0013\u0010\u0014J\u001d\u0010\u0016\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\r\u001a\u00020\u0015¢\u0006\u0004\b\u0016\u0010\u0017J\u001d\u0010\u0018\u001a\u00020\u00152\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0010\u001a\u00020\u0015¢\u0006\u0004\b\u0018\u0010\u0019J\u0017\u0010\u001a\u001a\u0004\u0018\u00010\u00152\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u001a\u0010\u001bJ\u001d\u0010\u001c\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\r\u001a\u00020\u0005¢\u0006\u0004\b\u001c\u0010\u001dJ\u001d\u0010\u001e\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0010\u001a\u00020\u0005¢\u0006\u0004\b\u001e\u0010\u001fJ\u0017\u0010 \u001a\u0004\u0018\u00010\u00052\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b \u0010!J\u001d\u0010#\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\r\u001a\u00020\"¢\u0006\u0004\b#\u0010$J\u001d\u0010%\u001a\u00020\"2\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0010\u001a\u00020\"¢\u0006\u0004\b%\u0010&J\u0017\u0010'\u001a\u0004\u0018\u00010\"2\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b'\u0010(J\u001d\u0010*\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\r\u001a\u00020)¢\u0006\u0004\b*\u0010+J\u001d\u0010,\u001a\u00020)2\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0010\u001a\u00020)¢\u0006\u0004\b,\u0010-J\u0017\u0010.\u001a\u0004\u0018\u00010)2\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b.\u0010/J\u001d\u00100\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\r\u001a\u00020\t¢\u0006\u0004\b0\u00101J\u001d\u00102\u001a\u00020\t2\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0010\u001a\u00020\t¢\u0006\u0004\b2\u00103J\u0017\u00104\u001a\u0004\u0018\u00010\t2\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b4\u00105R\u0014\u00108\u001a\u0002068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b'\u00107R\u0017\u0010<\u001a\b\u0012\u0004\u0012\u00020\u0005098F¢\u0006\u0006\u001a\u0004\b:\u0010;R\u0011\u0010?\u001a\u00020\f8F¢\u0006\u0006\u001a\u0004\b=\u0010>¨\u0006@"}, m150671d2 = {"Lcom/russhwolf/settings/coroutines/BlockingSuspendSettings;", "Lcom/russhwolf/settings/Settings;", "", "clear", "()V", "", C14170v8.h.f104159W, "remove", "(Ljava/lang/String;)V", "", "g", "(Ljava/lang/String;)Z", "", "value", "putInt", "(Ljava/lang/String;I)V", "defaultValue", "getInt", "(Ljava/lang/String;I)I", "e", "(Ljava/lang/String;)Ljava/lang/Integer;", "", "putLong", "(Ljava/lang/String;J)V", "getLong", "(Ljava/lang/String;J)J", "m", "(Ljava/lang/String;)Ljava/lang/Long;", "putString", "(Ljava/lang/String;Ljava/lang/String;)V", "getString", "(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;", "c", "(Ljava/lang/String;)Ljava/lang/String;", "", "putFloat", "(Ljava/lang/String;F)V", "getFloat", "(Ljava/lang/String;F)F", "a", "(Ljava/lang/String;)Ljava/lang/Float;", "", "o", "(Ljava/lang/String;D)V", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(Ljava/lang/String;D)D", "f", "(Ljava/lang/String;)Ljava/lang/Double;", "putBoolean", "(Ljava/lang/String;Z)V", "getBoolean", "(Ljava/lang/String;Z)Z", "l", "(Ljava/lang/String;)Ljava/lang/Boolean;", "Lcom/russhwolf/settings/coroutines/SuspendSettings;", "Lcom/russhwolf/settings/coroutines/SuspendSettings;", "delegate", "", "getKeys", "()Ljava/util/Set;", "keys", "getSize", "()I", "size", "multiplatform-settings-coroutines_release"}, m150672k = 1, m150673mv = {1, 9, 0}, m150675xi = 48)
class BlockingSuspendSettings implements Settings {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private final SuspendSettings delegate;

    /* JADX INFO: renamed from: com.russhwolf.settings.coroutines.BlockingSuspendSettings$clear$1 */
    /* JADX INFO: loaded from: classes8.dex */
    @Metadata(m150670d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, m150671d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m150672k = 3, m150673mv = {1, 9, 0}, m150675xi = 48)
    @DebugMetadata(m151440c = "com.russhwolf.settings.coroutines.BlockingSuspendSettings$clear$1", m151441f = "BlockingConverters.kt", m151442l = {46}, m151443m = "invokeSuspend")
    static final class C183461 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: l */
        int f130642l;

        C183461(Continuation continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return BlockingSuspendSettings.this.new C183461(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation continuation) {
            return ((C183461) create(coroutineScope, continuation)).invokeSuspend(Unit.f175455a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objF = IntrinsicsKt.m151432f();
            int i3 = this.f130642l;
            if (i3 == 0) {
                ResultKt.m150695b(obj);
                SuspendSettings suspendSettings = BlockingSuspendSettings.this.delegate;
                this.f130642l = 1;
                if (suspendSettings.mo119458a(this) == objF) {
                    return objF;
                }
            } else {
                if (i3 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.m150695b(obj);
            }
            return Unit.f175455a;
        }
    }

    /* JADX INFO: renamed from: com.russhwolf.settings.coroutines.BlockingSuspendSettings$getBoolean$1 */
    /* JADX INFO: loaded from: classes.dex */
    @Metadata(m150670d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u000b\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, m150671d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m150672k = 3, m150673mv = {1, 9, 0}, m150675xi = 48)
    @DebugMetadata(m151440c = "com.russhwolf.settings.coroutines.BlockingSuspendSettings$getBoolean$1", m151441f = "BlockingConverters.kt", m151442l = {IronSourceConstants.TROUBLESHOOTING_AD_QUALITY_SDK_WAS_ALREADY_INITIALIZED_EVENT}, m151443m = "invokeSuspend")
    static final class C183471 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Boolean>, Object> {

        /* JADX INFO: renamed from: l */
        int f130644l;

        /* JADX INFO: renamed from: n */
        final /* synthetic */ String f130646n;

        /* JADX INFO: renamed from: o */
        final /* synthetic */ boolean f130647o;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C183471(String str, boolean z2, Continuation continuation) {
            super(2, continuation);
            this.f130646n = str;
            this.f130647o = z2;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return BlockingSuspendSettings.this.new C183471(this.f130646n, this.f130647o, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation continuation) {
            return ((C183471) create(coroutineScope, continuation)).invokeSuspend(Unit.f175455a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objF = IntrinsicsKt.m151432f();
            int i3 = this.f130644l;
            if (i3 == 0) {
                ResultKt.m150695b(obj);
                SuspendSettings suspendSettings = BlockingSuspendSettings.this.delegate;
                String str = this.f130646n;
                boolean z2 = this.f130647o;
                this.f130644l = 1;
                obj = suspendSettings.mo119446g(str, z2, this);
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

    /* JADX INFO: renamed from: com.russhwolf.settings.coroutines.BlockingSuspendSettings$getFloat$1 */
    /* JADX INFO: loaded from: classes12.dex */
    @Metadata(m150670d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0007\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, m150671d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m150672k = 3, m150673mv = {1, 9, 0}, m150675xi = 48)
    @DebugMetadata(m151440c = "com.russhwolf.settings.coroutines.BlockingSuspendSettings$getFloat$1", m151441f = "BlockingConverters.kt", m151442l = {IronSourceConstants.TEST_SUITE_LAUNCH_TS}, m151443m = "invokeSuspend")
    static final class C183481 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Float>, Object> {

        /* JADX INFO: renamed from: l */
        int f130658l;

        /* JADX INFO: renamed from: n */
        final /* synthetic */ String f130660n;

        /* JADX INFO: renamed from: o */
        final /* synthetic */ float f130661o;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C183481(String str, float f3, Continuation continuation) {
            super(2, continuation);
            this.f130660n = str;
            this.f130661o = f3;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return BlockingSuspendSettings.this.new C183481(this.f130660n, this.f130661o, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation continuation) {
            return ((C183481) create(coroutineScope, continuation)).invokeSuspend(Unit.f175455a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objF = IntrinsicsKt.m151432f();
            int i3 = this.f130658l;
            if (i3 == 0) {
                ResultKt.m150695b(obj);
                SuspendSettings suspendSettings = BlockingSuspendSettings.this.delegate;
                String str = this.f130660n;
                float f3 = this.f130661o;
                this.f130658l = 1;
                obj = suspendSettings.mo119447i(str, f3, this);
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

    /* JADX INFO: renamed from: com.russhwolf.settings.coroutines.BlockingSuspendSettings$getInt$1 */
    /* JADX INFO: loaded from: classes6.dex */
    @Metadata(m150670d1 = {"\u0000\n\n\u0000\n\u0002\u0010\b\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, m150671d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m150672k = 3, m150673mv = {1, 9, 0}, m150675xi = 48)
    @DebugMetadata(m151440c = "com.russhwolf.settings.coroutines.BlockingSuspendSettings$getInt$1", m151441f = "BlockingConverters.kt", m151442l = {IronSourceConstants.SET_USER_ID}, m151443m = "invokeSuspend")
    static final class C183491 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Integer>, Object> {

        /* JADX INFO: renamed from: l */
        int f130665l;

        /* JADX INFO: renamed from: n */
        final /* synthetic */ String f130667n;

        /* JADX INFO: renamed from: o */
        final /* synthetic */ int f130668o;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C183491(String str, int i3, Continuation continuation) {
            super(2, continuation);
            this.f130667n = str;
            this.f130668o = i3;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return BlockingSuspendSettings.this.new C183491(this.f130667n, this.f130668o, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation continuation) {
            return ((C183491) create(coroutineScope, continuation)).invokeSuspend(Unit.f175455a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objF = IntrinsicsKt.m151432f();
            int i3 = this.f130665l;
            if (i3 == 0) {
                ResultKt.m150695b(obj);
                SuspendSettings suspendSettings = BlockingSuspendSettings.this.delegate;
                String str = this.f130667n;
                int i4 = this.f130668o;
                this.f130665l = 1;
                obj = suspendSettings.mo119448m(str, i4, this);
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

    /* JADX INFO: renamed from: com.russhwolf.settings.coroutines.BlockingSuspendSettings$getLong$1 */
    /* JADX INFO: loaded from: classes14.dex */
    @Metadata(m150670d1 = {"\u0000\n\n\u0000\n\u0002\u0010\t\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, m150671d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m150672k = 3, m150673mv = {1, 9, 0}, m150675xi = 48)
    @DebugMetadata(m151440c = "com.russhwolf.settings.coroutines.BlockingSuspendSettings$getLong$1", m151441f = "BlockingConverters.kt", m151442l = {58}, m151443m = "invokeSuspend")
    static final class C183501 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Long>, Object> {

        /* JADX INFO: renamed from: l */
        int f130672l;

        /* JADX INFO: renamed from: n */
        final /* synthetic */ String f130674n;

        /* JADX INFO: renamed from: o */
        final /* synthetic */ long f130675o;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C183501(String str, long j3, Continuation continuation) {
            super(2, continuation);
            this.f130674n = str;
            this.f130675o = j3;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return BlockingSuspendSettings.this.new C183501(this.f130674n, this.f130675o, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation continuation) {
            return ((C183501) create(coroutineScope, continuation)).invokeSuspend(Unit.f175455a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objF = IntrinsicsKt.m151432f();
            int i3 = this.f130672l;
            if (i3 == 0) {
                ResultKt.m150695b(obj);
                SuspendSettings suspendSettings = BlockingSuspendSettings.this.delegate;
                String str = this.f130674n;
                long j3 = this.f130675o;
                this.f130672l = 1;
                obj = suspendSettings.mo119452w(str, j3, this);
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

    /* JADX INFO: renamed from: com.russhwolf.settings.coroutines.BlockingSuspendSettings$getString$1 */
    /* JADX INFO: loaded from: classes.dex */
    @Metadata(m150670d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u000e\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, m150671d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m150672k = 3, m150673mv = {1, 9, 0}, m150675xi = 48)
    @DebugMetadata(m151440c = "com.russhwolf.settings.coroutines.BlockingSuspendSettings$getString$1", m151441f = "BlockingConverters.kt", m151442l = {64}, m151443m = "invokeSuspend")
    static final class C183511 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super String>, Object> {

        /* JADX INFO: renamed from: l */
        int f130679l;

        /* JADX INFO: renamed from: n */
        final /* synthetic */ String f130681n;

        /* JADX INFO: renamed from: o */
        final /* synthetic */ String f130682o;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C183511(String str, String str2, Continuation continuation) {
            super(2, continuation);
            this.f130681n = str;
            this.f130682o = str2;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return BlockingSuspendSettings.this.new C183511(this.f130681n, this.f130682o, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation continuation) {
            return ((C183511) create(coroutineScope, continuation)).invokeSuspend(Unit.f175455a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objF = IntrinsicsKt.m151432f();
            int i3 = this.f130679l;
            if (i3 == 0) {
                ResultKt.m150695b(obj);
                SuspendSettings suspendSettings = BlockingSuspendSettings.this.delegate;
                String str = this.f130681n;
                String str2 = this.f130682o;
                this.f130679l = 1;
                obj = suspendSettings.mo119449p(str, str2, this);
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

    /* JADX INFO: renamed from: com.russhwolf.settings.coroutines.BlockingSuspendSettings$putBoolean$1 */
    /* JADX INFO: loaded from: classes12.dex */
    @Metadata(m150670d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, m150671d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m150672k = 3, m150673mv = {1, 9, 0}, m150675xi = 48)
    @DebugMetadata(m151440c = "com.russhwolf.settings.coroutines.BlockingSuspendSettings$putBoolean$1", m151441f = "BlockingConverters.kt", m151442l = {80}, m151443m = "invokeSuspend")
    static final class C183521 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: l */
        int f130691l;

        /* JADX INFO: renamed from: n */
        final /* synthetic */ String f130693n;

        /* JADX INFO: renamed from: o */
        final /* synthetic */ boolean f130694o;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C183521(String str, boolean z2, Continuation continuation) {
            super(2, continuation);
            this.f130693n = str;
            this.f130694o = z2;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return BlockingSuspendSettings.this.new C183521(this.f130693n, this.f130694o, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation continuation) {
            return ((C183521) create(coroutineScope, continuation)).invokeSuspend(Unit.f175455a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objF = IntrinsicsKt.m151432f();
            int i3 = this.f130691l;
            if (i3 == 0) {
                ResultKt.m150695b(obj);
                SuspendSettings suspendSettings = BlockingSuspendSettings.this.delegate;
                String str = this.f130693n;
                boolean z2 = this.f130694o;
                this.f130691l = 1;
                if (suspendSettings.mo119463n(str, z2, this) == objF) {
                    return objF;
                }
            } else {
                if (i3 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.m150695b(obj);
            }
            return Unit.f175455a;
        }
    }

    /* JADX INFO: renamed from: com.russhwolf.settings.coroutines.BlockingSuspendSettings$putFloat$1 */
    /* JADX INFO: loaded from: classes6.dex */
    @Metadata(m150670d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, m150671d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m150672k = 3, m150673mv = {1, 9, 0}, m150675xi = 48)
    @DebugMetadata(m151440c = "com.russhwolf.settings.coroutines.BlockingSuspendSettings$putFloat$1", m151441f = "BlockingConverters.kt", m151442l = {68}, m151443m = "invokeSuspend")
    static final class C183531 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: l */
        int f130699l;

        /* JADX INFO: renamed from: n */
        final /* synthetic */ String f130701n;

        /* JADX INFO: renamed from: o */
        final /* synthetic */ float f130702o;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C183531(String str, float f3, Continuation continuation) {
            super(2, continuation);
            this.f130701n = str;
            this.f130702o = f3;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return BlockingSuspendSettings.this.new C183531(this.f130701n, this.f130702o, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation continuation) {
            return ((C183531) create(coroutineScope, continuation)).invokeSuspend(Unit.f175455a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objF = IntrinsicsKt.m151432f();
            int i3 = this.f130699l;
            if (i3 == 0) {
                ResultKt.m150695b(obj);
                SuspendSettings suspendSettings = BlockingSuspendSettings.this.delegate;
                String str = this.f130701n;
                float f3 = this.f130702o;
                this.f130699l = 1;
                if (suspendSettings.mo119460c(str, f3, this) == objF) {
                    return objF;
                }
            } else {
                if (i3 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.m150695b(obj);
            }
            return Unit.f175455a;
        }
    }

    /* JADX INFO: renamed from: com.russhwolf.settings.coroutines.BlockingSuspendSettings$putInt$1 */
    /* JADX INFO: loaded from: classes7.dex */
    @Metadata(m150670d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, m150671d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m150672k = 3, m150673mv = {1, 9, 0}, m150675xi = 48)
    @DebugMetadata(m151440c = "com.russhwolf.settings.coroutines.BlockingSuspendSettings$putInt$1", m151441f = "BlockingConverters.kt", m151442l = {50}, m151443m = "invokeSuspend")
    static final class C183541 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: l */
        int f130703l;

        /* JADX INFO: renamed from: n */
        final /* synthetic */ String f130705n;

        /* JADX INFO: renamed from: o */
        final /* synthetic */ int f130706o;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C183541(String str, int i3, Continuation continuation) {
            super(2, continuation);
            this.f130705n = str;
            this.f130706o = i3;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return BlockingSuspendSettings.this.new C183541(this.f130705n, this.f130706o, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation continuation) {
            return ((C183541) create(coroutineScope, continuation)).invokeSuspend(Unit.f175455a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objF = IntrinsicsKt.m151432f();
            int i3 = this.f130703l;
            if (i3 == 0) {
                ResultKt.m150695b(obj);
                SuspendSettings suspendSettings = BlockingSuspendSettings.this.delegate;
                String str = this.f130705n;
                int i4 = this.f130706o;
                this.f130703l = 1;
                if (suspendSettings.mo119462k(str, i4, this) == objF) {
                    return objF;
                }
            } else {
                if (i3 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.m150695b(obj);
            }
            return Unit.f175455a;
        }
    }

    /* JADX INFO: renamed from: com.russhwolf.settings.coroutines.BlockingSuspendSettings$putLong$1 */
    /* JADX INFO: loaded from: classes14.dex */
    @Metadata(m150670d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, m150671d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m150672k = 3, m150673mv = {1, 9, 0}, m150675xi = 48)
    @DebugMetadata(m151440c = "com.russhwolf.settings.coroutines.BlockingSuspendSettings$putLong$1", m151441f = "BlockingConverters.kt", m151442l = {IronSourceConstants.REGISTER_TRIGGER_FAIL}, m151443m = "invokeSuspend")
    static final class C183551 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: l */
        int f130707l;

        /* JADX INFO: renamed from: n */
        final /* synthetic */ String f130709n;

        /* JADX INFO: renamed from: o */
        final /* synthetic */ long f130710o;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C183551(String str, long j3, Continuation continuation) {
            super(2, continuation);
            this.f130709n = str;
            this.f130710o = j3;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return BlockingSuspendSettings.this.new C183551(this.f130709n, this.f130710o, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation continuation) {
            return ((C183551) create(coroutineScope, continuation)).invokeSuspend(Unit.f175455a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objF = IntrinsicsKt.m151432f();
            int i3 = this.f130707l;
            if (i3 == 0) {
                ResultKt.m150695b(obj);
                SuspendSettings suspendSettings = BlockingSuspendSettings.this.delegate;
                String str = this.f130709n;
                long j3 = this.f130710o;
                this.f130707l = 1;
                if (suspendSettings.mo119465z(str, j3, this) == objF) {
                    return objF;
                }
            } else {
                if (i3 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.m150695b(obj);
            }
            return Unit.f175455a;
        }
    }

    /* JADX INFO: renamed from: com.russhwolf.settings.coroutines.BlockingSuspendSettings$putString$1 */
    /* JADX INFO: loaded from: classes8.dex */
    @Metadata(m150670d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, m150671d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m150672k = 3, m150673mv = {1, 9, 0}, m150675xi = 48)
    @DebugMetadata(m151440c = "com.russhwolf.settings.coroutines.BlockingSuspendSettings$putString$1", m151441f = "BlockingConverters.kt", m151442l = {IronSourceConstants.RETRY_LIMIT}, m151443m = "invokeSuspend")
    static final class C183561 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: l */
        int f130711l;

        /* JADX INFO: renamed from: n */
        final /* synthetic */ String f130713n;

        /* JADX INFO: renamed from: o */
        final /* synthetic */ String f130714o;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C183561(String str, String str2, Continuation continuation) {
            super(2, continuation);
            this.f130713n = str;
            this.f130714o = str2;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return BlockingSuspendSettings.this.new C183561(this.f130713n, this.f130714o, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation continuation) {
            return ((C183561) create(coroutineScope, continuation)).invokeSuspend(Unit.f175455a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objF = IntrinsicsKt.m151432f();
            int i3 = this.f130711l;
            if (i3 == 0) {
                ResultKt.m150695b(obj);
                SuspendSettings suspendSettings = BlockingSuspendSettings.this.delegate;
                String str = this.f130713n;
                String str2 = this.f130714o;
                this.f130711l = 1;
                if (suspendSettings.mo119457E(str, str2, this) == objF) {
                    return objF;
                }
            } else {
                if (i3 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.m150695b(obj);
            }
            return Unit.f175455a;
        }
    }

    /* JADX INFO: renamed from: com.russhwolf.settings.coroutines.BlockingSuspendSettings$remove$1 */
    /* JADX INFO: loaded from: classes.dex */
    @Metadata(m150670d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, m150671d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m150672k = 3, m150673mv = {1, 9, 0}, m150675xi = 48)
    @DebugMetadata(m151440c = "com.russhwolf.settings.coroutines.BlockingSuspendSettings$remove$1", m151441f = "BlockingConverters.kt", m151442l = {47}, m151443m = "invokeSuspend")
    static final class C183571 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: l */
        int f130715l;

        /* JADX INFO: renamed from: n */
        final /* synthetic */ String f130717n;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C183571(String str, Continuation continuation) {
            super(2, continuation);
            this.f130717n = str;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return BlockingSuspendSettings.this.new C183571(this.f130717n, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation continuation) {
            return ((C183571) create(coroutineScope, continuation)).invokeSuspend(Unit.f175455a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objF = IntrinsicsKt.m151432f();
            int i3 = this.f130715l;
            if (i3 == 0) {
                ResultKt.m150695b(obj);
                SuspendSettings suspendSettings = BlockingSuspendSettings.this.delegate;
                String str = this.f130717n;
                this.f130715l = 1;
                if (suspendSettings.mo119456D(str, this) == objF) {
                    return objF;
                }
            } else {
                if (i3 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.m150695b(obj);
            }
            return Unit.f175455a;
        }
    }

    @Override // com.russhwolf.settings.Settings
    /* JADX INFO: renamed from: a */
    public final Float mo119388a(String key) {
        Intrinsics.m151744j(key, "key");
        return (Float) BuildersKt__BuildersKt.m158290b(null, new BlockingSuspendSettings$getFloatOrNull$1(this, key, null), 1, null);
    }

    @Override // com.russhwolf.settings.Settings
    /* JADX INFO: renamed from: b */
    public final double mo119389b(String key, double defaultValue) {
        Intrinsics.m151744j(key, "key");
        return ((Number) BuildersKt__BuildersKt.m158290b(null, new BlockingSuspendSettings$getDouble$1(this, key, defaultValue, null), 1, null)).doubleValue();
    }

    @Override // com.russhwolf.settings.Settings
    /* JADX INFO: renamed from: c */
    public final String mo119390c(String key) {
        Intrinsics.m151744j(key, "key");
        return (String) BuildersKt__BuildersKt.m158290b(null, new BlockingSuspendSettings$getStringOrNull$1(this, key, null), 1, null);
    }

    @Override // com.russhwolf.settings.Settings
    public final void clear() {
        BuildersKt__BuildersKt.m158290b(null, new C183461(null), 1, null);
    }

    @Override // com.russhwolf.settings.Settings
    /* JADX INFO: renamed from: e */
    public final Integer mo119391e(String key) {
        Intrinsics.m151744j(key, "key");
        return (Integer) BuildersKt__BuildersKt.m158290b(null, new BlockingSuspendSettings$getIntOrNull$1(this, key, null), 1, null);
    }

    @Override // com.russhwolf.settings.Settings
    /* JADX INFO: renamed from: f */
    public final Double mo119392f(String key) {
        Intrinsics.m151744j(key, "key");
        return (Double) BuildersKt__BuildersKt.m158290b(null, new BlockingSuspendSettings$getDoubleOrNull$1(this, key, null), 1, null);
    }

    @Override // com.russhwolf.settings.Settings
    /* JADX INFO: renamed from: g */
    public final boolean mo119393g(String key) {
        Intrinsics.m151744j(key, "key");
        return ((Boolean) BuildersKt__BuildersKt.m158290b(null, new BlockingSuspendSettings$hasKey$1(this, key, null), 1, null)).booleanValue();
    }

    @Override // com.russhwolf.settings.Settings
    public final boolean getBoolean(String key, boolean defaultValue) {
        Intrinsics.m151744j(key, "key");
        return ((Boolean) BuildersKt__BuildersKt.m158290b(null, new C183471(key, defaultValue, null), 1, null)).booleanValue();
    }

    @Override // com.russhwolf.settings.Settings
    public final float getFloat(String key, float defaultValue) {
        Intrinsics.m151744j(key, "key");
        return ((Number) BuildersKt__BuildersKt.m158290b(null, new C183481(key, defaultValue, null), 1, null)).floatValue();
    }

    @Override // com.russhwolf.settings.Settings
    public final int getInt(String key, int defaultValue) {
        Intrinsics.m151744j(key, "key");
        return ((Number) BuildersKt__BuildersKt.m158290b(null, new C183491(key, defaultValue, null), 1, null)).intValue();
    }

    @Override // com.russhwolf.settings.Settings
    public final Set getKeys() {
        return (Set) BuildersKt__BuildersKt.m158290b(null, new BlockingSuspendSettings$keys$1(this, null), 1, null);
    }

    @Override // com.russhwolf.settings.Settings
    public final long getLong(String key, long defaultValue) {
        Intrinsics.m151744j(key, "key");
        return ((Number) BuildersKt__BuildersKt.m158290b(null, new C183501(key, defaultValue, null), 1, null)).longValue();
    }

    @Override // com.russhwolf.settings.Settings
    public final int getSize() {
        return ((Number) BuildersKt__BuildersKt.m158290b(null, new BlockingSuspendSettings$size$1(this, null), 1, null)).intValue();
    }

    @Override // com.russhwolf.settings.Settings
    public final String getString(String key, String defaultValue) {
        Intrinsics.m151744j(key, "key");
        Intrinsics.m151744j(defaultValue, "defaultValue");
        return (String) BuildersKt__BuildersKt.m158290b(null, new C183511(key, defaultValue, null), 1, null);
    }

    @Override // com.russhwolf.settings.Settings
    /* JADX INFO: renamed from: l */
    public final Boolean mo119394l(String key) {
        Intrinsics.m151744j(key, "key");
        return (Boolean) BuildersKt__BuildersKt.m158290b(null, new BlockingSuspendSettings$getBooleanOrNull$1(this, key, null), 1, null);
    }

    @Override // com.russhwolf.settings.Settings
    /* JADX INFO: renamed from: m */
    public final Long mo119395m(String key) {
        Intrinsics.m151744j(key, "key");
        return (Long) BuildersKt__BuildersKt.m158290b(null, new BlockingSuspendSettings$getLongOrNull$1(this, key, null), 1, null);
    }

    @Override // com.russhwolf.settings.Settings
    /* JADX INFO: renamed from: o */
    public final void mo119396o(String key, double value) {
        Intrinsics.m151744j(key, "key");
        BuildersKt__BuildersKt.m158290b(null, new BlockingSuspendSettings$putDouble$1(this, key, value, null), 1, null);
    }

    @Override // com.russhwolf.settings.Settings
    public final void putBoolean(String key, boolean value) {
        Intrinsics.m151744j(key, "key");
        BuildersKt__BuildersKt.m158290b(null, new C183521(key, value, null), 1, null);
    }

    @Override // com.russhwolf.settings.Settings
    public final void putFloat(String key, float value) {
        Intrinsics.m151744j(key, "key");
        BuildersKt__BuildersKt.m158290b(null, new C183531(key, value, null), 1, null);
    }

    @Override // com.russhwolf.settings.Settings
    public final void putInt(String key, int value) {
        Intrinsics.m151744j(key, "key");
        BuildersKt__BuildersKt.m158290b(null, new C183541(key, value, null), 1, null);
    }

    @Override // com.russhwolf.settings.Settings
    public final void putLong(String key, long value) {
        Intrinsics.m151744j(key, "key");
        BuildersKt__BuildersKt.m158290b(null, new C183551(key, value, null), 1, null);
    }

    @Override // com.russhwolf.settings.Settings
    public final void putString(String key, String value) {
        Intrinsics.m151744j(key, "key");
        Intrinsics.m151744j(value, "value");
        BuildersKt__BuildersKt.m158290b(null, new C183561(key, value, null), 1, null);
    }

    @Override // com.russhwolf.settings.Settings
    public final void remove(String key) {
        Intrinsics.m151744j(key, "key");
        BuildersKt__BuildersKt.m158290b(null, new C183571(key, null), 1, null);
    }
}
