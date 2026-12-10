package com.p346my.target;

import android.content.Context;

/* JADX INFO: renamed from: com.my.target.f9 */
/* JADX INFO: loaded from: classes6.dex */
public abstract class AbstractC17795f9 {

    /* JADX INFO: renamed from: a */
    public static int f128108a;

    static {
        if (AbstractC17825h5.m116918a()) {
            f128108a |= 2;
        }
        if (m116796b()) {
            f128108a |= 1;
        }
    }

    /* JADX INFO: renamed from: a */
    public static int m116791a() {
        return f128108a;
    }

    /* JADX INFO: renamed from: a */
    public static void m116793a(boolean z2) {
        f128108a = z2 ? f128108a | 16 : f128108a & (-17);
    }

    /* JADX INFO: renamed from: b */
    public static void m116794b(final Context context) {
        AbstractC17733c0.m116552d(new Runnable() { // from class: com.my.target.ac
            @Override // java.lang.Runnable
            public final void run() {
                C17702a8.m116432a(context).m116440b(AbstractC17795f9.f128108a);
            }
        });
    }

    /* JADX INFO: renamed from: b */
    public static void m116795b(boolean z2) {
        f128108a = z2 ? f128108a | 32 : f128108a & (-33);
    }

    /* JADX INFO: renamed from: b */
    public static boolean m116796b() {
        try {
            try {
                Class.forName("com.unity3d.player.UnityPlayerActivity");
                return true;
            } catch (Throwable unused) {
                return false;
            }
        } catch (Throwable unused2) {
            Runtime.getRuntime().loadLibrary("unity");
            return true;
        }
    }

    /* JADX INFO: renamed from: c */
    public static void m116797c() {
        f128108a |= 8;
    }

    /* JADX INFO: renamed from: d */
    public static void m116798d() {
        f128108a |= 4;
    }

    /* JADX INFO: renamed from: e */
    public static void m116799e() {
        f128108a |= 64;
    }

    /* JADX INFO: renamed from: f */
    public static void m116800f() {
        f128108a |= 128;
    }

    /* JADX INFO: renamed from: g */
    public static void m116801g() {
        f128108a &= -3;
    }
}
