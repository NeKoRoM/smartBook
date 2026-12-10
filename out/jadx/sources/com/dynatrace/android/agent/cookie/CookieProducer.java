package com.dynatrace.android.agent.cookie;

import com.dynatrace.android.agent.conf.DataCollectionLevel;
import com.dynatrace.android.agent.data.Session;

/* JADX INFO: loaded from: classes11.dex */
class CookieProducer {

    /* JADX INFO: renamed from: com.dynatrace.android.agent.cookie.CookieProducer$1 */
    static /* synthetic */ class C70221 {

        /* JADX INFO: renamed from: a */
        static final /* synthetic */ int[] f68727a;

        static {
            int[] iArr = new int[DataCollectionLevel.values().length];
            f68727a = iArr;
            try {
                iArr[DataCollectionLevel.PERFORMANCE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f68727a[DataCollectionLevel.USER_BEHAVIOR.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f68727a[DataCollectionLevel.OFF.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    CookieProducer() {
    }

    /* JADX INFO: renamed from: a */
    String m61287a(Session session, String str) {
        return session.f68765b + "_" + session.f68766c + "-" + session.f68767d + "_" + str + "_m";
    }

    /* JADX INFO: renamed from: b */
    String m61288b(Session session) {
        StringBuilder sb = new StringBuilder("v_4_ol_");
        if (!session.m61333n()) {
            sb.append("2");
        } else if (session.m61332m()) {
            sb.append("0_mul_");
            sb.append(session.f68768e);
        } else {
            sb.append("1");
        }
        sb.append("_prv_");
        int i3 = C70221.f68727a[session.m61325f().m61143c().m61273f().ordinal()];
        if (i3 == 1) {
            sb.append("3");
        } else if (i3 != 2) {
            sb.append("2");
        } else {
            sb.append("4");
        }
        return sb.toString();
    }

    /* JADX INFO: renamed from: c */
    String m61289c(long j3, long j4) {
        return j3 + "_" + j4;
    }
}
