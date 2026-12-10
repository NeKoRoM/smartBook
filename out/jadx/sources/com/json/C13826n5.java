package com.json;

import android.app.Activity;
import android.content.Context;
import com.json.mediationsdk.logger.IronLog;
import com.json.sdk.controller.C14057v;

/* JADX INFO: renamed from: com.ironsource.n5 */
/* JADX INFO: loaded from: classes2.dex */
public class C13826n5 {

    /* JADX INFO: renamed from: a */
    public static C13826n5 f102233a;

    /* JADX INFO: renamed from: com.ironsource.n5$a */
    /* JADX INFO: loaded from: classes10.dex */
    static /* synthetic */ class a {

        /* JADX INFO: renamed from: a */
        static final /* synthetic */ int[] f102234a;

        static {
            int[] iArr = new int[C13947qf.a.values().length];
            f102234a = iArr;
            try {
                iArr[C13947qf.a.None.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f102234a[C13947qf.a.Device.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f102234a[C13947qf.a.Controller.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public static C13826n5 m97066a() {
        C13826n5 c13826n5 = f102233a;
        return c13826n5 == null ? new C13826n5() : c13826n5;
    }

    /* JADX INFO: renamed from: a */
    public boolean m97067a(Activity activity) {
        if (a.f102234a[C13400dj.m94288e().m94293b().ordinal()] != 3) {
            return false;
        }
        try {
            C14057v c14057v = (C14057v) C13950qi.m97601a((Context) activity).mo97616a().m97966j();
            if (c14057v == null) {
                return true;
            }
            c14057v.m98181k("back");
            return true;
        } catch (Exception e3) {
            C13582i9.m95343d().m95345a(e3);
            IronLog.INTERNAL.error(e3.toString());
            return false;
        }
    }
}
