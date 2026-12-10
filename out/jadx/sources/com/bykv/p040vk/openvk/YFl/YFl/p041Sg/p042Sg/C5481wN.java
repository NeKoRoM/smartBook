package com.bykv.p040vk.openvk.YFl.YFl.p041Sg.p042Sg;

import android.content.Context;
import android.util.Log;
import com.bykv.p040vk.openvk.YFl.YFl.p041Sg.p042Sg.YFl.C5471Sg;
import com.bykv.p040vk.openvk.YFl.YFl.p041Sg.p042Sg.YFl.C5472tN;
import com.bykv.p040vk.openvk.YFl.YFl.p041Sg.p042Sg.p043Sg.C5469tN;
import com.bytedance.sdk.component.utils.YoT;
import java.util.Set;

/* JADX INFO: renamed from: com.bykv.vk.openvk.YFl.YFl.Sg.Sg.wN */
/* JADX INFO: loaded from: classes6.dex */
public class C5481wN {

    /* JADX INFO: renamed from: a */
    static volatile C5471Sg f62203a;

    /* JADX INFO: renamed from: b */
    static volatile C5472tN f62204b;

    /* JADX INFO: renamed from: c */
    private static volatile C5469tN f62205c;

    /* JADX INFO: renamed from: e */
    private static volatile Context f62207e;

    /* JADX INFO: renamed from: f */
    public static volatile boolean f62208f;

    /* JADX INFO: renamed from: h */
    static volatile boolean f62210h;

    /* JADX INFO: renamed from: k */
    public static volatile Integer f62213k;

    /* JADX INFO: renamed from: d */
    public static final boolean f62206d = YoT.AlY();

    /* JADX INFO: renamed from: g */
    static volatile boolean f62209g = true;

    /* JADX INFO: renamed from: i */
    static volatile int f62211i = 0;

    /* JADX INFO: renamed from: j */
    public static volatile int f62212j = 3;

    /* JADX INFO: renamed from: b */
    public static C5472tN m55545b() {
        return f62204b;
    }

    /* JADX INFO: renamed from: c */
    public static void m55546c(boolean z2) {
        f62210h = z2;
    }

    /* JADX INFO: renamed from: d */
    public static Context m55547d() {
        return f62207e;
    }

    /* JADX INFO: renamed from: e */
    public static void m55548e(int i3) {
        f62211i = i3;
    }

    /* JADX INFO: renamed from: f */
    public static void m55549f(C5472tN c5472tN, Context context) {
        if (c5472tN == null || context == null) {
            throw new IllegalArgumentException("DiskLruCache and Context can't be null !!!");
        }
        f62207e = context.getApplicationContext();
        if (f62204b != null) {
            return;
        }
        if (f62203a != null) {
            throw null;
        }
        f62204b = c5472tN;
        f62205c = C5469tN.m55462f(context);
        f62204b.m55489l(new C5472tN.YFl() { // from class: com.bykv.vk.openvk.YFl.YFl.Sg.Sg.wN.1
            @Override // com.bykv.p040vk.openvk.YFl.YFl.p041Sg.p042Sg.YFl.C5472tN.YFl
            public void YFl(String str) {
                if (C5481wN.f62206d) {
                    Log.i("TAG_PROXY_DiskLruCache", "new cache created: ".concat(String.valueOf(str)));
                }
            }

            @Override // com.bykv.p040vk.openvk.YFl.YFl.p041Sg.p042Sg.YFl.C5472tN.YFl
            /* JADX INFO: renamed from: a */
            public void mo55494a(Set set) {
                C5481wN.f62205c.m55466i(set, 0);
                if (C5481wN.f62206d) {
                    Log.i("TAG_PROXY_DiskLruCache", "cache file removed, ".concat(String.valueOf(set)));
                }
            }
        });
        C5478vc c5478vcM55514k = C5478vc.m55514k();
        c5478vcM55514k.m55528o(c5472tN);
        c5478vcM55514k.m55527n(f62205c);
        AlY alYM55401o = AlY.m55401o();
        alYM55401o.m55407i(c5472tN);
        alYM55401o.m55406h(f62205c);
    }

    /* JADX INFO: renamed from: g */
    public static void m55550g(boolean z2) {
        f62209g = z2;
    }

    /* JADX INFO: renamed from: h */
    public static C5471Sg m55551h() {
        return f62203a;
    }
}
