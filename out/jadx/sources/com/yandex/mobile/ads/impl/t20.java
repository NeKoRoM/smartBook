package com.yandex.mobile.ads.impl;

import android.os.Bundle;
import android.os.SystemClock;
import android.text.TextUtils;
import androidx.annotation.CheckResult;
import androidx.annotation.Nullable;
import java.io.IOException;

/* JADX INFO: loaded from: classes9.dex */
public final class t20 extends xb1 {

    /* JADX INFO: renamed from: d */
    public final int f158564d;

    /* JADX INFO: renamed from: e */
    @Nullable
    public final String f158565e;

    /* JADX INFO: renamed from: f */
    public final int f158566f;

    /* JADX INFO: renamed from: g */
    @Nullable
    public final k80 f158567g;

    /* JADX INFO: renamed from: h */
    public final int f158568h;

    /* JADX INFO: renamed from: i */
    @Nullable
    public final zr0 f158569i;

    /* JADX INFO: renamed from: j */
    final boolean f158570j;

    static {
        new InterfaceC21614fk.a() { // from class: com.yandex.mobile.ads.impl.it2
            @Override // com.yandex.mobile.ads.impl.InterfaceC21614fk.a
            public final InterfaceC21614fk fromBundle(Bundle bundle) {
                return t20.m140938b(bundle);
            }
        };
    }

    private t20(int i3, Throwable th, @Nullable int i4, int i5) {
        this(m140937a(i3, null, null, -1, null, 4), th, i4, i3, null, -1, null, 4, null, SystemClock.elapsedRealtime(), false);
    }

    private t20(Bundle bundle) {
        super(bundle);
        this.f158564d = bundle.getInt(xb1.m142699a(1001), 2);
        this.f158565e = bundle.getString(xb1.m142699a(1002));
        this.f158566f = bundle.getInt(xb1.m142699a(1003), -1);
        Bundle bundle2 = bundle.getBundle(xb1.m142699a(1004));
        this.f158567g = bundle2 == null ? null : (k80) k80.f154436I.fromBundle(bundle2);
        this.f158568h = bundle.getInt(xb1.m142699a(1005), 4);
        this.f158570j = bundle.getBoolean(xb1.m142699a(1006), false);
        this.f158569i = null;
    }

    private t20(String str, @Nullable Throwable th, int i3, int i4, @Nullable String str2, int i5, @Nullable k80 k80Var, int i6, @Nullable ds0.C21498b c21498b, long j3, boolean z2) {
        super(str, th, i3, j3);
        C21988le.m138531a(!z2 || i4 == 1);
        C21988le.m138531a(th != null || i4 == 3);
        this.f158564d = i4;
        this.f158565e = str2;
        this.f158566f = i5;
        this.f158567g = k80Var;
        this.f158568h = i6;
        this.f158569i = c21498b;
        this.f158570j = z2;
    }

    /* JADX INFO: renamed from: a */
    public static t20 m140932a() {
        return new t20(m140937a(3, "Video load error occurred", null, -1, null, 4), null, 1001, 3, null, -1, null, 4, null, SystemClock.elapsedRealtime(), false);
    }

    /* JADX INFO: renamed from: a */
    public static t20 m140933a(IOException iOException, int i3) {
        return new t20(0, iOException, i3, 0);
    }

    /* JADX INFO: renamed from: a */
    public static t20 m140934a(Exception exc, String str, int i3, @Nullable k80 k80Var, int i4, boolean z2, int i5) {
        int i6 = k80Var == null ? 4 : i4;
        return new t20(m140937a(1, null, str, i3, k80Var, i6), exc, i5, 1, str, i3, k80Var, i6, null, SystemClock.elapsedRealtime(), z2);
    }

    @Deprecated
    /* JADX INFO: renamed from: a */
    public static t20 m140935a(IllegalStateException illegalStateException) {
        return new t20(2, illegalStateException, 1000, 0);
    }

    /* JADX INFO: renamed from: a */
    public static t20 m140936a(RuntimeException runtimeException, int i3) {
        return new t20(2, runtimeException, i3, 0);
    }

    /* JADX INFO: renamed from: a */
    private static String m140937a(int i3, @Nullable String str, @Nullable String str2, int i4, @Nullable k80 k80Var, int i5) {
        String string;
        String str3;
        if (i3 == 0) {
            string = "Source error";
        } else if (i3 != 1) {
            string = i3 != 3 ? "Unexpected runtime error" : "Remote error";
        } else {
            StringBuilder sb = new StringBuilder();
            sb.append(str2);
            sb.append(" error, index=");
            sb.append(i4);
            sb.append(", format=");
            sb.append(k80Var);
            sb.append(", format_supported=");
            int i6 = u12.f159069a;
            if (i5 == 0) {
                str3 = "NO";
            } else if (i5 == 1) {
                str3 = "NO_UNSUPPORTED_TYPE";
            } else if (i5 == 2) {
                str3 = "NO_UNSUPPORTED_DRM";
            } else if (i5 == 3) {
                str3 = "NO_EXCEEDS_CAPABILITIES";
            } else {
                if (i5 != 4) {
                    throw new IllegalStateException();
                }
                str3 = "YES";
            }
            sb.append(str3);
            string = sb.toString();
        }
        if (TextUtils.isEmpty(str)) {
            return string;
        }
        return string + ": " + str;
    }

    /* JADX INFO: renamed from: b */
    public static /* synthetic */ t20 m140938b(Bundle bundle) {
        return new t20(bundle);
    }

    @CheckResult
    /* JADX INFO: renamed from: a */
    final t20 m140939a(@Nullable ds0.C21498b c21498b) {
        String message = getMessage();
        int i3 = u12.f159069a;
        return new t20(message, getCause(), this.f160832b, this.f158564d, this.f158565e, this.f158566f, this.f158567g, this.f158568h, c21498b, this.f160833c, this.f158570j);
    }
}
