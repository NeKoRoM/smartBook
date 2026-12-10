package com.unity3d.services.core.domain.task;

import com.google.android.gms.fido.u2f.api.common.RegisterRequest;
import com.json.mediationsdk.utils.IronSourceConstants;
import com.unity3d.services.core.configuration.Configuration;
import com.unity3d.services.core.configuration.ErrorState;
import com.unity3d.services.core.configuration.InitializeEventsMetricSender;
import com.unity3d.services.core.domain.ResultExtensionsKt;
import com.unity3d.services.core.lifecycle.CachedLifecycle;
import com.unity3d.services.core.log.DeviceLog;
import java.util.concurrent.CancellationException;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineName;
import kotlinx.coroutines.CoroutineScope;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(m150670d1 = {"\u0000\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001*\u00020\u0003H\u008a@"}, m150671d2 = {"<anonymous>", "Lkotlin/Result;", "", "Lkotlinx/coroutines/CoroutineScope;"}, m150672k = 3, m150673mv = {1, 8, 0}, m150675xi = 48)
@DebugMetadata(m151440c = "com.unity3d.services.core.domain.task.InitializeSDK$doWork$2", m151441f = "InitializeSDK.kt", m151442l = {44, 49, IronSourceConstants.SET_META_DATA_AFTER_INIT, IronSourceConstants.REGISTER_TRIGGER_FAIL, 58, IronSourceConstants.RETRY_LIMIT, RegisterRequest.U2F_V1_CHALLENGE_BYTE_LENGTH, 80, IronSourceConstants.TROUBLESHOOTING_AD_QUALITY_SDK_FAILED_TO_INITIALIZE_EVENT, 91, 94, 97}, m151443m = "invokeSuspend")
@SourceDebugExtension
final class InitializeSDK$doWork$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Result<? extends Unit>>, Object> {
    private /* synthetic */ Object L$0;
    Object L$1;
    Object L$2;
    Object L$3;
    int label;
    final /* synthetic */ InitializeSDK this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    InitializeSDK$doWork$2(InitializeSDK initializeSDK, Continuation<? super InitializeSDK$doWork$2> continuation) {
        super(2, continuation);
        this.this$0 = initializeSDK;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @NotNull
    public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
        InitializeSDK$doWork$2 initializeSDK$doWork$2 = new InitializeSDK$doWork$2(this.this$0, continuation);
        initializeSDK$doWork$2.L$0 = obj;
        return initializeSDK$doWork$2;
    }

    @Override // kotlin.jvm.functions.Function2
    @Nullable
    public final Object invoke(@NotNull CoroutineScope coroutineScope, @Nullable Continuation<? super Result<Unit>> continuation) {
        return ((InitializeSDK$doWork$2) create(coroutineScope, continuation)).invokeSuspend(Unit.f175455a);
    }

