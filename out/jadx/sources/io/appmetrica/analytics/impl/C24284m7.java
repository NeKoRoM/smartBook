package io.appmetrica.analytics.impl;

import com.json.C12918ad;
import io.appmetrica.analytics.coreutils.internal.services.FrameworkDetector;
import io.appmetrica.analytics.networktasks.internal.CommonUrlParts;

/* JADX INFO: renamed from: io.appmetrica.analytics.impl.m7 */
/* JADX INFO: loaded from: classes5.dex */
public final class C24284m7 {

    /* JADX INFO: renamed from: a */
    public final String f165301a;

    /* JADX INFO: renamed from: b */
    public final String f165302b;

    /* JADX INFO: renamed from: c */
    public final String f165303c;

    /* JADX INFO: renamed from: d */
    public final String f165304d;

    /* JADX INFO: renamed from: e */
    public final String f165305e;

    /* JADX INFO: renamed from: f */
    public final String f165306f;

    /* JADX INFO: renamed from: g */
    public final String f165307g;

    /* JADX INFO: renamed from: h */
    public final String f165308h;

    /* JADX INFO: renamed from: i */
    public final String f165309i;

    /* JADX INFO: renamed from: j */
    public final String f165310j;

    /* JADX INFO: renamed from: k */
    public final String f165311k;

    /* JADX INFO: renamed from: l */
    public final String f165312l;

    /* JADX INFO: renamed from: m */
    public final String f165313m;

    /* JADX INFO: renamed from: n */
    public final String f165314n;

    public C24284m7() {
        this.f165301a = null;
        this.f165302b = null;
        this.f165303c = null;
        this.f165304d = null;
        this.f165305e = null;
        this.f165306f = null;
        this.f165307g = null;
        this.f165308h = null;
        this.f165309i = null;
        this.f165310j = null;
        this.f165311k = null;
        this.f165312l = null;
        this.f165313m = null;
        this.f165314n = null;
    }

    public C24284m7(C23968ab c23968ab) {
        this.f165301a = c23968ab.m144871b("dId");
        this.f165302b = c23968ab.m144871b("uId");
        this.f165303c = c23968ab.m144871b("analyticsSdkVersionName");
        this.f165304d = c23968ab.m144871b("kitBuildNumber");
        this.f165305e = c23968ab.m144871b("kitBuildType");
        this.f165306f = c23968ab.m144871b("appVer");
        this.f165307g = c23968ab.optString("app_debuggable", "0");
        this.f165308h = c23968ab.m144871b("appBuild");
        this.f165309i = c23968ab.m144871b("osVer");
        this.f165311k = c23968ab.m144871b(C12918ad.f95477p);
        this.f165312l = c23968ab.m144871b("root");
        this.f165313m = c23968ab.optString(CommonUrlParts.APP_FRAMEWORK, FrameworkDetector.framework());
        int iOptInt = c23968ab.optInt("osApiLev", -1);
        this.f165310j = iOptInt == -1 ? null : String.valueOf(iOptInt);
        int iOptInt2 = c23968ab.optInt("attribution_id", 0);
        this.f165314n = iOptInt2 > 0 ? String.valueOf(iOptInt2) : null;
    }

    public final String toString() {
        return "DbNetworkTaskConfig{deviceId='" + this.f165301a + "', uuid='" + this.f165302b + "', analyticsSdkVersionName='" + this.f165303c + "', kitBuildNumber='" + this.f165304d + "', kitBuildType='" + this.f165305e + "', appVersion='" + this.f165306f + "', appDebuggable='" + this.f165307g + "', appBuildNumber='" + this.f165308h + "', osVersion='" + this.f165309i + "', osApiLevel='" + this.f165310j + "', locale='" + this.f165311k + "', deviceRootStatus='" + this.f165312l + "', appFramework='" + this.f165313m + "', attributionId='" + this.f165314n + "'}";
    }
}
