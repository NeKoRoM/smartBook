package com.bytedance.sdk.component.DSW.p112tN;

import android.content.Context;
import java.util.HashMap;

/* JADX INFO: loaded from: classes12.dex */
public class qsH {

    /* JADX INFO: renamed from: Sg */
    private static HashMap<Integer, C5925vc> f63891Sg;
    private static volatile qsH YFl;

    /* JADX INFO: renamed from: tN */
    private static HashMap<Integer, YFl> f63892tN;

    private qsH() {
        f63891Sg = new HashMap<>();
        f63892tN = new HashMap<>();
    }

    public static synchronized qsH YFl() {
        try {
            if (YFl == null) {
                synchronized (qsH.class) {
                    try {
                        if (YFl == null) {
                            YFl = new qsH();
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
            }
        } catch (Throwable th2) {
            throw th2;
        }
        return YFl;
    }

    public YFl YFl(int i3, Context context) {
        YFl yFl = f63892tN.get(Integer.valueOf(i3));
        if (yFl != null) {
            return yFl;
        }
        YFl yFl2 = new YFl(context, i3);
        f63892tN.put(Integer.valueOf(i3), yFl2);
        return yFl2;
    }

    public C5925vc YFl(int i3) {
        C5925vc c5925vc = f63891Sg.get(Integer.valueOf(i3));
        if (c5925vc != null) {
            return c5925vc;
        }
        C5925vc c5925vc2 = new C5925vc(i3);
        f63891Sg.put(Integer.valueOf(i3), c5925vc2);
        return c5925vc2;
    }
}