    /* JADX WARN: Code duplicated, block: B:101:0x026c A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:104:0x0273 A[Catch: all -> 0x001d, CancellationException -> 0x0020, TryCatch #2 {CancellationException -> 0x0020, all -> 0x001d, blocks: (B:6:0x0012, B:122:0x02f2, B:13:0x0029, B:119:0x02d5, B:16:0x0034, B:114:0x02bc, B:116:0x02c2, B:19:0x0047, B:107:0x0288, B:110:0x0298, B:22:0x0052, B:102:0x026d, B:104:0x0273, B:26:0x0062, B:88:0x0207, B:90:0x020d, B:91:0x0218, B:29:0x007a, B:82:0x01e8, B:84:0x01ee, B:92:0x0219, B:94:0x0224, B:96:0x022e, B:98:0x0234, B:99:0x024b, B:108:0x0292, B:123:0x02fc, B:124:0x0303, B:32:0x0093, B:79:0x01c7, B:35:0x00a4, B:74:0x01ab, B:76:0x01b1, B:38:0x00b4, B:67:0x0180, B:69:0x0186, B:70:0x0191, B:41:0x00ca, B:61:0x0163, B:63:0x0169, B:71:0x0192, B:44:0x00dd, B:52:0x011d, B:54:0x0123, B:55:0x013b, B:58:0x0147, B:48:0x00f2), top: B:135:0x0007 }] */
    /* JADX WARN: Code duplicated, block: B:106:0x0287 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:108:0x0292 A[Catch: all -> 0x001d, CancellationException -> 0x0020, TryCatch #2 {CancellationException -> 0x0020, all -> 0x001d, blocks: (B:6:0x0012, B:122:0x02f2, B:13:0x0029, B:119:0x02d5, B:16:0x0034, B:114:0x02bc, B:116:0x02c2, B:19:0x0047, B:107:0x0288, B:110:0x0298, B:22:0x0052, B:102:0x026d, B:104:0x0273, B:26:0x0062, B:88:0x0207, B:90:0x020d, B:91:0x0218, B:29:0x007a, B:82:0x01e8, B:84:0x01ee, B:92:0x0219, B:94:0x0224, B:96:0x022e, B:98:0x0234, B:99:0x024b, B:108:0x0292, B:123:0x02fc, B:124:0x0303, B:32:0x0093, B:79:0x01c7, B:35:0x00a4, B:74:0x01ab, B:76:0x01b1, B:38:0x00b4, B:67:0x0180, B:69:0x0186, B:70:0x0191, B:41:0x00ca, B:61:0x0163, B:63:0x0169, B:71:0x0192, B:44:0x00dd, B:52:0x011d, B:54:0x0123, B:55:0x013b, B:58:0x0147, B:48:0x00f2), top: B:135:0x0007 }] */
    /* JADX WARN: Code duplicated, block: B:112:0x02b9 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:113:0x02ba  */
    /* JADX WARN: Code duplicated, block: B:116:0x02c2 A[Catch: all -> 0x001d, CancellationException -> 0x0020, TryCatch #2 {CancellationException -> 0x0020, all -> 0x001d, blocks: (B:6:0x0012, B:122:0x02f2, B:13:0x0029, B:119:0x02d5, B:16:0x0034, B:114:0x02bc, B:116:0x02c2, B:19:0x0047, B:107:0x0288, B:110:0x0298, B:22:0x0052, B:102:0x026d, B:104:0x0273, B:26:0x0062, B:88:0x0207, B:90:0x020d, B:91:0x0218, B:29:0x007a, B:82:0x01e8, B:84:0x01ee, B:92:0x0219, B:94:0x0224, B:96:0x022e, B:98:0x0234, B:99:0x024b, B:108:0x0292, B:123:0x02fc, B:124:0x0303, B:32:0x0093, B:79:0x01c7, B:35:0x00a4, B:74:0x01ab, B:76:0x01b1, B:38:0x00b4, B:67:0x0180, B:69:0x0186, B:70:0x0191, B:41:0x00ca, B:61:0x0163, B:63:0x0169, B:71:0x0192, B:44:0x00dd, B:52:0x011d, B:54:0x0123, B:55:0x013b, B:58:0x0147, B:48:0x00f2), top: B:135:0x0007 }] */
    /* JADX WARN: Code duplicated, block: B:118:0x02d4 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:121:0x02f1 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:123:0x02fc A[Catch: all -> 0x001d, CancellationException -> 0x0020, TryCatch #2 {CancellationException -> 0x0020, all -> 0x001d, blocks: (B:6:0x0012, B:122:0x02f2, B:13:0x0029, B:119:0x02d5, B:16:0x0034, B:114:0x02bc, B:116:0x02c2, B:19:0x0047, B:107:0x0288, B:110:0x0298, B:22:0x0052, B:102:0x026d, B:104:0x0273, B:26:0x0062, B:88:0x0207, B:90:0x020d, B:91:0x0218, B:29:0x007a, B:82:0x01e8, B:84:0x01ee, B:92:0x0219, B:94:0x0224, B:96:0x022e, B:98:0x0234, B:99:0x024b, B:108:0x0292, B:123:0x02fc, B:124:0x0303, B:32:0x0093, B:79:0x01c7, B:35:0x00a4, B:74:0x01ab, B:76:0x01b1, B:38:0x00b4, B:67:0x0180, B:69:0x0186, B:70:0x0191, B:41:0x00ca, B:61:0x0163, B:63:0x0169, B:71:0x0192, B:44:0x00dd, B:52:0x011d, B:54:0x0123, B:55:0x013b, B:58:0x0147, B:48:0x00f2), top: B:135:0x0007 }] */
    /* JADX WARN: Code duplicated, block: B:128:0x0314  */
    /* JADX WARN: Code duplicated, block: B:129:0x0319  */
    /* JADX WARN: Code duplicated, block: B:131:0x031f  */
    /* JADX WARN: Code duplicated, block: B:136:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:137:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:54:0x0123 A[Catch: all -> 0x001d, CancellationException -> 0x0020, TryCatch #2 {CancellationException -> 0x0020, all -> 0x001d, blocks: (B:6:0x0012, B:122:0x02f2, B:13:0x0029, B:119:0x02d5, B:16:0x0034, B:114:0x02bc, B:116:0x02c2, B:19:0x0047, B:107:0x0288, B:110:0x0298, B:22:0x0052, B:102:0x026d, B:104:0x0273, B:26:0x0062, B:88:0x0207, B:90:0x020d, B:91:0x0218, B:29:0x007a, B:82:0x01e8, B:84:0x01ee, B:92:0x0219, B:94:0x0224, B:96:0x022e, B:98:0x0234, B:99:0x024b, B:108:0x0292, B:123:0x02fc, B:124:0x0303, B:32:0x0093, B:79:0x01c7, B:35:0x00a4, B:74:0x01ab, B:76:0x01b1, B:38:0x00b4, B:67:0x0180, B:69:0x0186, B:70:0x0191, B:41:0x00ca, B:61:0x0163, B:63:0x0169, B:71:0x0192, B:44:0x00dd, B:52:0x011d, B:54:0x0123, B:55:0x013b, B:58:0x0147, B:48:0x00f2), top: B:135:0x0007 }] */
    /* JADX WARN: Code duplicated, block: B:57:0x0146  */
    /* JADX WARN: Code duplicated, block: B:60:0x0162 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:63:0x0169 A[Catch: all -> 0x001d, CancellationException -> 0x0020, TryCatch #2 {CancellationException -> 0x0020, all -> 0x001d, blocks: (B:6:0x0012, B:122:0x02f2, B:13:0x0029, B:119:0x02d5, B:16:0x0034, B:114:0x02bc, B:116:0x02c2, B:19:0x0047, B:107:0x0288, B:110:0x0298, B:22:0x0052, B:102:0x026d, B:104:0x0273, B:26:0x0062, B:88:0x0207, B:90:0x020d, B:91:0x0218, B:29:0x007a, B:82:0x01e8, B:84:0x01ee, B:92:0x0219, B:94:0x0224, B:96:0x022e, B:98:0x0234, B:99:0x024b, B:108:0x0292, B:123:0x02fc, B:124:0x0303, B:32:0x0093, B:79:0x01c7, B:35:0x00a4, B:74:0x01ab, B:76:0x01b1, B:38:0x00b4, B:67:0x0180, B:69:0x0186, B:70:0x0191, B:41:0x00ca, B:61:0x0163, B:63:0x0169, B:71:0x0192, B:44:0x00dd, B:52:0x011d, B:54:0x0123, B:55:0x013b, B:58:0x0147, B:48:0x00f2), top: B:135:0x0007 }] */
    /* JADX WARN: Code duplicated, block: B:65:0x017e A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:66:0x017f  */
    /* JADX WARN: Code duplicated, block: B:69:0x0186 A[Catch: all -> 0x001d, CancellationException -> 0x0020, TryCatch #2 {CancellationException -> 0x0020, all -> 0x001d, blocks: (B:6:0x0012, B:122:0x02f2, B:13:0x0029, B:119:0x02d5, B:16:0x0034, B:114:0x02bc, B:116:0x02c2, B:19:0x0047, B:107:0x0288, B:110:0x0298, B:22:0x0052, B:102:0x026d, B:104:0x0273, B:26:0x0062, B:88:0x0207, B:90:0x020d, B:91:0x0218, B:29:0x007a, B:82:0x01e8, B:84:0x01ee, B:92:0x0219, B:94:0x0224, B:96:0x022e, B:98:0x0234, B:99:0x024b, B:108:0x0292, B:123:0x02fc, B:124:0x0303, B:32:0x0093, B:79:0x01c7, B:35:0x00a4, B:74:0x01ab, B:76:0x01b1, B:38:0x00b4, B:67:0x0180, B:69:0x0186, B:70:0x0191, B:41:0x00ca, B:61:0x0163, B:63:0x0169, B:71:0x0192, B:44:0x00dd, B:52:0x011d, B:54:0x0123, B:55:0x013b, B:58:0x0147, B:48:0x00f2), top: B:135:0x0007 }] */
    /* JADX WARN: Code duplicated, block: B:71:0x0192 A[Catch: all -> 0x001d, CancellationException -> 0x0020, TryCatch #2 {CancellationException -> 0x0020, all -> 0x001d, blocks: (B:6:0x0012, B:122:0x02f2, B:13:0x0029, B:119:0x02d5, B:16:0x0034, B:114:0x02bc, B:116:0x02c2, B:19:0x0047, B:107:0x0288, B:110:0x0298, B:22:0x0052, B:102:0x026d, B:104:0x0273, B:26:0x0062, B:88:0x0207, B:90:0x020d, B:91:0x0218, B:29:0x007a, B:82:0x01e8, B:84:0x01ee, B:92:0x0219, B:94:0x0224, B:96:0x022e, B:98:0x0234, B:99:0x024b, B:108:0x0292, B:123:0x02fc, B:124:0x0303, B:32:0x0093, B:79:0x01c7, B:35:0x00a4, B:74:0x01ab, B:76:0x01b1, B:38:0x00b4, B:67:0x0180, B:69:0x0186, B:70:0x0191, B:41:0x00ca, B:61:0x0163, B:63:0x0169, B:71:0x0192, B:44:0x00dd, B:52:0x011d, B:54:0x0123, B:55:0x013b, B:58:0x0147, B:48:0x00f2), top: B:135:0x0007 }] */
    /* JADX WARN: Code duplicated, block: B:73:0x01aa A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:76:0x01b1 A[Catch: all -> 0x001d, CancellationException -> 0x0020, TryCatch #2 {CancellationException -> 0x0020, all -> 0x001d, blocks: (B:6:0x0012, B:122:0x02f2, B:13:0x0029, B:119:0x02d5, B:16:0x0034, B:114:0x02bc, B:116:0x02c2, B:19:0x0047, B:107:0x0288, B:110:0x0298, B:22:0x0052, B:102:0x026d, B:104:0x0273, B:26:0x0062, B:88:0x0207, B:90:0x020d, B:91:0x0218, B:29:0x007a, B:82:0x01e8, B:84:0x01ee, B:92:0x0219, B:94:0x0224, B:96:0x022e, B:98:0x0234, B:99:0x024b, B:108:0x0292, B:123:0x02fc, B:124:0x0303, B:32:0x0093, B:79:0x01c7, B:35:0x00a4, B:74:0x01ab, B:76:0x01b1, B:38:0x00b4, B:67:0x0180, B:69:0x0186, B:70:0x0191, B:41:0x00ca, B:61:0x0163, B:63:0x0169, B:71:0x0192, B:44:0x00dd, B:52:0x011d, B:54:0x0123, B:55:0x013b, B:58:0x0147, B:48:0x00f2), top: B:135:0x0007 }] */
    /* JADX WARN: Code duplicated, block: B:78:0x01c6 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:81:0x01e7 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:84:0x01ee A[Catch: all -> 0x001d, CancellationException -> 0x0020, TryCatch #2 {CancellationException -> 0x0020, all -> 0x001d, blocks: (B:6:0x0012, B:122:0x02f2, B:13:0x0029, B:119:0x02d5, B:16:0x0034, B:114:0x02bc, B:116:0x02c2, B:19:0x0047, B:107:0x0288, B:110:0x0298, B:22:0x0052, B:102:0x026d, B:104:0x0273, B:26:0x0062, B:88:0x0207, B:90:0x020d, B:91:0x0218, B:29:0x007a, B:82:0x01e8, B:84:0x01ee, B:92:0x0219, B:94:0x0224, B:96:0x022e, B:98:0x0234, B:99:0x024b, B:108:0x0292, B:123:0x02fc, B:124:0x0303, B:32:0x0093, B:79:0x01c7, B:35:0x00a4, B:74:0x01ab, B:76:0x01b1, B:38:0x00b4, B:67:0x0180, B:69:0x0186, B:70:0x0191, B:41:0x00ca, B:61:0x0163, B:63:0x0169, B:71:0x0192, B:44:0x00dd, B:52:0x011d, B:54:0x0123, B:55:0x013b, B:58:0x0147, B:48:0x00f2), top: B:135:0x0007 }] */
    /* JADX WARN: Code duplicated, block: B:86:0x0205 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:87:0x0206  */
    /* JADX WARN: Code duplicated, block: B:90:0x020d A[Catch: all -> 0x001d, CancellationException -> 0x0020, TryCatch #2 {CancellationException -> 0x0020, all -> 0x001d, blocks: (B:6:0x0012, B:122:0x02f2, B:13:0x0029, B:119:0x02d5, B:16:0x0034, B:114:0x02bc, B:116:0x02c2, B:19:0x0047, B:107:0x0288, B:110:0x0298, B:22:0x0052, B:102:0x026d, B:104:0x0273, B:26:0x0062, B:88:0x0207, B:90:0x020d, B:91:0x0218, B:29:0x007a, B:82:0x01e8, B:84:0x01ee, B:92:0x0219, B:94:0x0224, B:96:0x022e, B:98:0x0234, B:99:0x024b, B:108:0x0292, B:123:0x02fc, B:124:0x0303, B:32:0x0093, B:79:0x01c7, B:35:0x00a4, B:74:0x01ab, B:76:0x01b1, B:38:0x00b4, B:67:0x0180, B:69:0x0186, B:70:0x0191, B:41:0x00ca, B:61:0x0163, B:63:0x0169, B:71:0x0192, B:44:0x00dd, B:52:0x011d, B:54:0x0123, B:55:0x013b, B:58:0x0147, B:48:0x00f2), top: B:135:0x0007 }] */
    /* JADX WARN: Code duplicated, block: B:92:0x0219 A[Catch: all -> 0x001d, CancellationException -> 0x0020, TryCatch #2 {CancellationException -> 0x0020, all -> 0x001d, blocks: (B:6:0x0012, B:122:0x02f2, B:13:0x0029, B:119:0x02d5, B:16:0x0034, B:114:0x02bc, B:116:0x02c2, B:19:0x0047, B:107:0x0288, B:110:0x0298, B:22:0x0052, B:102:0x026d, B:104:0x0273, B:26:0x0062, B:88:0x0207, B:90:0x020d, B:91:0x0218, B:29:0x007a, B:82:0x01e8, B:84:0x01ee, B:92:0x0219, B:94:0x0224, B:96:0x022e, B:98:0x0234, B:99:0x024b, B:108:0x0292, B:123:0x02fc, B:124:0x0303, B:32:0x0093, B:79:0x01c7, B:35:0x00a4, B:74:0x01ab, B:76:0x01b1, B:38:0x00b4, B:67:0x0180, B:69:0x0186, B:70:0x0191, B:41:0x00ca, B:61:0x0163, B:63:0x0169, B:71:0x0192, B:44:0x00dd, B:52:0x011d, B:54:0x0123, B:55:0x013b, B:58:0x0147, B:48:0x00f2), top: B:135:0x0007 }] */
    /* JADX WARN: Code duplicated, block: B:94:0x0224 A[Catch: all -> 0x001d, CancellationException -> 0x0020, TryCatch #2 {CancellationException -> 0x0020, all -> 0x001d, blocks: (B:6:0x0012, B:122:0x02f2, B:13:0x0029, B:119:0x02d5, B:16:0x0034, B:114:0x02bc, B:116:0x02c2, B:19:0x0047, B:107:0x0288, B:110:0x0298, B:22:0x0052, B:102:0x026d, B:104:0x0273, B:26:0x0062, B:88:0x0207, B:90:0x020d, B:91:0x0218, B:29:0x007a, B:82:0x01e8, B:84:0x01ee, B:92:0x0219, B:94:0x0224, B:96:0x022e, B:98:0x0234, B:99:0x024b, B:108:0x0292, B:123:0x02fc, B:124:0x0303, B:32:0x0093, B:79:0x01c7, B:35:0x00a4, B:74:0x01ab, B:76:0x01b1, B:38:0x00b4, B:67:0x0180, B:69:0x0186, B:70:0x0191, B:41:0x00ca, B:61:0x0163, B:63:0x0169, B:71:0x0192, B:44:0x00dd, B:52:0x011d, B:54:0x0123, B:55:0x013b, B:58:0x0147, B:48:0x00f2), top: B:135:0x0007 }] */
    /* JADX WARN: Code duplicated, block: B:96:0x022e A[Catch: all -> 0x001d, CancellationException -> 0x0020, TryCatch #2 {CancellationException -> 0x0020, all -> 0x001d, blocks: (B:6:0x0012, B:122:0x02f2, B:13:0x0029, B:119:0x02d5, B:16:0x0034, B:114:0x02bc, B:116:0x02c2, B:19:0x0047, B:107:0x0288, B:110:0x0298, B:22:0x0052, B:102:0x026d, B:104:0x0273, B:26:0x0062, B:88:0x0207, B:90:0x020d, B:91:0x0218, B:29:0x007a, B:82:0x01e8, B:84:0x01ee, B:92:0x0219, B:94:0x0224, B:96:0x022e, B:98:0x0234, B:99:0x024b, B:108:0x0292, B:123:0x02fc, B:124:0x0303, B:32:0x0093, B:79:0x01c7, B:35:0x00a4, B:74:0x01ab, B:76:0x01b1, B:38:0x00b4, B:67:0x0180, B:69:0x0186, B:70:0x0191, B:41:0x00ca, B:61:0x0163, B:63:0x0169, B:71:0x0192, B:44:0x00dd, B:52:0x011d, B:54:0x0123, B:55:0x013b, B:58:0x0147, B:48:0x00f2), top: B:135:0x0007 }] */
    /* JADX WARN: Instruction removed from duplicated block: B:54:0x0123, please report this as an issue */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) throws Throwable {
        Object objM150685b;
        Throwable thM150688e;
        InitializeSDK initializeSDK;
        CoroutineScope coroutineScope;
        Object value;
        InitializeSDK initializeSDK2;
        Throwable thM150688e2;
        Configuration configuration;
        Configuration configuration2;
        Object objMo168457invokegIAlus;
        Object objMo168457invokegIAlus2;
        ErrorState errorState;
        Throwable thM150688e3;
        Object obj2;
        Throwable thM150688e4;
        CoroutineScope coroutineScope2;
        InitializeSDK initializeSDK3;
        Object obj3;
        InitializationException initializationExceptionOrThrow;
        Object objMo168457invokegIAlus3;
        InitializeStateLoadCache.LoadCacheResult loadCacheResult;
        String webViewData;
        Object objMo168457invokegIAlus4;
        ErrorState errorState2;
        Throwable thM150688e5;
        Object obj4;
        Throwable thM150688e6;
        Object obj5;
        InitializationException initializationExceptionOrThrow2;
        Object objMo168457invokegIAlus5;
        Object obj6;
        InitializeSDK initializeSDK4;
        InitializationException initializationExceptionOrThrow3;
        Object objMo168457invokegIAlus6;
        Object objF = IntrinsicsKt.m151432f();
        try {
            switch (this.label) {
                case 0:
                    ResultKt.m150695b(obj);
                    CoroutineScope coroutineScope3 = (CoroutineScope) this.L$0;
                    initializeSDK = this.this$0;
                    Result.Companion companion = Result.INSTANCE;
                    InitializeEventsMetricSender.getInstance().didInitStart();
                    CachedLifecycle.register();
                    DeviceLog.debug("Unity Ads Init: Loading Config File From Local Storage");
                    ConfigFileFromLocalStorage configFileFromLocalStorage = initializeSDK.configFileFromLocalStorage;
                    ConfigFileFromLocalStorage.Params params = new ConfigFileFromLocalStorage.Params(null, 1, null);
                    this.L$0 = coroutineScope3;
                    this.L$1 = initializeSDK;
                    this.label = 1;
                    Object objMo168457invokegIAlus7 = configFileFromLocalStorage.mo168457invokegIAlus(params, this);
                    if (objMo168457invokegIAlus7 == objF) {
                        return objF;
                    }
                    coroutineScope = coroutineScope3;
                    value = objMo168457invokegIAlus7;
                    initializeSDK2 = initializeSDK;
                    thM150688e2 = Result.m150688e(value);
                    if (thM150688e2 != null) {
                        DeviceLog.debug("Unity Ads Init: Could not load config file from local storage: " + thM150688e2.getMessage());
                    }
                    configuration = new Configuration();
                    if (Result.m150690g(value)) {
                        value = configuration;
                    }
                    configuration2 = (Configuration) value;
                    InitializeStateReset initializeStateReset = initializeSDK2.initializeStateReset;
                    InitializeStateReset.Params params2 = new InitializeStateReset.Params(configuration2);
                    this.L$0 = coroutineScope;
                    this.L$1 = initializeSDK2;
                    this.L$2 = configuration2;
                    this.label = 2;
                    objMo168457invokegIAlus = initializeStateReset.mo168457invokegIAlus(params2, this);
                    if (objMo168457invokegIAlus == objF) {
                        return objF;
                    }
                    if (Result.m150690g(objMo168457invokegIAlus)) {
                        errorState = ErrorState.ResetWebApp;
                        thM150688e3 = Result.m150688e(objMo168457invokegIAlus);
                        this.L$0 = objMo168457invokegIAlus;
                        this.L$1 = null;
                        this.L$2 = null;
                        this.label = 3;
                        if (initializeSDK2.m168461executeErrorStateBWLJW6A(errorState, thM150688e3, configuration2, this) == objF) {
                            return objF;
                        }
                        obj2 = objMo168457invokegIAlus;
                        thM150688e4 = Result.m150688e(obj2);
                        if (thM150688e4 == null) {
                            throw new Exception(ErrorState.ResetWebApp.toString());
                        }
                        throw thM150688e4;
                    }
                    InitializeStateConfig initializeStateConfig = initializeSDK2.initializeStateConfig;
                    InitializeStateConfig.Params params3 = new InitializeStateConfig.Params(configuration2);
                    this.L$0 = coroutineScope;
                    this.L$1 = initializeSDK2;
                    this.L$2 = configuration2;
                    this.label = 4;
                    objMo168457invokegIAlus2 = initializeStateConfig.mo168457invokegIAlus(params3, this);
                    if (objMo168457invokegIAlus2 == objF) {
                        return objF;
                    }
                    coroutineScope2 = coroutineScope;
                    initializeSDK3 = initializeSDK2;
                    obj3 = objMo168457invokegIAlus2;
                    if (Result.m150690g(obj3)) {
                        initializationExceptionOrThrow = ResultExtensionsKt.getInitializationExceptionOrThrow(obj3);
                        this.L$0 = coroutineScope2;
                        this.L$1 = initializeSDK3;
                        this.L$2 = obj3;
                        this.L$3 = configuration2;
                        this.label = 5;
                        if (initializeSDK3.handleInitializationException(initializationExceptionOrThrow, this) == objF) {
                            return objF;
                        }
                    }
                    InitializeStateLoadCache initializeStateLoadCache = initializeSDK3.initializeStateLoadCache;
                    ResultKt.m150695b(obj3);
                    InitializeStateLoadCache.Params params4 = new InitializeStateLoadCache.Params((Configuration) obj3);
                    this.L$0 = coroutineScope2;
                    this.L$1 = initializeSDK3;
                    this.L$2 = obj3;
                    this.L$3 = configuration2;
                    this.label = 6;
                    objMo168457invokegIAlus3 = initializeStateLoadCache.mo168457invokegIAlus(params4, this);
                    if (objMo168457invokegIAlus3 == objF) {
                        return objF;
                    }
                    if (Result.m150690g(objMo168457invokegIAlus3)) {
                        errorState2 = ErrorState.LoadCache;
                        thM150688e5 = Result.m150688e(objMo168457invokegIAlus3);
                        this.L$0 = objMo168457invokegIAlus3;
                        this.L$1 = null;
                        this.L$2 = null;
                        this.L$3 = null;
                        this.label = 7;
                        if (initializeSDK3.m168461executeErrorStateBWLJW6A(errorState2, thM150688e5, configuration2, this) == objF) {
                            return objF;
                        }
                        obj4 = objMo168457invokegIAlus3;
                        thM150688e6 = Result.m150688e(obj4);
                        if (thM150688e6 == null) {
                            throw new Exception(ErrorState.LoadCache.toString());
                        }
                        throw thM150688e6;
                    }
                    ResultKt.m150695b(objMo168457invokegIAlus3);
                    loadCacheResult = (InitializeStateLoadCache.LoadCacheResult) objMo168457invokegIAlus3;
                    if (!loadCacheResult.getHasHashMismatch()) {
                        webViewData = loadCacheResult.getWebViewData();
                        if (webViewData == null) {
                            throw new IllegalStateException("WebView is missing.");
                        }
                    } else if (configuration2.getExperiments().isWebViewAsyncDownloadEnabled() || loadCacheResult.getWebViewData() == null) {
                        InitializeStateLoadWeb initializeStateLoadWeb = initializeSDK3.initializeStateLoadWeb;
                        ResultKt.m150695b(obj3);
                        InitializeStateLoadWeb.Params params5 = new InitializeStateLoadWeb.Params((Configuration) obj3);
                        this.L$0 = initializeSDK3;
                        this.L$1 = obj3;
                        this.L$2 = null;
                        this.L$3 = null;
                        this.label = 8;
                        objMo168457invokegIAlus4 = initializeStateLoadWeb.mo168457invokegIAlus(params5, this);
                        if (objMo168457invokegIAlus4 == objF) {
                            return objF;
                        }
                        obj5 = objMo168457invokegIAlus4;
                        if (Result.m150690g(obj5)) {
                            initializationExceptionOrThrow2 = ResultExtensionsKt.getInitializationExceptionOrThrow(obj5);
                            this.L$0 = initializeSDK3;
                            this.L$1 = obj3;
                            this.L$2 = obj5;
                            this.label = 9;
                            if (initializeSDK3.handleInitializationException(initializationExceptionOrThrow2, this) == objF) {
                                return objF;
                            }
                        }
                        ResultKt.m150695b(obj5);
                        webViewData = ((InitializeStateLoadWeb.LoadWebResult) obj5).getWebViewDataString();
                    } else {
                        BuildersKt__Builders_commonKt.m158294d(coroutineScope2, new CoroutineName("LaunchLoadWeb"), null, new InitializeSDK$doWork$2$1$webViewData$1(initializeSDK3, obj3, null), 2, null);
                        webViewData = loadCacheResult.getWebViewData();
                    }
                    InitializeStateCreate initializeStateCreate = initializeSDK3.initializeStateCreate;
                    ResultKt.m150695b(obj3);
                    InitializeStateCreate.Params params6 = new InitializeStateCreate.Params((Configuration) obj3, webViewData);
                    this.L$0 = initializeSDK3;
                    this.L$1 = obj3;
                    this.L$2 = null;
                    this.L$3 = null;
                    this.label = 10;
                    objMo168457invokegIAlus5 = initializeStateCreate.mo168457invokegIAlus(params6, this);
                    if (objMo168457invokegIAlus5 == objF) {
                        return objF;
                    }
                    obj6 = obj3;
                    initializeSDK4 = initializeSDK3;
                    if (Result.m150690g(objMo168457invokegIAlus5)) {
                        initializationExceptionOrThrow3 = ResultExtensionsKt.getInitializationExceptionOrThrow(objMo168457invokegIAlus5);
                        this.L$0 = initializeSDK4;
                        this.L$1 = obj6;
                        this.label = 11;
                        if (initializeSDK4.handleInitializationException(initializationExceptionOrThrow3, this) == objF) {
                            return objF;
                        }
                    }
                    InitializeStateComplete initializeStateComplete = initializeSDK4.initializeStateComplete;
                    ResultKt.m150695b(obj6);
                    InitializeStateComplete.Params params7 = new InitializeStateComplete.Params((Configuration) obj6);
                    this.L$0 = null;
                    this.L$1 = null;
                    this.label = 12;
                    objMo168457invokegIAlus6 = initializeStateComplete.mo168457invokegIAlus(params7, this);
                    if (objMo168457invokegIAlus6 == objF) {
                        return objF;
                    }
                    ResultKt.m150695b(objMo168457invokegIAlus6);
                    objM150685b = Result.m150685b(Unit.f175455a);
                    if (Result.m150691i(objM150685b)) {
                        objM150685b = Result.m150685b(objM150685b);
                    } else {
                        thM150688e = Result.m150688e(objM150685b);
                        if (thM150688e != null) {
                            objM150685b = Result.m150685b(ResultKt.m150694a(thM150688e));
                        }
                    }
                    return Result.m150684a(objM150685b);
                case 1:
                    initializeSDK = (InitializeSDK) this.L$1;
                    CoroutineScope coroutineScope4 = (CoroutineScope) this.L$0;
                    ResultKt.m150695b(obj);
                    value = ((Result) obj).getValue();
                    coroutineScope = coroutineScope4;
                    initializeSDK2 = initializeSDK;
                    thM150688e2 = Result.m150688e(value);
                    if (thM150688e2 != null) {
                        DeviceLog.debug("Unity Ads Init: Could not load config file from local storage: " + thM150688e2.getMessage());
                    }
                    configuration = new Configuration();
                    if (Result.m150690g(value)) {
                        value = configuration;
                    }
                    configuration2 = (Configuration) value;
                    InitializeStateReset initializeStateReset2 = initializeSDK2.initializeStateReset;
                    InitializeStateReset.Params params8 = new InitializeStateReset.Params(configuration2);
                    this.L$0 = coroutineScope;
                    this.L$1 = initializeSDK2;
                    this.L$2 = configuration2;
                    this.label = 2;
                    objMo168457invokegIAlus = initializeStateReset2.mo168457invokegIAlus(params8, this);
                    if (objMo168457invokegIAlus == objF) {
                        return objF;
                    }
                    if (Result.m150690g(objMo168457invokegIAlus)) {
                        errorState = ErrorState.ResetWebApp;
                        thM150688e3 = Result.m150688e(objMo168457invokegIAlus);
                        this.L$0 = objMo168457invokegIAlus;
                        this.L$1 = null;
                        this.L$2 = null;
                        this.label = 3;
                        if (initializeSDK2.m168461executeErrorStateBWLJW6A(errorState, thM150688e3, configuration2, this) == objF) {
                            return objF;
                        }
                        obj2 = objMo168457invokegIAlus;
                        thM150688e4 = Result.m150688e(obj2);
                        if (thM150688e4 == null) {
                            throw new Exception(ErrorState.ResetWebApp.toString());
                        }
                        throw thM150688e4;
                    }
                    InitializeStateConfig initializeStateConfig2 = initializeSDK2.initializeStateConfig;
                    InitializeStateConfig.Params params9 = new InitializeStateConfig.Params(configuration2);
                    this.L$0 = coroutineScope;
                    this.L$1 = initializeSDK2;
                    this.L$2 = configuration2;
                    this.label = 4;
                    objMo168457invokegIAlus2 = initializeStateConfig2.mo168457invokegIAlus(params9, this);
                    if (objMo168457invokegIAlus2 == objF) {
                        return objF;
                    }
                    coroutineScope2 = coroutineScope;
                    initializeSDK3 = initializeSDK2;
                    obj3 = objMo168457invokegIAlus2;
                    if (Result.m150690g(obj3)) {
                        initializationExceptionOrThrow = ResultExtensionsKt.getInitializationExceptionOrThrow(obj3);
                        this.L$0 = coroutineScope2;
                        this.L$1 = initializeSDK3;
                        this.L$2 = obj3;
                        this.L$3 = configuration2;
                        this.label = 5;
                        if (initializeSDK3.handleInitializationException(initializationExceptionOrThrow, this) == objF) {
                            return objF;
                        }
                    }
                    InitializeStateLoadCache initializeStateLoadCache2 = initializeSDK3.initializeStateLoadCache;
                    ResultKt.m150695b(obj3);
                    InitializeStateLoadCache.Params params10 = new InitializeStateLoadCache.Params((Configuration) obj3);
                    this.L$0 = coroutineScope2;
                    this.L$1 = initializeSDK3;
                    this.L$2 = obj3;
                    this.L$3 = configuration2;
                    this.label = 6;
                    objMo168457invokegIAlus3 = initializeStateLoadCache2.mo168457invokegIAlus(params10, this);
                    if (objMo168457invokegIAlus3 == objF) {
                        return objF;
                    }
                    if (Result.m150690g(objMo168457invokegIAlus3)) {
                        errorState2 = ErrorState.LoadCache;
                        thM150688e5 = Result.m150688e(objMo168457invokegIAlus3);
                        this.L$0 = objMo168457invokegIAlus3;
                        this.L$1 = null;
                        this.L$2 = null;
                        this.L$3 = null;
                        this.label = 7;
                        if (initializeSDK3.m168461executeErrorStateBWLJW6A(errorState2, thM150688e5, configuration2, this) == objF) {
                            return objF;
                        }
                        obj4 = objMo168457invokegIAlus3;
                        thM150688e6 = Result.m150688e(obj4);
                        if (thM150688e6 == null) {
                            throw new Exception(ErrorState.LoadCache.toString());
                        }
                        throw thM150688e6;
                    }
                    ResultKt.m150695b(objMo168457invokegIAlus3);
                    loadCacheResult = (InitializeStateLoadCache.LoadCacheResult) objMo168457invokegIAlus3;
                    if (!loadCacheResult.getHasHashMismatch()) {
                        if (configuration2.getExperiments().isWebViewAsyncDownloadEnabled()) {
                        }
                        InitializeStateLoadWeb initializeStateLoadWeb2 = initializeSDK3.initializeStateLoadWeb;
                        ResultKt.m150695b(obj3);
                        InitializeStateLoadWeb.Params params11 = new InitializeStateLoadWeb.Params((Configuration) obj3);
                        this.L$0 = initializeSDK3;
                        this.L$1 = obj3;
                        this.L$2 = null;
                        this.L$3 = null;
                        this.label = 8;
                        objMo168457invokegIAlus4 = initializeStateLoadWeb2.mo168457invokegIAlus(params11, this);
                        if (objMo168457invokegIAlus4 == objF) {
                            return objF;
                        }
                        obj5 = objMo168457invokegIAlus4;
                        if (Result.m150690g(obj5)) {
                            initializationExceptionOrThrow2 = ResultExtensionsKt.getInitializationExceptionOrThrow(obj5);
                            this.L$0 = initializeSDK3;
                            this.L$1 = obj3;
                            this.L$2 = obj5;
                            this.label = 9;
                            if (initializeSDK3.handleInitializationException(initializationExceptionOrThrow2, this) == objF) {
                                return objF;
                            }
                        }
                        ResultKt.m150695b(obj5);
                        webViewData = ((InitializeStateLoadWeb.LoadWebResult) obj5).getWebViewDataString();
                        break;
                    } else {
                        webViewData = loadCacheResult.getWebViewData();
                        if (webViewData == null) {
                            throw new IllegalStateException("WebView is missing.");
                        }
                    }
                    InitializeStateCreate initializeStateCreate2 = initializeSDK3.initializeStateCreate;
                    ResultKt.m150695b(obj3);
                    InitializeStateCreate.Params params12 = new InitializeStateCreate.Params((Configuration) obj3, webViewData);
                    this.L$0 = initializeSDK3;
                    this.L$1 = obj3;
                    this.L$2 = null;
                    this.L$3 = null;
                    this.label = 10;
                    objMo168457invokegIAlus5 = initializeStateCreate2.mo168457invokegIAlus(params12, this);
                    if (objMo168457invokegIAlus5 == objF) {
                        return objF;
                    }
                    obj6 = obj3;
                    initializeSDK4 = initializeSDK3;
                    if (Result.m150690g(objMo168457invokegIAlus5)) {
                        initializationExceptionOrThrow3 = ResultExtensionsKt.getInitializationExceptionOrThrow(objMo168457invokegIAlus5);
                        this.L$0 = initializeSDK4;
                        this.L$1 = obj6;
                        this.label = 11;
                        if (initializeSDK4.handleInitializationException(initializationExceptionOrThrow3, this) == objF) {
                            return objF;
                        }
                    }
                    InitializeStateComplete initializeStateComplete2 = initializeSDK4.initializeStateComplete;
                    ResultKt.m150695b(obj6);
                    InitializeStateComplete.Params params13 = new InitializeStateComplete.Params((Configuration) obj6);
                    this.L$0 = null;
                    this.L$1 = null;
                    this.label = 12;
                    objMo168457invokegIAlus6 = initializeStateComplete2.mo168457invokegIAlus(params13, this);
                    if (objMo168457invokegIAlus6 == objF) {
                        return objF;
                    }
                    ResultKt.m150695b(objMo168457invokegIAlus6);
                    objM150685b = Result.m150685b(Unit.f175455a);
                    if (Result.m150691i(objM150685b)) {
                        objM150685b = Result.m150685b(objM150685b);
                    } else {
                        thM150688e = Result.m150688e(objM150685b);
                        if (thM150688e != null) {
                            objM150685b = Result.m150685b(ResultKt.m150694a(thM150688e));
                        }
                    }
                    return Result.m150684a(objM150685b);
                case 2:
                    configuration2 = (Configuration) this.L$2;
                    initializeSDK2 = (InitializeSDK) this.L$1;
                    coroutineScope = (CoroutineScope) this.L$0;
                    ResultKt.m150695b(obj);
                    objMo168457invokegIAlus = ((Result) obj).getValue();
                    if (Result.m150690g(objMo168457invokegIAlus)) {
                        errorState = ErrorState.ResetWebApp;
                        thM150688e3 = Result.m150688e(objMo168457invokegIAlus);
                        this.L$0 = objMo168457invokegIAlus;
                        this.L$1 = null;
                        this.L$2 = null;
                        this.label = 3;
                        if (initializeSDK2.m168461executeErrorStateBWLJW6A(errorState, thM150688e3, configuration2, this) == objF) {
                            return objF;
                        }
                        obj2 = objMo168457invokegIAlus;
                        thM150688e4 = Result.m150688e(obj2);
                        if (thM150688e4 == null) {
                            throw new Exception(ErrorState.ResetWebApp.toString());
                        }
                        throw thM150688e4;
                    }
                    InitializeStateConfig initializeStateConfig3 = initializeSDK2.initializeStateConfig;
                    InitializeStateConfig.Params params14 = new InitializeStateConfig.Params(configuration2);
                    this.L$0 = coroutineScope;
                    this.L$1 = initializeSDK2;
                    this.L$2 = configuration2;
                    this.label = 4;
                    objMo168457invokegIAlus2 = initializeStateConfig3.mo168457invokegIAlus(params14, this);
                    if (objMo168457invokegIAlus2 == objF) {
                        return objF;
                    }
                    coroutineScope2 = coroutineScope;
                    initializeSDK3 = initializeSDK2;
                    obj3 = objMo168457invokegIAlus2;
                    if (Result.m150690g(obj3)) {
                        initializationExceptionOrThrow = ResultExtensionsKt.getInitializationExceptionOrThrow(obj3);
                        this.L$0 = coroutineScope2;
                        this.L$1 = initializeSDK3;
                        this.L$2 = obj3;
                        this.L$3 = configuration2;
                        this.label = 5;
                        if (initializeSDK3.handleInitializationException(initializationExceptionOrThrow, this) == objF) {
                            return objF;
                        }
                    }
                    InitializeStateLoadCache initializeStateLoadCache3 = initializeSDK3.initializeStateLoadCache;
                    ResultKt.m150695b(obj3);
                    InitializeStateLoadCache.Params params15 = new InitializeStateLoadCache.Params((Configuration) obj3);
                    this.L$0 = coroutineScope2;
                    this.L$1 = initializeSDK3;
                    this.L$2 = obj3;
                    this.L$3 = configuration2;
                    this.label = 6;
                    objMo168457invokegIAlus3 = initializeStateLoadCache3.mo168457invokegIAlus(params15, this);
                    if (objMo168457invokegIAlus3 == objF) {
                        return objF;
                    }
                    if (Result.m150690g(objMo168457invokegIAlus3)) {
                        errorState2 = ErrorState.LoadCache;
                        thM150688e5 = Result.m150688e(objMo168457invokegIAlus3);
                        this.L$0 = objMo168457invokegIAlus3;
                        this.L$1 = null;
                        this.L$2 = null;
                        this.L$3 = null;
                        this.label = 7;
                        if (initializeSDK3.m168461executeErrorStateBWLJW6A(errorState2, thM150688e5, configuration2, this) == objF) {
                            return objF;
                        }
                        obj4 = objMo168457invokegIAlus3;
                        thM150688e6 = Result.m150688e(obj4);
                        if (thM150688e6 == null) {
                            throw new Exception(ErrorState.LoadCache.toString());
                        }
                        throw thM150688e6;
                    }
                    ResultKt.m150695b(objMo168457invokegIAlus3);
                    loadCacheResult = (InitializeStateLoadCache.LoadCacheResult) objMo168457invokegIAlus3;
                    if (!loadCacheResult.getHasHashMismatch()) {
                        if (configuration2.getExperiments().isWebViewAsyncDownloadEnabled()) {
                        }
                        InitializeStateLoadWeb initializeStateLoadWeb3 = initializeSDK3.initializeStateLoadWeb;
                        ResultKt.m150695b(obj3);
                        InitializeStateLoadWeb.Params params16 = new InitializeStateLoadWeb.Params((Configuration) obj3);
                        this.L$0 = initializeSDK3;
                        this.L$1 = obj3;
                        this.L$2 = null;
                        this.L$3 = null;
                        this.label = 8;
                        objMo168457invokegIAlus4 = initializeStateLoadWeb3.mo168457invokegIAlus(params16, this);
                        if (objMo168457invokegIAlus4 == objF) {
                            return objF;
                        }
                        obj5 = objMo168457invokegIAlus4;
                        if (Result.m150690g(obj5)) {
                            initializationExceptionOrThrow2 = ResultExtensionsKt.getInitializationExceptionOrThrow(obj5);
                            this.L$0 = initializeSDK3;
                            this.L$1 = obj3;
                            this.L$2 = obj5;
                            this.label = 9;
                            if (initializeSDK3.handleInitializationException(initializationExceptionOrThrow2, this) == objF) {
                                return objF;
                            }
                        }
                        ResultKt.m150695b(obj5);
                        webViewData = ((InitializeStateLoadWeb.LoadWebResult) obj5).getWebViewDataString();
                        break;
                    } else {
                        webViewData = loadCacheResult.getWebViewData();
                        if (webViewData == null) {
                            throw new IllegalStateException("WebView is missing.");
                        }
                    }
                    InitializeStateCreate initializeStateCreate3 = initializeSDK3.initializeStateCreate;
                    ResultKt.m150695b(obj3);
                    InitializeStateCreate.Params params17 = new InitializeStateCreate.Params((Configuration) obj3, webViewData);
                    this.L$0 = initializeSDK3;
                    this.L$1 = obj3;
                    this.L$2 = null;
                    this.L$3 = null;
                    this.label = 10;
                    objMo168457invokegIAlus5 = initializeStateCreate3.mo168457invokegIAlus(params17, this);
                    if (objMo168457invokegIAlus5 == objF) {
                        return objF;
                    }
                    obj6 = obj3;
                    initializeSDK4 = initializeSDK3;
                    if (Result.m150690g(objMo168457invokegIAlus5)) {
                        initializationExceptionOrThrow3 = ResultExtensionsKt.getInitializationExceptionOrThrow(objMo168457invokegIAlus5);
                        this.L$0 = initializeSDK4;
                        this.L$1 = obj6;
                        this.label = 11;
                        if (initializeSDK4.handleInitializationException(initializationExceptionOrThrow3, this) == objF) {
                            return objF;
                        }
                    }
                    InitializeStateComplete initializeStateComplete3 = initializeSDK4.initializeStateComplete;
                    ResultKt.m150695b(obj6);
                    InitializeStateComplete.Params params18 = new InitializeStateComplete.Params((Configuration) obj6);
                    this.L$0 = null;
                    this.L$1 = null;
                    this.label = 12;
                    objMo168457invokegIAlus6 = initializeStateComplete3.mo168457invokegIAlus(params18, this);
                    if (objMo168457invokegIAlus6 == objF) {
                        return objF;
                    }
                    ResultKt.m150695b(objMo168457invokegIAlus6);
                    objM150685b = Result.m150685b(Unit.f175455a);
                    if (Result.m150691i(objM150685b)) {
                        objM150685b = Result.m150685b(objM150685b);
                    } else {
                        thM150688e = Result.m150688e(objM150685b);
                        if (thM150688e != null) {
                            objM150685b = Result.m150685b(ResultKt.m150694a(thM150688e));
                        }
                    }
                    return Result.m150684a(objM150685b);
                case 3:
                    obj2 = this.L$0;
                    ResultKt.m150695b(obj);
                    ((Result) obj).getValue();
                    thM150688e4 = Result.m150688e(obj2);
                    if (thM150688e4 == null) {
                        throw new Exception(ErrorState.ResetWebApp.toString());
                    }
                    throw thM150688e4;
                case 4:
                    configuration2 = (Configuration) this.L$2;
                    initializeSDK2 = (InitializeSDK) this.L$1;
                    coroutineScope = (CoroutineScope) this.L$0;
                    ResultKt.m150695b(obj);
                    objMo168457invokegIAlus2 = ((Result) obj).getValue();
                    coroutineScope2 = coroutineScope;
                    initializeSDK3 = initializeSDK2;
                    obj3 = objMo168457invokegIAlus2;
                    if (Result.m150690g(obj3)) {
                        initializationExceptionOrThrow = ResultExtensionsKt.getInitializationExceptionOrThrow(obj3);
                        this.L$0 = coroutineScope2;
                        this.L$1 = initializeSDK3;
                        this.L$2 = obj3;
                        this.L$3 = configuration2;
                        this.label = 5;
                        if (initializeSDK3.handleInitializationException(initializationExceptionOrThrow, this) == objF) {
                            return objF;
                        }
                    }
                    InitializeStateLoadCache initializeStateLoadCache4 = initializeSDK3.initializeStateLoadCache;
                    ResultKt.m150695b(obj3);
                    InitializeStateLoadCache.Params params19 = new InitializeStateLoadCache.Params((Configuration) obj3);
                    this.L$0 = coroutineScope2;
                    this.L$1 = initializeSDK3;
                    this.L$2 = obj3;
                    this.L$3 = configuration2;
                    this.label = 6;
                    objMo168457invokegIAlus3 = initializeStateLoadCache4.mo168457invokegIAlus(params19, this);
                    if (objMo168457invokegIAlus3 == objF) {
                        return objF;
                    }
                    if (Result.m150690g(objMo168457invokegIAlus3)) {
                        errorState2 = ErrorState.LoadCache;
                        thM150688e5 = Result.m150688e(objMo168457invokegIAlus3);
                        this.L$0 = objMo168457invokegIAlus3;
                        this.L$1 = null;
                        this.L$2 = null;
                        this.L$3 = null;
                        this.label = 7;
                        if (initializeSDK3.m168461executeErrorStateBWLJW6A(errorState2, thM150688e5, configuration2, this) == objF) {
                            return objF;
                        }
                        obj4 = objMo168457invokegIAlus3;
                        thM150688e6 = Result.m150688e(obj4);
                        if (thM150688e6 == null) {
                            throw new Exception(ErrorState.LoadCache.toString());
                        }
                        throw thM150688e6;
                    }
                    ResultKt.m150695b(objMo168457invokegIAlus3);
                    loadCacheResult = (InitializeStateLoadCache.LoadCacheResult) objMo168457invokegIAlus3;
                    if (!loadCacheResult.getHasHashMismatch()) {
                        if (configuration2.getExperiments().isWebViewAsyncDownloadEnabled()) {
                        }
                        InitializeStateLoadWeb initializeStateLoadWeb4 = initializeSDK3.initializeStateLoadWeb;
                        ResultKt.m150695b(obj3);
                        InitializeStateLoadWeb.Params params110 = new InitializeStateLoadWeb.Params((Configuration) obj3);
                        this.L$0 = initializeSDK3;
                        this.L$1 = obj3;
                        this.L$2 = null;
                        this.L$3 = null;
                        this.label = 8;
                        objMo168457invokegIAlus4 = initializeStateLoadWeb4.mo168457invokegIAlus(params110, this);
                        if (objMo168457invokegIAlus4 == objF) {
                            return objF;
                        }
                        obj5 = objMo168457invokegIAlus4;
                        if (Result.m150690g(obj5)) {
                            initializationExceptionOrThrow2 = ResultExtensionsKt.getInitializationExceptionOrThrow(obj5);
                            this.L$0 = initializeSDK3;
                            this.L$1 = obj3;
                            this.L$2 = obj5;
                            this.label = 9;
                            if (initializeSDK3.handleInitializationException(initializationExceptionOrThrow2, this) == objF) {
                                return objF;
                            }
                        }
                        ResultKt.m150695b(obj5);
                        webViewData = ((InitializeStateLoadWeb.LoadWebResult) obj5).getWebViewDataString();
                        break;
                    } else {
                        webViewData = loadCacheResult.getWebViewData();
                        if (webViewData == null) {
                            throw new IllegalStateException("WebView is missing.");
                        }
                    }
                    InitializeStateCreate initializeStateCreate4 = initializeSDK3.initializeStateCreate;
                    ResultKt.m150695b(obj3);
                    InitializeStateCreate.Params params111 = new InitializeStateCreate.Params((Configuration) obj3, webViewData);
                    this.L$0 = initializeSDK3;
                    this.L$1 = obj3;
                    this.L$2 = null;
                    this.L$3 = null;
                    this.label = 10;
                    objMo168457invokegIAlus5 = initializeStateCreate4.mo168457invokegIAlus(params111, this);
                    if (objMo168457invokegIAlus5 == objF) {
                        return objF;
                    }
                    obj6 = obj3;
                    initializeSDK4 = initializeSDK3;
                    if (Result.m150690g(objMo168457invokegIAlus5)) {
                        initializationExceptionOrThrow3 = ResultExtensionsKt.getInitializationExceptionOrThrow(objMo168457invokegIAlus5);
                        this.L$0 = initializeSDK4;
                        this.L$1 = obj6;
                        this.label = 11;
                        if (initializeSDK4.handleInitializationException(initializationExceptionOrThrow3, this) == objF) {
                            return objF;
                        }
                    }
                    InitializeStateComplete initializeStateComplete4 = initializeSDK4.initializeStateComplete;
                    ResultKt.m150695b(obj6);
                    InitializeStateComplete.Params params112 = new InitializeStateComplete.Params((Configuration) obj6);
                    this.L$0 = null;
                    this.L$1 = null;
                    this.label = 12;
                    objMo168457invokegIAlus6 = initializeStateComplete4.mo168457invokegIAlus(params112, this);
                    if (objMo168457invokegIAlus6 == objF) {
                        return objF;
                    }
                    ResultKt.m150695b(objMo168457invokegIAlus6);
                    objM150685b = Result.m150685b(Unit.f175455a);
                    if (Result.m150691i(objM150685b)) {
                        objM150685b = Result.m150685b(objM150685b);
                    } else {
                        thM150688e = Result.m150688e(objM150685b);
                        if (thM150688e != null) {
                            objM150685b = Result.m150685b(ResultKt.m150694a(thM150688e));
                        }
                    }
                    return Result.m150684a(objM150685b);
                case 5:
                    configuration2 = (Configuration) this.L$3;
                    obj3 = this.L$2;
                    initializeSDK3 = (InitializeSDK) this.L$1;
                    coroutineScope2 = (CoroutineScope) this.L$0;
                    ResultKt.m150695b(obj);
                    InitializeStateLoadCache initializeStateLoadCache5 = initializeSDK3.initializeStateLoadCache;
                    ResultKt.m150695b(obj3);
                    InitializeStateLoadCache.Params params113 = new InitializeStateLoadCache.Params((Configuration) obj3);
                    this.L$0 = coroutineScope2;
                    this.L$1 = initializeSDK3;
                    this.L$2 = obj3;
                    this.L$3 = configuration2;
                    this.label = 6;
                    objMo168457invokegIAlus3 = initializeStateLoadCache5.mo168457invokegIAlus(params113, this);
                    if (objMo168457invokegIAlus3 == objF) {
                        return objF;
                    }
                    if (Result.m150690g(objMo168457invokegIAlus3)) {
                        errorState2 = ErrorState.LoadCache;
                        thM150688e5 = Result.m150688e(objMo168457invokegIAlus3);
                        this.L$0 = objMo168457invokegIAlus3;
                        this.L$1 = null;
                        this.L$2 = null;
                        this.L$3 = null;
                        this.label = 7;
                        if (initializeSDK3.m168461executeErrorStateBWLJW6A(errorState2, thM150688e5, configuration2, this) == objF) {
                            return objF;
                        }
                        obj4 = objMo168457invokegIAlus3;
                        thM150688e6 = Result.m150688e(obj4);
                        if (thM150688e6 == null) {
                            throw new Exception(ErrorState.LoadCache.toString());
                        }
                        throw thM150688e6;
                    }
                    ResultKt.m150695b(objMo168457invokegIAlus3);
                    loadCacheResult = (InitializeStateLoadCache.LoadCacheResult) objMo168457invokegIAlus3;
                    if (!loadCacheResult.getHasHashMismatch()) {
                        if (configuration2.getExperiments().isWebViewAsyncDownloadEnabled()) {
                        }
                        InitializeStateLoadWeb initializeStateLoadWeb5 = initializeSDK3.initializeStateLoadWeb;
                        ResultKt.m150695b(obj3);
                        InitializeStateLoadWeb.Params params114 = new InitializeStateLoadWeb.Params((Configuration) obj3);
                        this.L$0 = initializeSDK3;
                        this.L$1 = obj3;
                        this.L$2 = null;
                        this.L$3 = null;
                        this.label = 8;
                        objMo168457invokegIAlus4 = initializeStateLoadWeb5.mo168457invokegIAlus(params114, this);
                        if (objMo168457invokegIAlus4 == objF) {
                            return objF;
                        }
                        obj5 = objMo168457invokegIAlus4;
                        if (Result.m150690g(obj5)) {
                            initializationExceptionOrThrow2 = ResultExtensionsKt.getInitializationExceptionOrThrow(obj5);
                            this.L$0 = initializeSDK3;
                            this.L$1 = obj3;
                            this.L$2 = obj5;
                            this.label = 9;
                            if (initializeSDK3.handleInitializationException(initializationExceptionOrThrow2, this) == objF) {
                                return objF;
                            }
                        }
                        ResultKt.m150695b(obj5);
                        webViewData = ((InitializeStateLoadWeb.LoadWebResult) obj5).getWebViewDataString();
                        break;
                    } else {
                        webViewData = loadCacheResult.getWebViewData();
                        if (webViewData == null) {
                            throw new IllegalStateException("WebView is missing.");
                        }
                    }
                    InitializeStateCreate initializeStateCreate5 = initializeSDK3.initializeStateCreate;
                    ResultKt.m150695b(obj3);
                    InitializeStateCreate.Params params115 = new InitializeStateCreate.Params((Configuration) obj3, webViewData);
                    this.L$0 = initializeSDK3;
                    this.L$1 = obj3;
                    this.L$2 = null;
                    this.L$3 = null;
                    this.label = 10;
                    objMo168457invokegIAlus5 = initializeStateCreate5.mo168457invokegIAlus(params115, this);
                    if (objMo168457invokegIAlus5 == objF) {
                        return objF;
                    }
                    obj6 = obj3;
                    initializeSDK4 = initializeSDK3;
                    if (Result.m150690g(objMo168457invokegIAlus5)) {
                        initializationExceptionOrThrow3 = ResultExtensionsKt.getInitializationExceptionOrThrow(objMo168457invokegIAlus5);
                        this.L$0 = initializeSDK4;
                        this.L$1 = obj6;
                        this.label = 11;
                        if (initializeSDK4.handleInitializationException(initializationExceptionOrThrow3, this) == objF) {
                            return objF;
                        }
                    }
                    InitializeStateComplete initializeStateComplete5 = initializeSDK4.initializeStateComplete;
                    ResultKt.m150695b(obj6);
                    InitializeStateComplete.Params params116 = new InitializeStateComplete.Params((Configuration) obj6);
                    this.L$0 = null;
                    this.L$1 = null;
                    this.label = 12;
                    objMo168457invokegIAlus6 = initializeStateComplete5.mo168457invokegIAlus(params116, this);
                    if (objMo168457invokegIAlus6 == objF) {
                        return objF;
                    }
                    ResultKt.m150695b(objMo168457invokegIAlus6);
                    objM150685b = Result.m150685b(Unit.f175455a);
                    if (Result.m150691i(objM150685b)) {
                        objM150685b = Result.m150685b(objM150685b);
                    } else {
                        thM150688e = Result.m150688e(objM150685b);
                        if (thM150688e != null) {
                            objM150685b = Result.m150685b(ResultKt.m150694a(thM150688e));
                        }
                    }
                    return Result.m150684a(objM150685b);
                case 6:
                    configuration2 = (Configuration) this.L$3;
                    obj3 = this.L$2;
                    initializeSDK3 = (InitializeSDK) this.L$1;
                    coroutineScope2 = (CoroutineScope) this.L$0;
                    ResultKt.m150695b(obj);
                    objMo168457invokegIAlus3 = ((Result) obj).getValue();
                    if (Result.m150690g(objMo168457invokegIAlus3)) {
                        errorState2 = ErrorState.LoadCache;
                        thM150688e5 = Result.m150688e(objMo168457invokegIAlus3);
                        this.L$0 = objMo168457invokegIAlus3;
                        this.L$1 = null;
                        this.L$2 = null;
                        this.L$3 = null;
                        this.label = 7;
                        if (initializeSDK3.m168461executeErrorStateBWLJW6A(errorState2, thM150688e5, configuration2, this) == objF) {
                            return objF;
                        }
                        obj4 = objMo168457invokegIAlus3;
                        thM150688e6 = Result.m150688e(obj4);
                        if (thM150688e6 == null) {
                            throw new Exception(ErrorState.LoadCache.toString());
                        }
                        throw thM150688e6;
                    }
                    ResultKt.m150695b(objMo168457invokegIAlus3);
                    loadCacheResult = (InitializeStateLoadCache.LoadCacheResult) objMo168457invokegIAlus3;
                    if (!loadCacheResult.getHasHashMismatch()) {
                        if (configuration2.getExperiments().isWebViewAsyncDownloadEnabled()) {
                        }
                        InitializeStateLoadWeb initializeStateLoadWeb6 = initializeSDK3.initializeStateLoadWeb;
                        ResultKt.m150695b(obj3);
                        InitializeStateLoadWeb.Params params117 = new InitializeStateLoadWeb.Params((Configuration) obj3);
                        this.L$0 = initializeSDK3;
                        this.L$1 = obj3;
                        this.L$2 = null;
                        this.L$3 = null;
                        this.label = 8;
                        objMo168457invokegIAlus4 = initializeStateLoadWeb6.mo168457invokegIAlus(params117, this);
                        if (objMo168457invokegIAlus4 == objF) {
                            return objF;
                        }
                        obj5 = objMo168457invokegIAlus4;
                        if (Result.m150690g(obj5)) {
                            initializationExceptionOrThrow2 = ResultExtensionsKt.getInitializationExceptionOrThrow(obj5);
                            this.L$0 = initializeSDK3;
                            this.L$1 = obj3;
                            this.L$2 = obj5;
                            this.label = 9;
                            if (initializeSDK3.handleInitializationException(initializationExceptionOrThrow2, this) == objF) {
                                return objF;
                            }
                        }
                        ResultKt.m150695b(obj5);
                        webViewData = ((InitializeStateLoadWeb.LoadWebResult) obj5).getWebViewDataString();
                        break;
                    } else {
                        webViewData = loadCacheResult.getWebViewData();
                        if (webViewData == null) {
                            throw new IllegalStateException("WebView is missing.");
                        }
                    }
                    InitializeStateCreate initializeStateCreate6 = initializeSDK3.initializeStateCreate;
                    ResultKt.m150695b(obj3);
                    InitializeStateCreate.Params params118 = new InitializeStateCreate.Params((Configuration) obj3, webViewData);
                    this.L$0 = initializeSDK3;
                    this.L$1 = obj3;
                    this.L$2 = null;
                    this.L$3 = null;
                    this.label = 10;
                    objMo168457invokegIAlus5 = initializeStateCreate6.mo168457invokegIAlus(params118, this);
                    if (objMo168457invokegIAlus5 == objF) {
                        return objF;
                    }
                    obj6 = obj3;
                    initializeSDK4 = initializeSDK3;
                    if (Result.m150690g(objMo168457invokegIAlus5)) {
                        initializationExceptionOrThrow3 = ResultExtensionsKt.getInitializationExceptionOrThrow(objMo168457invokegIAlus5);
                        this.L$0 = initializeSDK4;
                        this.L$1 = obj6;
                        this.label = 11;
                        if (initializeSDK4.handleInitializationException(initializationExceptionOrThrow3, this) == objF) {
                            return objF;
                        }
                    }
                    InitializeStateComplete initializeStateComplete6 = initializeSDK4.initializeStateComplete;
                    ResultKt.m150695b(obj6);
                    InitializeStateComplete.Params params119 = new InitializeStateComplete.Params((Configuration) obj6);
                    this.L$0 = null;
                    this.L$1 = null;
                    this.label = 12;
                    objMo168457invokegIAlus6 = initializeStateComplete6.mo168457invokegIAlus(params119, this);
                    if (objMo168457invokegIAlus6 == objF) {
                        return objF;
                    }
                    ResultKt.m150695b(objMo168457invokegIAlus6);
                    objM150685b = Result.m150685b(Unit.f175455a);
                    if (Result.m150691i(objM150685b)) {
                        objM150685b = Result.m150685b(objM150685b);
                    } else {
                        thM150688e = Result.m150688e(objM150685b);
                        if (thM150688e != null) {
                            objM150685b = Result.m150685b(ResultKt.m150694a(thM150688e));
                        }
                    }
                    return Result.m150684a(objM150685b);
                case 7:
                    obj4 = this.L$0;
                    ResultKt.m150695b(obj);
                    ((Result) obj).getValue();
                    thM150688e6 = Result.m150688e(obj4);
                    if (thM150688e6 == null) {
                        throw new Exception(ErrorState.LoadCache.toString());
                    }
                    throw thM150688e6;
                case 8:
                    Object obj7 = this.L$1;
                    InitializeSDK initializeSDK5 = (InitializeSDK) this.L$0;
                    ResultKt.m150695b(obj);
                    objMo168457invokegIAlus4 = ((Result) obj).getValue();
                    initializeSDK3 = initializeSDK5;
                    obj3 = obj7;
                    obj5 = objMo168457invokegIAlus4;
                    if (Result.m150690g(obj5)) {
                        initializationExceptionOrThrow2 = ResultExtensionsKt.getInitializationExceptionOrThrow(obj5);
                        this.L$0 = initializeSDK3;
                        this.L$1 = obj3;
                        this.L$2 = obj5;
                        this.label = 9;
                        if (initializeSDK3.handleInitializationException(initializationExceptionOrThrow2, this) == objF) {
                            return objF;
                        }
                    }
                    ResultKt.m150695b(obj5);
                    webViewData = ((InitializeStateLoadWeb.LoadWebResult) obj5).getWebViewDataString();
                    InitializeStateCreate initializeStateCreate7 = initializeSDK3.initializeStateCreate;
                    ResultKt.m150695b(obj3);
                    InitializeStateCreate.Params params1110 = new InitializeStateCreate.Params((Configuration) obj3, webViewData);
                    this.L$0 = initializeSDK3;
                    this.L$1 = obj3;
                    this.L$2 = null;
                    this.L$3 = null;
                    this.label = 10;
                    objMo168457invokegIAlus5 = initializeStateCreate7.mo168457invokegIAlus(params1110, this);
                    if (objMo168457invokegIAlus5 == objF) {
                        return objF;
                    }
                    obj6 = obj3;
                    initializeSDK4 = initializeSDK3;
                    if (Result.m150690g(objMo168457invokegIAlus5)) {
                        initializationExceptionOrThrow3 = ResultExtensionsKt.getInitializationExceptionOrThrow(objMo168457invokegIAlus5);
                        this.L$0 = initializeSDK4;
                        this.L$1 = obj6;
                        this.label = 11;
                        if (initializeSDK4.handleInitializationException(initializationExceptionOrThrow3, this) == objF) {
                            return objF;
                        }
                    }
                    InitializeStateComplete initializeStateComplete7 = initializeSDK4.initializeStateComplete;
                    ResultKt.m150695b(obj6);
                    InitializeStateComplete.Params params1111 = new InitializeStateComplete.Params((Configuration) obj6);
                    this.L$0 = null;
                    this.L$1 = null;
                    this.label = 12;
                    objMo168457invokegIAlus6 = initializeStateComplete7.mo168457invokegIAlus(params1111, this);
                    if (objMo168457invokegIAlus6 == objF) {
                        return objF;
                    }
                    ResultKt.m150695b(objMo168457invokegIAlus6);
                    objM150685b = Result.m150685b(Unit.f175455a);
                    if (Result.m150691i(objM150685b)) {
                        objM150685b = Result.m150685b(objM150685b);
                    } else {
                        thM150688e = Result.m150688e(objM150685b);
                        if (thM150688e != null) {
                            objM150685b = Result.m150685b(ResultKt.m150694a(thM150688e));
                        }
                    }
                    return Result.m150684a(objM150685b);
                case 9:
                    obj5 = this.L$2;
                    obj3 = this.L$1;
                    initializeSDK3 = (InitializeSDK) this.L$0;
                    ResultKt.m150695b(obj);
                    ResultKt.m150695b(obj5);
                    webViewData = ((InitializeStateLoadWeb.LoadWebResult) obj5).getWebViewDataString();
                    InitializeStateCreate initializeStateCreate8 = initializeSDK3.initializeStateCreate;
                    ResultKt.m150695b(obj3);
                    InitializeStateCreate.Params params1112 = new InitializeStateCreate.Params((Configuration) obj3, webViewData);
                    this.L$0 = initializeSDK3;
                    this.L$1 = obj3;
                    this.L$2 = null;
                    this.L$3 = null;
                    this.label = 10;
                    objMo168457invokegIAlus5 = initializeStateCreate8.mo168457invokegIAlus(params1112, this);
                    if (objMo168457invokegIAlus5 == objF) {
                        return objF;
                    }
                    obj6 = obj3;
                    initializeSDK4 = initializeSDK3;
                    if (Result.m150690g(objMo168457invokegIAlus5)) {
                        initializationExceptionOrThrow3 = ResultExtensionsKt.getInitializationExceptionOrThrow(objMo168457invokegIAlus5);
                        this.L$0 = initializeSDK4;
                        this.L$1 = obj6;
                        this.label = 11;
                        if (initializeSDK4.handleInitializationException(initializationExceptionOrThrow3, this) == objF) {
                            return objF;
                        }
                    }
                    InitializeStateComplete initializeStateComplete8 = initializeSDK4.initializeStateComplete;
                    ResultKt.m150695b(obj6);
                    InitializeStateComplete.Params params1113 = new InitializeStateComplete.Params((Configuration) obj6);
                    this.L$0 = null;
                    this.L$1 = null;
                    this.label = 12;
                    objMo168457invokegIAlus6 = initializeStateComplete8.mo168457invokegIAlus(params1113, this);
                    if (objMo168457invokegIAlus6 == objF) {
                        return objF;
                    }
                    ResultKt.m150695b(objMo168457invokegIAlus6);
                    objM150685b = Result.m150685b(Unit.f175455a);
                    if (Result.m150691i(objM150685b)) {
                        objM150685b = Result.m150685b(objM150685b);
                    } else {
                        thM150688e = Result.m150688e(objM150685b);
                        if (thM150688e != null) {
                            objM150685b = Result.m150685b(ResultKt.m150694a(thM150688e));
                        }
                    }
                    return Result.m150684a(objM150685b);
                case 10:
                    obj6 = this.L$1;
                    initializeSDK4 = (InitializeSDK) this.L$0;
                    ResultKt.m150695b(obj);
                    objMo168457invokegIAlus5 = ((Result) obj).getValue();
                    if (Result.m150690g(objMo168457invokegIAlus5)) {
                        initializationExceptionOrThrow3 = ResultExtensionsKt.getInitializationExceptionOrThrow(objMo168457invokegIAlus5);
                        this.L$0 = initializeSDK4;
                        this.L$1 = obj6;
                        this.label = 11;
                        if (initializeSDK4.handleInitializationException(initializationExceptionOrThrow3, this) == objF) {
                            return objF;
                        }
                    }
                    InitializeStateComplete initializeStateComplete9 = initializeSDK4.initializeStateComplete;
                    ResultKt.m150695b(obj6);
                    InitializeStateComplete.Params params1114 = new InitializeStateComplete.Params((Configuration) obj6);
                    this.L$0 = null;
                    this.L$1 = null;
                    this.label = 12;
                    objMo168457invokegIAlus6 = initializeStateComplete9.mo168457invokegIAlus(params1114, this);
                    if (objMo168457invokegIAlus6 == objF) {
                        return objF;
                    }
                    ResultKt.m150695b(objMo168457invokegIAlus6);
                    objM150685b = Result.m150685b(Unit.f175455a);
                    if (Result.m150691i(objM150685b)) {
                        objM150685b = Result.m150685b(objM150685b);
                    } else {
                        thM150688e = Result.m150688e(objM150685b);
                        if (thM150688e != null) {
                            objM150685b = Result.m150685b(ResultKt.m150694a(thM150688e));
                        }
                    }
                    return Result.m150684a(objM150685b);
                case 11:
                    obj6 = this.L$1;
                    initializeSDK4 = (InitializeSDK) this.L$0;
                    ResultKt.m150695b(obj);
                    InitializeStateComplete initializeStateComplete10 = initializeSDK4.initializeStateComplete;
                    ResultKt.m150695b(obj6);
                    InitializeStateComplete.Params params1115 = new InitializeStateComplete.Params((Configuration) obj6);
                    this.L$0 = null;
                    this.L$1 = null;
                    this.label = 12;
                    objMo168457invokegIAlus6 = initializeStateComplete10.mo168457invokegIAlus(params1115, this);
                    if (objMo168457invokegIAlus6 == objF) {
                        return objF;
                    }
                    ResultKt.m150695b(objMo168457invokegIAlus6);
                    objM150685b = Result.m150685b(Unit.f175455a);
                    if (Result.m150691i(objM150685b)) {
                        objM150685b = Result.m150685b(objM150685b);
                    } else {
                        thM150688e = Result.m150688e(objM150685b);
                        if (thM150688e != null) {
                            objM150685b = Result.m150685b(ResultKt.m150694a(thM150688e));
                        }
                    }
                    return Result.m150684a(objM150685b);
                case 12:
                    ResultKt.m150695b(obj);
                    objMo168457invokegIAlus6 = ((Result) obj).getValue();
                    ResultKt.m150695b(objMo168457invokegIAlus6);
                    objM150685b = Result.m150685b(Unit.f175455a);
                    if (Result.m150691i(objM150685b)) {
                        objM150685b = Result.m150685b(objM150685b);
                    } else {
                        thM150688e = Result.m150688e(objM150685b);
                        if (thM150688e != null) {
                            objM150685b = Result.m150685b(ResultKt.m150694a(thM150688e));
                        }
                    }
                    return Result.m150684a(objM150685b);
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        } catch (CancellationException e3) {
            throw e3;
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM150685b = Result.m150685b(ResultKt.m150694a(th));
        }
    }
}
