package com.google.android.gms.internal.auth;

import android.content.Context;
import android.os.Build;
import android.os.Process;
import android.os.UserManager;
import android.util.Log;
import androidx.annotation.ChecksSdkIntAtLeast;
import androidx.annotation.GuardedBy;

/* JADX INFO: loaded from: classes3.dex */
public final class zzcc {

    @GuardedBy
    private static UserManager zza;
    private static volatile boolean zzb = !zzb();

    private zzcc() {
    }

    /* JADX WARN: Code duplicated, block: B:33:0x0054 A[Catch: all -> 0x0015, TryCatch #0 {all -> 0x0015, blocks: (B:9:0x000f, B:11:0x0013, B:18:0x001d, B:20:0x0021, B:21:0x002b, B:35:0x0058, B:36:0x005a, B:24:0x0031, B:26:0x0037, B:33:0x0054, B:31:0x0046), top: B:42:0x000f, inners: #1 }] */
    /* JADX WARN: Code duplicated, block: B:35:0x0058 A[Catch: all -> 0x0015, TryCatch #0 {all -> 0x0015, blocks: (B:9:0x000f, B:11:0x0013, B:18:0x001d, B:20:0x0021, B:21:0x002b, B:35:0x0058, B:36:0x005a, B:24:0x0031, B:26:0x0037, B:33:0x0054, B:31:0x0046), top: B:42:0x000f, inners: #1 }] */
    /* JADX WARN: Code duplicated, block: B:38:0x005d A[RETURN] */
    public static boolean zza(Context context) {
        boolean z2;
        if (zzb() && !zzb) {
            synchronized (zzcc.class) {
                try {
                    if (!zzb) {
                        int i3 = 1;
                        while (true) {
                            if (i3 <= 2) {
                                if (zza == null) {
                                    zza = (UserManager) context.getSystemService(UserManager.class);
                                }
                                UserManager userManager = zza;
                                if (userManager == null) {
                                    z2 = true;
                                } else {
                                    try {
                                        z2 = userManager.isUserUnlocked() || !userManager.isUserRunning(Process.myUserHandle());
                                        if (z2) {
                                            zza = null;
                                        }
                                    } catch (NullPointerException e3) {
                                        Log.w("DirectBootUtils", "Failed to check if user is unlocked.", e3);
                                        zza = null;
                                        i3++;
                                    }
                                }
                                if (z2) {
                                    zzb = true;
                                }
                                if (!z2) {
                                    return true;
                                }
                            }
                            if (z2) {
                                zza = null;
                            }
                            if (z2) {
                                zzb = true;
                            }
                            if (!z2) {
                                return true;
                            }
                        }
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return false;
    }

    @ChecksSdkIntAtLeast
    public static boolean zzb() {
        return Build.VERSION.SDK_INT >= 24;
    }
}
