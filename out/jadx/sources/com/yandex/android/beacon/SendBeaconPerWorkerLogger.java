package com.yandex.android.beacon;

import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.yandex.div.internal.KLog;
import com.yandex.div.logging.Severity;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: classes14.dex */
@Metadata(m150670d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\bf\u0018\u00002\u00020\u0001:\u0003\r\u000e\u000fJ\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\u0007\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u0007\u0010\u0006J\u001f\u0010\n\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\t\u001a\u00020\bH&¢\u0006\u0004\b\n\u0010\u000bJ\u0017\u0010\f\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\f\u0010\u0006ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\u0010À\u0006\u0001"}, m150671d2 = {"Lcom/yandex/android/beacon/SendBeaconPerWorkerLogger;", "", "", "url", "", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(Ljava/lang/String;)V", "a", "", "exceptionCaught", "c", "(Ljava/lang/String;Z)V", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "Companion", "Logcat", "NoOp", "beacon_release"}, m150672k = 1, m150673mv = {1, 5, 1}, m150675xi = 48)
public interface SendBeaconPerWorkerLogger {

    /* JADX INFO: loaded from: classes6.dex */
    @Metadata(m150670d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0082\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, m150671d2 = {"Lcom/yandex/android/beacon/SendBeaconPerWorkerLogger$Companion;", "", "<init>", "()V", "beacon_release"}, m150672k = 1, m150673mv = {1, 5, 1}, m150675xi = 48)
    public static final class Companion {

        /* JADX INFO: renamed from: a */
        static final /* synthetic */ Companion f131561a = new Companion();

        private Companion() {
        }
    }

    /* JADX INFO: loaded from: classes8.dex */
    @Metadata(m150670d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\t\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\t\u0010\bJ\u001f\u0010\f\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\f\u0010\rJ\u0017\u0010\u000e\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u000e\u0010\b¨\u0006\u000f"}, m150671d2 = {"Lcom/yandex/android/beacon/SendBeaconPerWorkerLogger$Logcat;", "Lcom/yandex/android/beacon/SendBeaconPerWorkerLogger;", "<init>", "()V", "", "url", "", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(Ljava/lang/String;)V", "a", "", "exceptionCaught", "c", "(Ljava/lang/String;Z)V", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "beacon_release"}, m150672k = 1, m150673mv = {1, 5, 1}, m150675xi = 48)
    @SourceDebugExtension
    public static final class Logcat implements SendBeaconPerWorkerLogger {

        /* JADX INFO: renamed from: a */
        public static final Logcat f131562a = new Logcat();

        private Logcat() {
        }

        @Override // com.yandex.android.beacon.SendBeaconPerWorkerLogger
        /* JADX INFO: renamed from: a */
        public void mo119895a(String url) {
            Intrinsics.m151744j(url, "url");
            KLog kLog = KLog.f135483a;
            if (kLog.m123249a(Severity.INFO)) {
                kLog.m123250b(4, "SendBeaconPerWorkerLogger", "onSuccessSendUrl: " + url);
            }
        }

        @Override // com.yandex.android.beacon.SendBeaconPerWorkerLogger
        /* JADX INFO: renamed from: b */
        public void mo119896b(String url) {
            Intrinsics.m151744j(url, "url");
            KLog kLog = KLog.f135483a;
            if (kLog.m123249a(Severity.INFO)) {
                kLog.m123250b(4, "SendBeaconPerWorkerLogger", "onTrySendUrl: " + url);
            }
        }

        @Override // com.yandex.android.beacon.SendBeaconPerWorkerLogger
        /* JADX INFO: renamed from: c */
        public void mo119897c(String url, boolean exceptionCaught) {
            Intrinsics.m151744j(url, "url");
            KLog kLog = KLog.f135483a;
            if (kLog.m123249a(Severity.INFO)) {
                kLog.m123250b(4, "SendBeaconPerWorkerLogger", "onFailedSendUrl: " + url);
            }
        }

        @Override // com.yandex.android.beacon.SendBeaconPerWorkerLogger
        /* JADX INFO: renamed from: d */
        public void mo119898d(String url) {
            Intrinsics.m151744j(url, "url");
            KLog kLog = KLog.f135483a;
            if (kLog.m123249a(Severity.INFO)) {
                kLog.m123250b(4, "SendBeaconPerWorkerLogger", "onFailedSendUrlDueServerError: " + url);
            }
        }
    }

    /* JADX INFO: loaded from: classes10.dex */
    @Metadata(m150670d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\t\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\t\u0010\bJ\u001f\u0010\f\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\f\u0010\rJ\u0017\u0010\u000e\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u000e\u0010\b¨\u0006\u000f"}, m150671d2 = {"Lcom/yandex/android/beacon/SendBeaconPerWorkerLogger$NoOp;", "Lcom/yandex/android/beacon/SendBeaconPerWorkerLogger;", "<init>", "()V", "", "url", "", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(Ljava/lang/String;)V", "a", "", "exceptionCaught", "c", "(Ljava/lang/String;Z)V", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "beacon_release"}, m150672k = 1, m150673mv = {1, 5, 1}, m150675xi = 48)
    public static final class NoOp implements SendBeaconPerWorkerLogger {

        /* JADX INFO: renamed from: a */
        public static final NoOp f131563a = new NoOp();

        private NoOp() {
        }

        @Override // com.yandex.android.beacon.SendBeaconPerWorkerLogger
        /* JADX INFO: renamed from: a */
        public void mo119895a(String url) {
            Intrinsics.m151744j(url, "url");
        }

        @Override // com.yandex.android.beacon.SendBeaconPerWorkerLogger
        /* JADX INFO: renamed from: b */
        public void mo119896b(String url) {
            Intrinsics.m151744j(url, "url");
        }

        @Override // com.yandex.android.beacon.SendBeaconPerWorkerLogger
        /* JADX INFO: renamed from: c */
        public void mo119897c(String url, boolean exceptionCaught) {
            Intrinsics.m151744j(url, "url");
        }

        @Override // com.yandex.android.beacon.SendBeaconPerWorkerLogger
        /* JADX INFO: renamed from: d */
        public void mo119898d(String url) {
            Intrinsics.m151744j(url, "url");
        }
    }

    /* JADX INFO: renamed from: a */
    void mo119895a(String url);

    /* JADX INFO: renamed from: b */
    void mo119896b(String url);

    /* JADX INFO: renamed from: c */
    void mo119897c(String url, boolean exceptionCaught);

    /* JADX INFO: renamed from: d */
    void mo119898d(String url);
}
