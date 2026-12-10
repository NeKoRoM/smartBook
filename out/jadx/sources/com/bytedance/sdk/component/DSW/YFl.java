package com.bytedance.sdk.component.DSW;

import android.content.Context;
import android.os.Bundle;
import com.bytedance.sdk.component.DSW.AlY.C5911tN;
import com.bytedance.sdk.component.DSW.p111Sg.AlY;
import com.bytedance.sdk.component.DSW.p111Sg.C5915Sg;
import com.bytedance.sdk.component.DSW.p112tN.DSW;
import com.bytedance.sdk.component.DSW.p112tN.InterfaceC5920Sg;
import com.bytedance.sdk.component.p114Sg.YFl.AbstractC5951eT;
import com.bytedance.sdk.component.p114Sg.YFl.qsH;
import com.bytedance.sdk.component.utils.C6130lG;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes13.dex */
public class YFl {

    /* JADX INFO: renamed from: Sg */
    private DSW f63868Sg;
    private AbstractC5951eT YFl;

    /* JADX INFO: renamed from: tN */
    private int f63869tN;

    /* JADX INFO: renamed from: com.bytedance.sdk.component.DSW.YFl$YFl, reason: collision with other inner class name */
    /* JADX INFO: loaded from: classes7.dex */
    public static final class C28271YFl {
        private Bundle DSW;

        /* JADX INFO: renamed from: vc */
        private Set<String> f63872vc;
        boolean AlY = true;

        /* JADX INFO: renamed from: wN */
        final List<qsH> f63873wN = new ArrayList();
        int YFl = 10000;

        /* JADX INFO: renamed from: Sg */
        int f63870Sg = 10000;

        /* JADX INFO: renamed from: tN */
        int f63871tN = 10000;

        private static int YFl(String str, long j3, TimeUnit timeUnit) {
            if (j3 < 0) {
                throw new IllegalArgumentException(str + " < 0");
            }
            if (timeUnit == null) {
                throw new NullPointerException("unit == null");
            }
            long millis = timeUnit.toMillis(j3);
            if (millis > 2147483647L) {
                throw new IllegalArgumentException(str + " too large.");
            }
            if (millis != 0 || j3 <= 0) {
                return (int) millis;
            }
            throw new IllegalArgumentException(str + " too small.");
        }

        /* JADX INFO: renamed from: Sg */
        public C28271YFl m56737Sg(long j3, TimeUnit timeUnit) {
            this.f63870Sg = YFl("timeout", j3, timeUnit);
            return this;
        }

        public C28271YFl YFl(long j3, TimeUnit timeUnit) {
            this.YFl = YFl("timeout", j3, timeUnit);
            return this;
        }

        public C28271YFl YFl(boolean z2) {
            this.AlY = z2;
            return this;
        }

        public YFl YFl() {
            return new YFl(this);
        }

        /* JADX INFO: renamed from: tN */
        public C28271YFl m56738tN(long j3, TimeUnit timeUnit) {
            this.f63871tN = YFl("timeout", j3, timeUnit);
            return this;
        }
    }

    private YFl(C28271YFl c28271YFl) {
        AbstractC5951eT.YFl yFl = new AbstractC5951eT.YFl();
        long j3 = c28271YFl.YFl;
        TimeUnit timeUnit = TimeUnit.MILLISECONDS;
        AbstractC5951eT.YFl yFlM56859Sg = yFl.YFl(j3, timeUnit).m56860tN(c28271YFl.f63871tN, timeUnit).m56859Sg(c28271YFl.f63870Sg, timeUnit);
        if (c28271YFl.AlY) {
            DSW dsw = new DSW();
            this.f63868Sg = dsw;
            yFlM56859Sg.YFl(dsw);
        }
        List<qsH> list = c28271YFl.f63873wN;
        if (list != null && list.size() > 0) {
            Iterator<qsH> it = c28271YFl.f63873wN.iterator();
            while (it.hasNext()) {
                yFlM56859Sg.YFl(it.next());
            }
        }
        if (c28271YFl.DSW != null) {
            Bundle unused = c28271YFl.DSW;
        }
        Set unused2 = c28271YFl.f63872vc;
        this.YFl = yFlM56859Sg.YFl();
    }

    public static void YFl() {
        C5911tN.YFl(C5911tN.YFl.DEBUG);
    }

    private static boolean YFl(Context context) {
        String strM57495Sg = C6130lG.m57495Sg(context);
        if (strM57495Sg != null) {
            return strM57495Sg.endsWith(":push") || strM57495Sg.endsWith(":pushservice");
        }
        return false;
    }

    public com.bytedance.sdk.component.DSW.p111Sg.YFl AlY() {
        return new com.bytedance.sdk.component.DSW.p111Sg.YFl(this.YFl);
    }

    /* JADX INFO: renamed from: Sg */
    public AlY m56733Sg() {
        return new AlY(this.YFl);
    }

    public void YFl(Context context, boolean z2) {
        com.bytedance.sdk.component.DSW.p112tN.YFl.m56746Sg(true);
        if (YFl(context) || (!C6130lG.YFl(context) && z2)) {
            com.bytedance.sdk.component.DSW.p112tN.qsH.YFl().YFl(this.f63869tN, context).AlY();
            com.bytedance.sdk.component.DSW.p112tN.qsH.YFl().YFl(this.f63869tN, context).YFl();
        }
        if (C6130lG.YFl(context)) {
            com.bytedance.sdk.component.DSW.p112tN.qsH.YFl().YFl(this.f63869tN, context).AlY();
            com.bytedance.sdk.component.DSW.p112tN.qsH.YFl().YFl(this.f63869tN, context).YFl();
        }
    }

    public void YFl(Context context, boolean z2, InterfaceC5920Sg interfaceC5920Sg) {
        if (context == null) {
            throw new IllegalArgumentException("tryInitAdTTNet context is null");
        }
        if (interfaceC5920Sg == null) {
            throw new IllegalArgumentException("tryInitAdTTNet ITTAdNetDepend is null");
        }
        int iYFl = interfaceC5920Sg.YFl();
        this.f63869tN = iYFl;
        DSW dsw = this.f63868Sg;
        if (dsw != null) {
            dsw.YFl(iYFl);
        }
        com.bytedance.sdk.component.DSW.p112tN.qsH.YFl().YFl(this.f63869tN).YFl(z2);
        com.bytedance.sdk.component.DSW.p112tN.qsH.YFl().YFl(this.f63869tN).YFl(interfaceC5920Sg);
        com.bytedance.sdk.component.DSW.p112tN.qsH.YFl().YFl(this.f63869tN).YFl(context, C6130lG.YFl(context));
    }

    /* JADX INFO: renamed from: tN */
    public C5915Sg m56734tN() {
        return new C5915Sg(this.YFl);
    }

    /* JADX INFO: renamed from: wN */
    public AbstractC5951eT m56735wN() {
        return this.YFl;
    }
}
