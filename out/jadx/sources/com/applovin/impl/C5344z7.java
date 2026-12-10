package com.applovin.impl;

import android.os.Bundle;
import android.os.SystemClock;
import android.text.TextUtils;
import java.io.IOException;

/* JADX INFO: renamed from: com.applovin.impl.z7 */
/* JADX INFO: loaded from: classes.dex */
public final class C5344z7 extends C4759nh {

    /* JADX INFO: renamed from: l */
    public static final InterfaceC4781o2.a f60848l = new InterfaceC4781o2.a() { // from class: com.applovin.impl.ga0
        @Override // com.applovin.impl.InterfaceC4781o2.a
        /* JADX INFO: renamed from: a */
        public final InterfaceC4781o2 mo46319a(Bundle bundle) {
            return C5344z7.m54407c(bundle);
        }
    };

    /* JADX INFO: renamed from: d */
    public final int f60849d;

    /* JADX INFO: renamed from: f */
    public final String f60850f;

    /* JADX INFO: renamed from: g */
    public final int f60851g;

    /* JADX INFO: renamed from: h */
    public final C4318e9 f60852h;

    /* JADX INFO: renamed from: i */
    public final int f60853i;

    /* JADX INFO: renamed from: j */
    public final C5276xd f60854j;

    /* JADX INFO: renamed from: k */
    final boolean f60855k;

    private C5344z7(int i3, Throwable th, int i4) {
        this(i3, th, null, i4, null, -1, null, 4, false);
    }

    private C5344z7(int i3, Throwable th, String str, int i4, String str2, int i5, C4318e9 c4318e9, int i6, boolean z2) {
        this(m54406a(i3, str, str2, i5, c4318e9, i6), th, i4, i3, str2, i5, c4318e9, i6, null, SystemClock.elapsedRealtime(), z2);
    }

    private C5344z7(Bundle bundle) {
        super(bundle);
        this.f60849d = bundle.getInt(C4759nh.m50275b(1001), 2);
        this.f60850f = bundle.getString(C4759nh.m50275b(1002));
        this.f60851g = bundle.getInt(C4759nh.m50275b(1003), -1);
        this.f60852h = (C4318e9) AbstractC4818p2.m50629a(C4318e9.f54127I, bundle.getBundle(C4759nh.m50275b(1004)));
        this.f60853i = bundle.getInt(C4759nh.m50275b(1005), 4);
        this.f60855k = bundle.getBoolean(C4759nh.m50275b(1006), false);
        this.f60854j = null;
    }

    private C5344z7(String str, Throwable th, int i3, int i4, String str2, int i5, C4318e9 c4318e9, int i6, C5276xd c5276xd, long j3, boolean z2) {
        super(str, th, i3, j3);
        AbstractC4198b1.m46366a(!z2 || i4 == 1);
        AbstractC4198b1.m46366a(th != null || i4 == 3);
        this.f60849d = i4;
        this.f60850f = str2;
        this.f60851g = i5;
        this.f60852h = c4318e9;
        this.f60853i = i6;
        this.f60854j = c5276xd;
        this.f60855k = z2;
    }

    /* JADX INFO: renamed from: a */
    public static C5344z7 m54402a(IOException iOException, int i3) {
        return new C5344z7(0, iOException, i3);
    }

    /* JADX INFO: renamed from: a */
    public static C5344z7 m54403a(RuntimeException runtimeException) {
        return m54404a(runtimeException, 1000);
    }

    /* JADX INFO: renamed from: a */
    public static C5344z7 m54404a(RuntimeException runtimeException, int i3) {
        return new C5344z7(2, runtimeException, i3);
    }

    /* JADX INFO: renamed from: a */
    public static C5344z7 m54405a(Throwable th, String str, int i3, C4318e9 c4318e9, int i4, boolean z2, int i5) {
        return new C5344z7(1, th, null, i5, str, i3, c4318e9, c4318e9 == null ? 4 : i4, z2);
    }

    /* JADX INFO: renamed from: a */
    private static String m54406a(int i3, String str, String str2, int i4, C4318e9 c4318e9, int i5) {
        String str3;
        if (i3 == 0) {
            str3 = "Source error";
        } else if (i3 != 1) {
            str3 = i3 != 3 ? "Unexpected runtime error" : "Remote error";
        } else {
            str3 = str2 + " error, index=" + i4 + ", format=" + c4318e9 + ", format_supported=" + AbstractC5117t2.m52561b(i5);
        }
        if (TextUtils.isEmpty(str)) {
            return str3;
        }
        return str3 + ": " + str;
    }

    /* JADX INFO: renamed from: c */
    public static /* synthetic */ C5344z7 m54407c(Bundle bundle) {
        return new C5344z7(bundle);
    }

    /* JADX INFO: renamed from: a */
    C5344z7 m54408a(C5276xd c5276xd) {
        return new C5344z7((String) AbstractC5288xp.m53932a((Object) getMessage()), getCause(), this.f56940a, this.f60849d, this.f60850f, this.f60851g, this.f60852h, this.f60853i, c5276xd, this.f56941b, this.f60855k);
    }
}
