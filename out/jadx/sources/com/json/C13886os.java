package com.json;

import com.json.mediationsdk.metadata.C13781a;
import com.json.mediationsdk.utils.IronSourceConstants;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import java.util.Collection;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.ironsource.os */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(m150670d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ/\u0010\b\u001a\u00020\u00072\u0006\u0010\u0003\u001a\u00020\u00022\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005H\u0002¢\u0006\u0004\b\b\u0010\tJ\n\u0010\b\u001a\u0004\u0018\u00010\nH\u0002J\u0006\u0010\u000b\u001a\u00020\u0007J\u0006\u0010\f\u001a\u00020\u0007J\u0006\u0010\r\u001a\u00020\u0007J\u000e\u0010\b\u001a\u00020\u00072\u0006\u0010\u0004\u001a\u00020\u0002J\u000e\u0010\b\u001a\u00020\u00072\u0006\u0010\u0006\u001a\u00020\u0005¨\u0006\u0010"}, m150671d2 = {"Lcom/ironsource/os;", "", "", "eventId", "errorCode", "", "errorReason", "", "a", "(ILjava/lang/Integer;Ljava/lang/String;)V", "Lorg/json/JSONArray;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "c", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "<init>", "()V", "mediationsdk_release"}, m150672k = 1, m150673mv = {1, 8, 0})
public final class C13886os {

    /* JADX INFO: renamed from: a */
    @NotNull
    public static final C13886os f102445a = new C13886os();

    private C13886os() {
    }

    /* JADX INFO: renamed from: a */
    private final JSONArray m97328a() {
        ConcurrentHashMap<String, List<String>> concurrentHashMapM99256d = C14338zs.f104944a.m99256d();
        if (concurrentHashMapM99256d.containsKey(C13781a.f101795f)) {
            return new JSONArray((Collection) concurrentHashMapM99256d.get(C13781a.f101795f));
        }
        return null;
    }

    /* JADX INFO: renamed from: a */
    private final void m97329a(int eventId, Integer errorCode, String errorReason) throws JSONException {
        C14338zs c14338zs = C14338zs.f104944a;
        JSONObject jSONObjectM99240a = c14338zs.m99240a(false);
        if (errorCode != null) {
            jSONObjectM99240a.put("errorCode", errorCode.intValue());
            JSONArray jSONArrayM97328a = m97328a();
            if (jSONArrayM97328a != null) {
                jSONObjectM99240a.put(C13781a.f101795f, jSONArrayM97328a);
            }
        }
        if (errorReason != null) {
            jSONObjectM99240a.put("reason", errorReason);
        }
        c14338zs.m99241a(eventId, jSONObjectM99240a);
    }

    /* JADX INFO: renamed from: a */
    static /* synthetic */ void m97330a(C13886os c13886os, int i3, Integer num, String str, int i4, Object obj) throws JSONException {
        if ((i4 & 2) != 0) {
            num = null;
        }
        if ((i4 & 4) != 0) {
            str = null;
        }
        c13886os.m97329a(i3, num, str);
    }

    /* JADX INFO: renamed from: a */
    public final void m97331a(int errorCode) throws JSONException {
        m97329a(72, Integer.valueOf(errorCode), null);
    }

    /* JADX INFO: renamed from: a */
    public final void m97332a(@NotNull String errorReason) throws JSONException {
        Intrinsics.m151744j(errorReason, "errorReason");
        m97329a(74, Integer.valueOf(IronSourceConstants.errorCode_TEST_SUITE_WEB_CONTROLLER_NOT_LOADED), errorReason);
    }

    /* JADX INFO: renamed from: b */
    public final void m97333b() throws JSONException {
        m97330a(this, 70, null, null, 6, null);
    }

    /* JADX INFO: renamed from: c */
    public final void m97334c() throws JSONException {
        m97330a(this, 71, null, null, 6, null);
    }

    /* JADX INFO: renamed from: d */
    public final void m97335d() throws JSONException {
        m97330a(this, 73, null, null, 6, null);
    }
}
