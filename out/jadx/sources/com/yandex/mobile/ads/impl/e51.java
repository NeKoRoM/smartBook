package com.yandex.mobile.ads.impl;

import android.media.MediaCodec;
import android.media.ResourceBusyException;
import android.os.Build;
import androidx.media3.exoplayer.analytics.AbstractC2665q3;
import com.monetization.ads.exo.drm.InterfaceC17575e;
import javax.net.ssl.SSLHandshakeException;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
@SourceDebugExtension
public final class e51 {
    /* JADX WARN: Code duplicated, block: B:44:0x008e  */
    /* JADX INFO: renamed from: a */
    private static c52.EnumC21389a m135696a(Throwable th) {
        c52.EnumC21389a enumC21389a;
        c52.EnumC21389a enumC21389a2;
        boolean z2;
        if (th instanceof xb1) {
            Throwable cause = th.getCause();
            if (cause == null || !(((z2 = cause instanceof MediaCodec.CodecException)) || (cause instanceof IllegalStateException) || (cause instanceof IllegalArgumentException))) {
                enumC21389a2 = null;
            } else {
                StackTraceElement[] stackTrace = cause.getStackTrace();
                Intrinsics.m151741g(stackTrace);
                if (!(stackTrace.length == 0) && stackTrace[0].isNativeMethod() && Intrinsics.m151739e(stackTrace[0].getClassName(), "android.media.MediaCodec")) {
                    String methodName = stackTrace[0].getMethodName();
                    if (methodName == null) {
                        methodName = "";
                    }
                    if (Intrinsics.m151739e(methodName, "native_dequeueOutputBuffer")) {
                        enumC21389a2 = c52.EnumC21389a.f150785b;
                    } else if (Intrinsics.m151739e(methodName, "native_dequeueInputBuffer")) {
                        enumC21389a2 = c52.EnumC21389a.f150786c;
                    } else if (Intrinsics.m151739e(methodName, "native_stop")) {
                        enumC21389a2 = c52.EnumC21389a.f150787d;
                    } else if (Intrinsics.m151739e(methodName, "native_setSurface")) {
                        enumC21389a2 = c52.EnumC21389a.f150788e;
                    } else if (Intrinsics.m151739e(methodName, "releaseOutputBuffer")) {
                        enumC21389a2 = c52.EnumC21389a.f150789f;
                    } else if (Intrinsics.m151739e(methodName, "native_queueSecureInputBuffer")) {
                        enumC21389a2 = c52.EnumC21389a.f150790g;
                    } else if (z2) {
                        enumC21389a2 = c52.EnumC21389a.f150791h;
                    } else {
                        enumC21389a2 = null;
                    }
                } else {
                    enumC21389a2 = null;
                }
            }
            if (enumC21389a2 != null) {
                return enumC21389a2;
            }
            Throwable cause2 = th.getCause();
            c52.EnumC21389a enumC21389aM135696a = cause2 != null ? m135696a(cause2) : null;
            if (enumC21389aM135696a != null) {
                return enumC21389aM135696a;
            }
            enumC21389a = c52.EnumC21389a.f150782E;
        } else if (th instanceof ve0) {
            enumC21389a = c52.EnumC21389a.f150793j;
        } else if (th instanceof br0.C21363b) {
            enumC21389a = c52.EnumC21389a.f150794k;
        } else if (th instanceof vq0.C22647b) {
            enumC21389a = c52.EnumC21389a.f150795l;
        } else if (th instanceof MediaCodec.CryptoException) {
            enumC21389a = c52.EnumC21389a.f150798o;
        } else if (th instanceof InterfaceC17575e.a) {
            Throwable cause3 = ((InterfaceC17575e.a) th).getCause();
            if (cause3 == null) {
                enumC21389a = c52.EnumC21389a.f150800q;
            } else if ((Build.VERSION.SDK_INT < 23 || !AbstractC2665q3.m34502a(cause3)) && !(cause3 instanceof ResourceBusyException)) {
                enumC21389a = ((cause3 instanceof MediaCodec.CryptoException) || (cause3 instanceof km0)) ? c52.EnumC21389a.f150798o : c52.EnumC21389a.f150800q;
            } else {
                enumC21389a = c52.EnumC21389a.f150799p;
            }
        } else if (th instanceof pd0) {
            int i3 = ((pd0) th).f156681e;
            if (i3 == 401) {
                enumC21389a = c52.EnumC21389a.f150802s;
            } else if (i3 != 403) {
                enumC21389a = i3 != 404 ? c52.EnumC21389a.f150805v : c52.EnumC21389a.f150804u;
            } else {
                enumC21389a = c52.EnumC21389a.f150803t;
            }
        } else if (th instanceof nd0) {
            enumC21389a = ((nd0) th).getCause() instanceof SSLHandshakeException ? c52.EnumC21389a.f150806w : c52.EnumC21389a.f150807x;
        } else if (th instanceof ga1) {
            enumC21389a = c52.EnumC21389a.f150808y;
        } else if (th instanceof rn0.C22389g) {
            enumC21389a = c52.EnumC21389a.f150809z;
        } else if ((th instanceof InterfaceC22887zf.a) || (th instanceof InterfaceC22887zf.b) || (th instanceof C22410rw.h)) {
            enumC21389a = c52.EnumC21389a.f150778A;
        } else if (th instanceof mw1) {
            enumC21389a = c52.EnumC21389a.f150779B;
        } else {
            enumC21389a = ((th instanceof InterfaceC22134nk.a) || (th instanceof C22322qk.a)) ? c52.EnumC21389a.f150780C : c52.EnumC21389a.f150783F;
        }
        return enumC21389a;
    }

    @NotNull
    /* JADX INFO: renamed from: a */
    public static c52 m135697a(@NotNull t20 throwable) {
        Intrinsics.m151744j(throwable, "throwable");
        return new c52(m135696a((Throwable) throwable), throwable);
    }
}
