package com.kursx.smartbook.store;

import com.applovin.impl.sdk.utils.JsonUtils;
import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;
import com.google.protobuf.DescriptorProtos;
import com.kursx.smartbook.prefs.Preferences;
import com.kursx.smartbook.prefs.SBKey;
import com.kursx.smartbook.shared.AnalyticsImpl;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import java.util.HashMap;
import javax.inject.Provider;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: classes13.dex */
@Metadata(m150670d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0007\u0018\u00002\u00020\u0001B'\b\u0007\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nJ+\u0010\u000e\u001a\u001e\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\f0\u000bj\u000e\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\f`\rH\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\u0016\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00110\u0010H\u0096B¢\u0006\u0004\b\u0012\u0010\u0013R\u001a\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010\u0014R\u0014\u0010\u0006\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010\u0015R\u0014\u0010\b\u001a\u00020\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010\u0017¨\u0006\u0018"}, m150671d2 = {"Lcom/kursx/smartbook/store/RefreshPaymentTokensUseCas;", "Lcom/kursx/smartbook/store/RefreshPaymentTokens;", "Ljavax/inject/Provider;", "Lcom/kursx/smartbook/server/api/Api;", "api", "Lcom/kursx/smartbook/prefs/Preferences;", "prefs", "Lcom/kursx/smartbook/shared/AnalyticsImpl;", "analytics", "<init>", "(Ljavax/inject/Provider;Lcom/kursx/smartbook/prefs/Preferences;Lcom/kursx/smartbook/shared/AnalyticsImpl;)V", "Ljava/util/HashMap;", "", "Lkotlin/collections/HashMap;", "c", "()Ljava/util/HashMap;", "Lkotlin/Result;", "", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Ljavax/inject/Provider;", "Lcom/kursx/smartbook/prefs/Preferences;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "Lcom/kursx/smartbook/shared/AnalyticsImpl;", "store_release"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
@SourceDebugExtension
public final class RefreshPaymentTokensUseCas implements RefreshPaymentTokens {

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private final Provider api;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private final Preferences prefs;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    private final AnalyticsImpl analytics;

    /* JADX INFO: renamed from: com.kursx.smartbook.store.RefreshPaymentTokensUseCas$invoke$1 */
    /* JADX INFO: loaded from: classes12.dex */
    @Metadata(m150672k = 3, m150673mv = {2, 0, 0}, m150675xi = 48)
    @DebugMetadata(m151440c = "com.kursx.smartbook.store.RefreshPaymentTokensUseCas", m151441f = "RefreshPaymentTokens.kt", m151442l = {DescriptorProtos.MethodOptions.IDEMPOTENCY_LEVEL_FIELD_NUMBER}, m151443m = "invoke-IoAF18A")
    static final class C157731 extends ContinuationImpl {

        /* JADX INFO: renamed from: l */
        Object f119080l;

        /* JADX INFO: renamed from: m */
        Object f119081m;

        /* JADX INFO: renamed from: n */
        Object f119082n;

        /* JADX INFO: renamed from: o */
        Object f119083o;

        /* JADX INFO: renamed from: p */
        Object f119084p;

        /* JADX INFO: renamed from: q */
        Object f119085q;

        /* JADX INFO: renamed from: r */
        /* synthetic */ Object f119086r;

        /* JADX INFO: renamed from: t */
        int f119088t;

        C157731(Continuation continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.f119086r = obj;
            this.f119088t |= Integer.MIN_VALUE;
            return RefreshPaymentTokensUseCas.this.invoke(this);
        }
    }

    public RefreshPaymentTokensUseCas(Provider api, Preferences prefs, AnalyticsImpl analytics) {
        Intrinsics.m151744j(api, "api");
        Intrinsics.m151744j(prefs, "prefs");
        Intrinsics.m151744j(analytics, "analytics");
        this.api = api;
        this.prefs = prefs;
        this.analytics = analytics;
    }

    /* JADX INFO: renamed from: c */
    private final HashMap m109366c() {
        Object objM87083n = new Gson().m87083n(this.prefs.m104947h(SBKey.YOO_KASSA_TOKENS.f112739c, JsonUtils.EMPTY_JSON), new TypeToken<HashMap<String, String>>() { // from class: com.kursx.smartbook.store.RefreshPaymentTokensUseCas$tokens$type$1
        }.m87432d());
        Intrinsics.m151743i(objM87083n, "fromJson(...)");
        return (HashMap) objM87083n;
    }

    /* JADX WARN: Code duplicated, block: B:23:0x0074 A[Catch: all -> 0x0049, TryCatch #1 {all -> 0x0049, blocks: (B:12:0x0044, B:28:0x00c9, B:30:0x00d9, B:32:0x00e5, B:33:0x00ed, B:34:0x00ef, B:21:0x006e, B:23:0x0074, B:25:0x0098, B:35:0x00f8), top: B:53:0x0044 }] */
    /* JADX WARN: Code duplicated, block: B:27:0x00c8 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:30:0x00d9 A[Catch: all -> 0x0049, TryCatch #1 {all -> 0x0049, blocks: (B:12:0x0044, B:28:0x00c9, B:30:0x00d9, B:32:0x00e5, B:33:0x00ed, B:34:0x00ef, B:21:0x006e, B:23:0x0074, B:25:0x0098, B:35:0x00f8), top: B:53:0x0044 }] */
    /* JADX WARN: Code duplicated, block: B:32:0x00e5 A[Catch: all -> 0x0049, TryCatch #1 {all -> 0x0049, blocks: (B:12:0x0044, B:28:0x00c9, B:30:0x00d9, B:32:0x00e5, B:33:0x00ed, B:34:0x00ef, B:21:0x006e, B:23:0x0074, B:25:0x0098, B:35:0x00f8), top: B:53:0x0044 }] */
    /* JADX WARN: Code duplicated, block: B:56:0x0098 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:58:? A[LOOP:0: B:21:0x006e->B:58:?, LOOP_END, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:7:0x0018  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:26:0x00c6 -> B:28:0x00c9). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    @Override // kotlin.jvm.functions.Function1
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public java.lang.Object invoke(kotlin.coroutines.Continuation r17) {
        /*
            Method dump skipped, instruction units count: 358
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.kursx.smartbook.store.RefreshPaymentTokensUseCas.invoke(kotlin.coroutines.Continuation):java.lang.Object");
    }
}
