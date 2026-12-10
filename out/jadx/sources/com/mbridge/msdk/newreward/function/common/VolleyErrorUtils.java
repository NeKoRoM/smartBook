package com.mbridge.msdk.newreward.function.common;

import com.mbridge.msdk.newreward.function.p296c.p298b.C16688b;
import com.mbridge.msdk.tracker.network.AbstractC17144ad;

/* JADX INFO: loaded from: classes5.dex */
public class VolleyErrorUtils {
    public static C16688b parseVolleyError(AbstractC17144ad abstractC17144ad) {
        C16688b c16688b = new C16688b(0);
        c16688b.m113940b("Network unknown error");
        if (abstractC17144ad == null) {
            return c16688b;
        }
        int iMo114653a = abstractC17144ad.mo114653a();
        if (iMo114653a == 1) {
            abstractC17144ad.m114656a("Network error,please check state code " + abstractC17144ad.m114657b());
            c16688b = new C16688b(1);
        } else if (iMo114653a == 7) {
            abstractC17144ad.m114656a("The server returns an exception state code " + abstractC17144ad.m114657b());
            c16688b = new C16688b(2);
        } else if (iMo114653a == 2) {
            abstractC17144ad.m114656a("unSupportEncodingException");
            c16688b = new C16688b(8);
        } else if (iMo114653a == 8) {
            abstractC17144ad.m114656a("Network error,timeout exception");
            c16688b = new C16688b(4);
        } else if (iMo114653a == 3) {
            abstractC17144ad.m114656a("Network error,I/O exception");
            c16688b = new C16688b(3);
        } else if (iMo114653a == 4) {
            abstractC17144ad.m114654a(880041);
            abstractC17144ad.m114656a("Network error,UnknownHostException");
            c16688b = new C16688b(5);
        } else if (iMo114653a == 6) {
            abstractC17144ad.m114656a("Network error,I/O exception response null");
            c16688b = new C16688b(7);
        } else if (iMo114653a == 5) {
            abstractC17144ad.m114656a("Network error,I/O exception");
            c16688b = new C16688b(6);
        } else if (iMo114653a == 0) {
            abstractC17144ad.m114656a("Network error,I/O exception");
            c16688b = new C16688b(0);
        } else if (iMo114653a == 9) {
            abstractC17144ad.m114656a("Network unknown error");
            c16688b = new C16688b(1);
        }
        c16688b.m113937a(abstractC17144ad);
        c16688b.m113940b(abstractC17144ad.getMessage());
        return c16688b;
    }
}
