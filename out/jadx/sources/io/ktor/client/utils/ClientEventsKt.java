package io.ktor.client.utils;

import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import io.ktor.events.EventDefinition;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes10.dex */
@Metadata(m150670d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\"\u001d\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00010\u00008\u0006¢\u0006\f\n\u0004\b\u0002\u0010\u0003\u001a\u0004\b\u0002\u0010\u0004\"\u001d\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00010\u00008\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0003\u001a\u0004\b\u0006\u0010\u0004\"\u001d\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\b0\u00008\u0006¢\u0006\f\n\u0004\b\t\u0010\u0003\u001a\u0004\b\n\u0010\u0004\"\u001d\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\f0\u00008\u0006¢\u0006\f\n\u0004\b\r\u0010\u0003\u001a\u0004\b\r\u0010\u0004\"\u001d\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\b0\u00008\u0006¢\u0006\f\n\u0004\b\n\u0010\u0003\u001a\u0004\b\t\u0010\u0004¨\u0006\u0010"}, m150671d2 = {"Lio/ktor/events/EventDefinition;", "Lio/ktor/client/request/HttpRequestBuilder;", "a", "Lio/ktor/events/EventDefinition;", "()Lio/ktor/events/EventDefinition;", "HttpRequestCreated", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "HttpRequestIsReadyForSending", "Lio/ktor/client/statement/HttpResponse;", "c", "e", "HttpResponseReceived", "Lio/ktor/client/utils/HttpResponseReceiveFail;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "HttpResponseReceiveFailed", "HttpResponseCancelled", "ktor-client-core"}, m150672k = 2, m150673mv = {1, 7, 1}, m150675xi = 48)
public final class ClientEventsKt {

    /* JADX INFO: renamed from: a */
    private static final EventDefinition f167590a = new EventDefinition();

    /* JADX INFO: renamed from: b */
    private static final EventDefinition f167591b = new EventDefinition();

    /* JADX INFO: renamed from: c */
    private static final EventDefinition f167592c = new EventDefinition();

    /* JADX INFO: renamed from: d */
    private static final EventDefinition f167593d = new EventDefinition();

    /* JADX INFO: renamed from: e */
    private static final EventDefinition f167594e = new EventDefinition();

    /* JADX INFO: renamed from: a */
    public static final EventDefinition m146825a() {
        return f167590a;
    }

    /* JADX INFO: renamed from: b */
    public static final EventDefinition m146826b() {
        return f167591b;
    }

    /* JADX INFO: renamed from: c */
    public static final EventDefinition m146827c() {
        return f167594e;
    }

    /* JADX INFO: renamed from: d */
    public static final EventDefinition m146828d() {
        return f167593d;
    }

    /* JADX INFO: renamed from: e */
    public static final EventDefinition m146829e() {
        return f167592c;
    }
}
