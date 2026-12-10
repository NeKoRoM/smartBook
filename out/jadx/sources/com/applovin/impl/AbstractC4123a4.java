package com.applovin.impl;

import android.content.Context;
import com.applovin.impl.sdk.C5030n;

/* JADX INFO: renamed from: com.applovin.impl.a4 */
/* JADX INFO: loaded from: classes6.dex */
public abstract class AbstractC4123a4 {

    /* JADX INFO: renamed from: a */
    private static final a f52818a = new a("Age Restricted User", C5171uj.f59658m);

    /* JADX INFO: renamed from: b */
    private static final a f52819b = new a("Has User Consent", C5171uj.f59657l);

    /* JADX INFO: renamed from: c */
    private static final a f52820c = new a("\"Do Not Sell\"", C5171uj.f59659n);

    /* JADX INFO: renamed from: com.applovin.impl.a4$a */
    /* JADX INFO: loaded from: classes10.dex */
    public static class a {

        /* JADX INFO: renamed from: a */
        private final String f52821a;

        /* JADX INFO: renamed from: b */
        private final C5171uj f52822b;

        a(String str, C5171uj c5171uj) {
            this.f52821a = str;
            this.f52822b = c5171uj;
        }

        /* JADX INFO: renamed from: a */
        public String m45768a() {
            return this.f52821a;
        }

        /* JADX INFO: renamed from: a */
        public String m45769a(Context context) {
            Boolean boolM45770b = m45770b(context);
            return boolM45770b != null ? boolM45770b.toString() : "No value set";
        }

        /* JADX INFO: renamed from: b */
        public Boolean m45770b(Context context) {
            if (context != null) {
                return (Boolean) C5208vj.m53195a(this.f52822b, (Object) null, context);
            }
            C5030n.m52223h("AppLovinSdk", "Failed to get value for key: " + this.f52822b);
            return null;
        }
    }

    /* JADX INFO: renamed from: a */
    public static a m45759a() {
        return f52820c;
    }

    /* JADX INFO: renamed from: a */
    public static String m45760a(Context context) {
        return m45761a(f52819b, context) + m45761a(f52820c, context);
    }

    /* JADX INFO: renamed from: a */
    private static String m45761a(a aVar, Context context) {
        return "\n" + aVar.f52821a + " - " + aVar.m45769a(context);
    }

    /* JADX INFO: renamed from: a */
    private static boolean m45762a(C5171uj c5171uj, Boolean bool, Context context) {
        if (context != null) {
            Boolean bool2 = (Boolean) C5208vj.m53195a(c5171uj, (Object) null, context);
            C5208vj.m53201b(c5171uj, bool, context);
            return bool2 == null || bool2 != bool;
        }
        C5030n.m52223h("AppLovinSdk", "Failed to update compliance value for key: " + c5171uj);
        return false;
    }

    /* JADX INFO: renamed from: a */
    public static boolean m45763a(boolean z2, Context context) {
        return m45762a(C5171uj.f59659n, Boolean.valueOf(z2), context);
    }

    /* JADX INFO: renamed from: b */
    public static a m45764b() {
        return f52819b;
    }

    /* JADX INFO: renamed from: b */
    public static boolean m45765b(boolean z2, Context context) {
        return m45762a(C5171uj.f59657l, Boolean.valueOf(z2), context);
    }

    /* JADX INFO: renamed from: c */
    public static a m45766c() {
        return f52818a;
    }
}
