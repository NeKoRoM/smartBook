package com.kursx.smartbook.settings.reader.fonts;

import androidx.compose.runtime.internal.StabilityInferred;
import com.kursx.smartbook.common.files.DirectoriesManager;
import com.kursx.smartbook.server.api.TranslatorApiProvider;
import com.kursx.smartbook.shared.FirebaseRemoteConfig;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: loaded from: classes7.dex */
@StabilityInferred
@Metadata(m150670d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u000b\b\u0007\u0018\u00002\u00020\u0001B+\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0001\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\r\u001a\u00020\fH\u0096\u0002¢\u0006\u0004\b\r\u0010\u000eR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0010R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u0012R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010\u0014R\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010\u0016¨\u0006\u0017"}, m150671d2 = {"Lcom/kursx/smartbook/settings/reader/fonts/FontsReceiverImpl;", "Lcom/kursx/smartbook/settings/reader/fonts/FontsReceiver;", "Lcom/kursx/smartbook/common/files/DirectoriesManager;", "directoriesManager", "Lkotlinx/coroutines/CoroutineScope;", "scope", "Lcom/kursx/smartbook/shared/FirebaseRemoteConfig;", "remoteConfig", "Lcom/kursx/smartbook/server/api/TranslatorApiProvider;", "translationApiProvider", "<init>", "(Lcom/kursx/smartbook/common/files/DirectoriesManager;Lkotlinx/coroutines/CoroutineScope;Lcom/kursx/smartbook/shared/FirebaseRemoteConfig;Lcom/kursx/smartbook/server/api/TranslatorApiProvider;)V", "", "g", "()V", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Lcom/kursx/smartbook/common/files/DirectoriesManager;", "c", "Lkotlinx/coroutines/CoroutineScope;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "Lcom/kursx/smartbook/shared/FirebaseRemoteConfig;", "f", "Lcom/kursx/smartbook/server/api/TranslatorApiProvider;", "settings_release"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
public final class FontsReceiverImpl implements FontsReceiver {

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private final DirectoriesManager directoriesManager;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private final CoroutineScope scope;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    private final FirebaseRemoteConfig remoteConfig;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    private final TranslatorApiProvider translationApiProvider;

    /* JADX INFO: renamed from: com.kursx.smartbook.settings.reader.fonts.FontsReceiverImpl$invoke$1 */
    /* JADX INFO: loaded from: classes8.dex */
    @Metadata(m150670d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, m150671d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m150672k = 3, m150673mv = {2, 0, 0}, m150675xi = 48)
    @DebugMetadata(m151440c = "com.kursx.smartbook.settings.reader.fonts.FontsReceiverImpl$invoke$1", m151441f = "FontsReceiver.kt", m151442l = {33}, m151443m = "invokeSuspend")
    @SourceDebugExtension
    static final class C155281 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: l */
        Object f116563l;

        /* JADX INFO: renamed from: m */
        Object f116564m;

        /* JADX INFO: renamed from: n */
        Object f116565n;

        /* JADX INFO: renamed from: o */
        Object f116566o;

        /* JADX INFO: renamed from: p */
        int f116567p;

        C155281(Continuation continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return FontsReceiverImpl.this.new C155281(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation continuation) {
            return ((C155281) create(coroutineScope, continuation)).invokeSuspend(Unit.f175455a);
        }

        /* JADX WARN: Code duplicated, block: B:17:0x005c  */
        /* JADX WARN: Code duplicated, block: B:21:0x008e A[RETURN] */
        /* JADX WARN: Code duplicated, block: B:36:0x0076 A[SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:38:? A[LOOP:0: B:15:0x0056->B:38:?, LOOP_END, SYNTHETIC] */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:20:0x008c -> B:22:0x008f). Please report as a decompilation issue!!! */
        /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
            jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
            	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
            	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
            	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
            */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final java.lang.Object invokeSuspend(java.lang.Object r12) {
            /*
                Method dump skipped, instruction units count: 206
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: com.kursx.smartbook.settings.reader.fonts.FontsReceiverImpl.C155281.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    public FontsReceiverImpl(DirectoriesManager directoriesManager, CoroutineScope scope, FirebaseRemoteConfig remoteConfig, TranslatorApiProvider translationApiProvider) {
        Intrinsics.m151744j(directoriesManager, "directoriesManager");
        Intrinsics.m151744j(scope, "scope");
        Intrinsics.m151744j(remoteConfig, "remoteConfig");
        Intrinsics.m151744j(translationApiProvider, "translationApiProvider");
        this.directoriesManager = directoriesManager;
        this.scope = scope;
        this.remoteConfig = remoteConfig;
        this.translationApiProvider = translationApiProvider;
    }

    /* JADX INFO: renamed from: g */
    public void m107716g() {
        BuildersKt__Builders_commonKt.m158294d(this.scope, null, null, new C155281(null), 3, null);
    }

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Object invoke() {
        m107716g();
        return Unit.f175455a;
    }
}
