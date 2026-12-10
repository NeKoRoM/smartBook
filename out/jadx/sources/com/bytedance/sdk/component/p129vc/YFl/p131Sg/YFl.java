package com.bytedance.sdk.component.p129vc.YFl.p131Sg;

import android.content.Context;
import android.support.v4.media.session.PlaybackStateCompat;
import android.text.TextUtils;
import com.bytedance.sdk.component.p129vc.YFl.YFl.InterfaceC6170wN;
import com.bytedance.sdk.component.p129vc.YFl.qsH;

/* JADX INFO: loaded from: classes8.dex */
public class YFl {
    public static boolean AlY() {
        InterfaceC6170wN interfaceC6170wNAlY = qsH.DSW().AlY();
        return (interfaceC6170wNAlY == null || TextUtils.isEmpty(interfaceC6170wNAlY.mo57648wN())) ? false : true;
    }

    /* JADX INFO: renamed from: Sg */
    private static long m57556Sg(int i3, Context context) {
        if (context == null) {
            return i3;
        }
        Runtime runtime = Runtime.getRuntime();
        long jFreeMemory = runtime.freeMemory() / PlaybackStateCompat.ACTION_SET_CAPTIONING_ENABLED;
        long jMaxMemory = (runtime.maxMemory() / PlaybackStateCompat.ACTION_SET_CAPTIONING_ENABLED) - (runtime.totalMemory() / PlaybackStateCompat.ACTION_SET_CAPTIONING_ENABLED);
        if (jMaxMemory <= 0) {
            if (jFreeMemory <= 2) {
                return 1L;
            }
            return jFreeMemory <= 10 ? Math.min(i3, 10) : Math.min((jFreeMemory / 2) * 10, i3);
        }
        long j3 = ((jFreeMemory + jMaxMemory) - 10) / 2;
        if (j3 <= 2) {
            return 1L;
        }
        return j3 <= 10 ? Math.min(i3, 10) : Math.min(j3 * 10, i3);
    }

    /* JADX INFO: renamed from: Sg */
    public static boolean m57557Sg() {
        InterfaceC6170wN interfaceC6170wNAlY = qsH.DSW().AlY();
        return (interfaceC6170wNAlY == null || TextUtils.isEmpty(interfaceC6170wNAlY.mo57645Sg())) ? false : true;
    }

    public static long YFl(int i3, Context context) {
        return m57556Sg(i3, context);
    }

    public static boolean YFl() {
        InterfaceC6170wN interfaceC6170wNAlY = qsH.DSW().AlY();
        return (interfaceC6170wNAlY == null || TextUtils.isEmpty(interfaceC6170wNAlY.YFl())) ? false : true;
    }

    /* JADX INFO: renamed from: tN */
    public static boolean m57558tN() {
        InterfaceC6170wN interfaceC6170wNAlY = qsH.DSW().AlY();
        return (interfaceC6170wNAlY == null || TextUtils.isEmpty(interfaceC6170wNAlY.AlY())) ? false : true;
    }

    /* JADX INFO: renamed from: vc */
    public static boolean m57559vc() {
        InterfaceC6170wN interfaceC6170wNAlY = qsH.DSW().AlY();
        return (interfaceC6170wNAlY == null || TextUtils.isEmpty(interfaceC6170wNAlY.mo57647vc())) ? false : true;
    }

    /* JADX INFO: renamed from: wN */
    public static boolean m57560wN() {
        InterfaceC6170wN interfaceC6170wNAlY = qsH.DSW().AlY();
        return (interfaceC6170wNAlY == null || TextUtils.isEmpty(interfaceC6170wNAlY.mo57646tN())) ? false : true;
    }
}
