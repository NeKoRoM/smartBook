package com.google.logging.type;

import com.google.protobuf.Internal;
import com.json.mediationsdk.logger.IronSourceError;
import com.unity3d.ads.gatewayclient.CommonGatewayClient;
import com.unity3d.services.UnityAdsConstants;

/* JADX INFO: loaded from: classes.dex */
public enum LogSeverity implements Internal.EnumLite {
    DEFAULT(0),
    DEBUG(100),
    INFO(200),
    NOTICE(300),
    WARNING(CommonGatewayClient.CODE_400),
    ERROR(UnityAdsConstants.RequestPolicy.RETRY_WAIT_BASE),
    CRITICAL(600),
    ALERT(IronSourceError.ERROR_NT_LOAD_AFTER_INIT_FAILED),
    EMERGENCY(800),
    UNRECOGNIZED(-1);


    /* JADX INFO: renamed from: n */
    private static final Internal.EnumLiteMap f93250n = new Internal.EnumLiteMap<LogSeverity>() { // from class: com.google.logging.type.LogSeverity.1
        @Override // com.google.protobuf.Internal.EnumLiteMap
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public LogSeverity findValueByNumber(int i3) {
            return LogSeverity.m87693a(i3);
        }
    };

    /* JADX INFO: renamed from: b */
    private final int f93252b;

    /* JADX INFO: loaded from: classes14.dex */
    private static final class LogSeverityVerifier implements Internal.EnumVerifier {

        /* JADX INFO: renamed from: a */
        static final Internal.EnumVerifier f93253a = new LogSeverityVerifier();

        private LogSeverityVerifier() {
        }

        @Override // com.google.protobuf.Internal.EnumVerifier
        public boolean isInRange(int i3) {
            return LogSeverity.m87693a(i3) != null;
        }
    }

    LogSeverity(int i3) {
        this.f93252b = i3;
    }

    /* JADX INFO: renamed from: a */
    public static LogSeverity m87693a(int i3) {
        if (i3 == 0) {
            return DEFAULT;
        }
        if (i3 == 100) {
            return DEBUG;
        }
        if (i3 == 200) {
            return INFO;
        }
        if (i3 == 300) {
            return NOTICE;
        }
        if (i3 == 400) {
            return WARNING;
        }
        if (i3 == 500) {
            return ERROR;
        }
        if (i3 == 600) {
            return CRITICAL;
        }
        if (i3 == 700) {
            return ALERT;
        }
        if (i3 != 800) {
            return null;
        }
        return EMERGENCY;
    }

    @Override // com.google.protobuf.Internal.EnumLite
    public final int getNumber() {
        if (this != UNRECOGNIZED) {
            return this.f93252b;
        }
        throw new IllegalArgumentException("Can't get the number of an unknown enum value.");
    }
}
