package com.json;

import com.facebook.ads.AdError;
import com.json.mediationsdk.logger.IronSourceError;
import com.json.mediationsdk.utils.IronSourceConstants;

/* JADX INFO: renamed from: com.ironsource.vp */
/* JADX INFO: loaded from: classes7.dex */
public class C14187vp {

    /* JADX INFO: renamed from: a */
    public static a f104344a = new a(2001, m98729a("initsdk"));

    /* JADX INFO: renamed from: b */
    public static a f104345b = new a(2026, m98729a("sdkrecoverstart"));

    /* JADX INFO: renamed from: c */
    public static a f104346c = new a(2002, m98729a("createcontrollerweb"));

    /* JADX INFO: renamed from: d */
    public static a f104347d = new a(2003, m98729a("createcontrollernative"));

    /* JADX INFO: renamed from: e */
    public static a f104348e = new a(2004, m98729a("controllerstageready"));

    /* JADX INFO: renamed from: f */
    public static a f104349f = new a(2005, m98729a("loadad"));

    /* JADX INFO: renamed from: g */
    public static a f104350g = new a(2006, m98729a("loadadfailed"));

    /* JADX INFO: renamed from: h */
    public static a f104351h = new a(2007, m98729a("initproduct"));

    /* JADX INFO: renamed from: i */
    public static a f104352i = new a(AdError.REMOTE_ADS_SERVICE_ERROR, m98729a("initproductfailed"));

    /* JADX INFO: renamed from: j */
    public static a f104353j = new a(AdError.INTERSTITIAL_AD_TIMEOUT, m98729a("loadproduct"));

    /* JADX INFO: renamed from: k */
    public static a f104354k = new a(IronSourceError.ERROR_OLD_INIT_API_APP_KEY_IS_NULL, m98729a("parseadmfailed"));

    /* JADX INFO: renamed from: l */
    public static a f104355l = new a(2011, m98729a("loadadsuccess"));

    /* JADX INFO: renamed from: m */
    public static a f104356m = new a(2027, m98729a("destroyproduct"));

    /* JADX INFO: renamed from: n */
    public static a f104357n = new a(IronSourceError.ERROR_OLD_API_INIT_IN_PROGRESS, m98729a("registerad"));

    /* JADX INFO: renamed from: o */
    public static a f104358o = new a(2013, m98729a("controllerfailed"));

    /* JADX INFO: renamed from: p */
    public static a f104359p = new a(2015, m98729a("appendnativefeaturesdatafailed"));

    /* JADX INFO: renamed from: q */
    public static a f104360q = new a(2016, m98729a("adunitcouldnotloadtowebview"));

    /* JADX INFO: renamed from: r */
    public static a f104361r = new a(2017, m98729a("webviewcleanupfailed"));

    /* JADX INFO: renamed from: s */
    public static a f104362s = new a(2018, m98729a("removewebviewfailed"));

    /* JADX INFO: renamed from: t */
    public static a f104363t = new a(2020, m98729a("banneralreadydestroyed"));

    /* JADX INFO: renamed from: u */
    public static a f104364u = new a(IronSourceConstants.IS_INSTANCE_COLLECT_TOKEN_SUCCESS, m98729a("fialedregactlifecycle"));

    /* JADX INFO: renamed from: v */
    public static a f104365v = new a(IronSourceConstants.IS_INSTANCE_COLLECT_TOKEN_FAILED, m98729a("loadcontrollerhtml"));

    /* JADX INFO: renamed from: w */
    public static a f104366w = new a(IronSourceConstants.IS_INSTANCE_COLLECT_TOKEN_TIMED_OUT, m98729a("controllerhtmlsuccess"));

    /* JADX INFO: renamed from: x */
    public static a f104367x = new a(2024, m98729a("controllerhtmlfailed"));

    /* JADX INFO: renamed from: y */
    public static a f104368y = new a(2025, m98729a("webviewcrashrpg"));

    /* JADX INFO: renamed from: z */
    public static a f104369z = new a(2031, m98729a("getorientationcalled"));

    /* JADX INFO: renamed from: A */
    public static a f104342A = new a(2032, m98729a("webviewunavailable"));

    /* JADX INFO: renamed from: B */
    public static final a f104343B = new a(2033, m98729a("controller_init_delayed"));

    /* JADX INFO: renamed from: com.ironsource.vp$a */
    public static class a {

        /* JADX INFO: renamed from: a */
        String f104370a;

        /* JADX INFO: renamed from: b */
        int f104371b;

        a(int i3, String str) {
            this.f104371b = i3;
            this.f104370a = str;
        }
    }

    /* JADX INFO: renamed from: a */
    static String m98729a(String str) {
        return C13832nb.f102282c + str;
    }
}
