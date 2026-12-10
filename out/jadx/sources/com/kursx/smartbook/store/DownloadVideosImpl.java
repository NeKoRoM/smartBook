package com.kursx.smartbook.store;

import com.kursx.smartbook.common.files.DirectoriesManager;
import com.kursx.smartbook.server.api.TranslatorApiProvider;
import com.kursx.smartbook.shared.AnalyticsImpl;
import com.kursx.smartbook.shared.FirebaseRemoteConfig;
import com.kursx.smartbook.shared.QuestionLinksImpl;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: classes8.dex */
@Metadata(m150670d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\f\u0018\u00002\u00020\u0001B1\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000f\u001a\u00020\u000eH\u0096B¢\u0006\u0004\b\u000f\u0010\u0010R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0011R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010\u0013R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010\u0015R\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010\u0017R\u0014\u0010\u000b\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0018\u0010\u0019¨\u0006\u001a"}, m150671d2 = {"Lcom/kursx/smartbook/store/DownloadVideosImpl;", "Lcom/kursx/smartbook/store/DownloadVideos;", "Lcom/kursx/smartbook/server/api/TranslatorApiProvider;", "translatorApiProvider", "Lcom/kursx/smartbook/common/files/DirectoriesManager;", "directoriesManager", "Lcom/kursx/smartbook/shared/FirebaseRemoteConfig;", "remoteConfig", "Lcom/kursx/smartbook/shared/AnalyticsImpl;", "analytics", "Lcom/kursx/smartbook/shared/QuestionLinksImpl;", "questionLinks", "<init>", "(Lcom/kursx/smartbook/server/api/TranslatorApiProvider;Lcom/kursx/smartbook/common/files/DirectoriesManager;Lcom/kursx/smartbook/shared/FirebaseRemoteConfig;Lcom/kursx/smartbook/shared/AnalyticsImpl;Lcom/kursx/smartbook/shared/QuestionLinksImpl;)V", "", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lcom/kursx/smartbook/server/api/TranslatorApiProvider;", "c", "Lcom/kursx/smartbook/common/files/DirectoriesManager;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "Lcom/kursx/smartbook/shared/FirebaseRemoteConfig;", "f", "Lcom/kursx/smartbook/shared/AnalyticsImpl;", "g", "Lcom/kursx/smartbook/shared/QuestionLinksImpl;", "store_release"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
@SourceDebugExtension
public final class DownloadVideosImpl implements DownloadVideos {

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private final TranslatorApiProvider translatorApiProvider;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private final DirectoriesManager directoriesManager;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    private final FirebaseRemoteConfig remoteConfig;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    private final AnalyticsImpl analytics;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    private final QuestionLinksImpl questionLinks;

    /* JADX INFO: renamed from: com.kursx.smartbook.store.DownloadVideosImpl$invoke$1 */
    /* JADX INFO: loaded from: classes3.dex */
    @Metadata(m150672k = 3, m150673mv = {2, 0, 0}, m150675xi = 48)
    @DebugMetadata(m151440c = "com.kursx.smartbook.store.DownloadVideosImpl", m151441f = "DownloadVideos.kt", m151442l = {45}, m151443m = "invoke")
    static final class C157461 extends ContinuationImpl {

        /* JADX INFO: renamed from: l */
        Object f118877l;

        /* JADX INFO: renamed from: m */
        Object f118878m;

        /* JADX INFO: renamed from: n */
        Object f118879n;

        /* JADX INFO: renamed from: o */
        /* synthetic */ Object f118880o;

        /* JADX INFO: renamed from: q */
        int f118882q;

        C157461(Continuation continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.f118880o = obj;
            this.f118882q |= Integer.MIN_VALUE;
            return DownloadVideosImpl.this.invoke(this);
        }
    }

    public DownloadVideosImpl(TranslatorApiProvider translatorApiProvider, DirectoriesManager directoriesManager, FirebaseRemoteConfig remoteConfig, AnalyticsImpl analytics, QuestionLinksImpl questionLinks) {
        Intrinsics.m151744j(translatorApiProvider, "translatorApiProvider");
        Intrinsics.m151744j(directoriesManager, "directoriesManager");
        Intrinsics.m151744j(remoteConfig, "remoteConfig");
        Intrinsics.m151744j(analytics, "analytics");
        Intrinsics.m151744j(questionLinks, "questionLinks");
        this.translatorApiProvider = translatorApiProvider;
        this.directoriesManager = directoriesManager;
        this.remoteConfig = remoteConfig;
        this.analytics = analytics;
        this.questionLinks = questionLinks;
    }

    /* JADX WARN: Code duplicated, block: B:21:0x0067  */
    /* JADX WARN: Code duplicated, block: B:24:0x0076  */
    /* JADX WARN: Code duplicated, block: B:27:0x0080  */
    /* JADX WARN: Code duplicated, block: B:28:0x0084  */
    /* JADX WARN: Code duplicated, block: B:31:0x008e  */
    /* JADX WARN: Code duplicated, block: B:32:0x0092  */
    /* JADX WARN: Code duplicated, block: B:35:0x009b  */
    /* JADX WARN: Code duplicated, block: B:36:0x009e  */
    /* JADX WARN: Code duplicated, block: B:39:0x00a7  */
    /* JADX WARN: Code duplicated, block: B:40:0x00aa  */
    /* JADX WARN: Code duplicated, block: B:43:0x00b3  */
    /* JADX WARN: Code duplicated, block: B:44:0x00b6  */
    /* JADX WARN: Code duplicated, block: B:47:0x00bf  */
    /* JADX WARN: Code duplicated, block: B:48:0x00c2  */
    /* JADX WARN: Code duplicated, block: B:51:0x00cb  */
    /* JADX WARN: Code duplicated, block: B:52:0x00ce  */
    /* JADX WARN: Code duplicated, block: B:55:0x00d7  */
    /* JADX WARN: Code duplicated, block: B:56:0x00da  */
    /* JADX WARN: Code duplicated, block: B:59:0x00e3  */
    /* JADX WARN: Code duplicated, block: B:60:0x00e6  */
    /* JADX WARN: Code duplicated, block: B:62:0x00ee  */
    /* JADX WARN: Code duplicated, block: B:63:0x00f0  */
    /* JADX WARN: Code duplicated, block: B:65:0x00f4  */
    /* JADX WARN: Code duplicated, block: B:66:0x00fb  */
    /* JADX WARN: Code duplicated, block: B:73:0x014a A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    /* JADX WARN: Code duplicated, block: B:81:0x0100 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:83:0x0111 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:85:0x0061 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:88:? A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:89:? A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:90:? A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:91:? A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:92:? A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:93:? A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:94:? A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:95:? A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:96:? A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:97:? A[SYNTHETIC] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:72:0x0148 -> B:74:0x014b). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    @Override // kotlin.jvm.functions.Function1
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public java.lang.Object invoke(kotlin.coroutines.Continuation r13) {
        /*
            Method dump skipped, instruction units count: 404
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.kursx.smartbook.store.DownloadVideosImpl.invoke(kotlin.coroutines.Continuation):java.lang.Object");
    }
}
