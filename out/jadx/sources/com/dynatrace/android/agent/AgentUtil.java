package com.dynatrace.android.agent;

import java.net.HttpURLConnection;

/* JADX INFO: loaded from: classes12.dex */
public final class AgentUtil {
    /* JADX INFO: renamed from: a */
    public static WebReqTag m60872a() {
        return Core.m60950i();
    }

    /* JADX INFO: renamed from: b */
    public static WebReqTag m60873b(DTXActionImpl dTXActionImpl, HttpURLConnection httpURLConnection) {
        return dTXActionImpl.m61009N(httpURLConnection);
    }
}
