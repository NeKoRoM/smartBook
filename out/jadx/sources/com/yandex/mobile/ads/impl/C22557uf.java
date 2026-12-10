package com.yandex.mobile.ads.impl;

import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.media.AudioAttributes;
import android.media.AudioFormat;
import android.media.AudioTrack;
import android.provider.Settings;
import android.util.Pair;
import androidx.annotation.DoNotInline;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import com.json.C14170v8;
import java.util.Arrays;
import java.util.Iterator;

/* JADX INFO: renamed from: com.yandex.mobile.ads.impl.uf */
/* JADX INFO: loaded from: classes14.dex */
public final class C22557uf {

    /* JADX INFO: renamed from: c */
    private static final C22627vf f159194c = gg1.m136689a();

    /* JADX INFO: renamed from: d */
    public static final C22557uf f159195d = new C22557uf(new int[]{2}, 8);

    /* JADX INFO: renamed from: e */
    private static final C22557uf f159196e = new C22557uf(new int[]{2, 5, 6}, 8);

    /* JADX INFO: renamed from: f */
    private static final zf0<Integer, Integer> f159197f = new zf0.C22888a().m143550a(5, 6).m143550a(17, 6).m143550a(7, 6).m143550a(18, 6).m143550a(6, 8).m143550a(8, 8).m143550a(14, 8).m143551a();

    /* JADX INFO: renamed from: a */
    private final int[] f159198a;

    /* JADX INFO: renamed from: b */
    private final int f159199b;

    /* JADX INFO: renamed from: com.yandex.mobile.ads.impl.uf$a */
    /* JADX INFO: loaded from: classes8.dex */
    @RequiresApi
    private static final class a {

        /* JADX INFO: renamed from: a */
        private static final AudioAttributes f159200a = new AudioAttributes.Builder().setUsage(1).setContentType(3).setFlags(0).build();

        @DoNotInline
        /* JADX INFO: renamed from: a */
        public static int m141406a(int i3, int i4) {
            for (int i5 = 8; i5 > 0; i5--) {
                if (AudioTrack.isDirectPlaybackSupported(new AudioFormat.Builder().setEncoding(i3).setSampleRate(i4).setChannelMask(u12.m141275a(i5)).build(), f159200a)) {
                    return i5;
                }
            }
            return 0;
        }

        @DoNotInline
        /* JADX INFO: renamed from: a */
        public static int[] m141407a() {
            int i3 = yf0.f161414d;
            yf0.C22831a c22831a = new yf0.C22831a();
            Iterator it = C22557uf.f159197f.keySet().iterator();
            while (it.hasNext()) {
                Integer num = (Integer) it.next();
                if (AudioTrack.isDirectPlaybackSupported(new AudioFormat.Builder().setChannelMask(12).setEncoding(num.intValue()).setSampleRate(48000).build(), f159200a)) {
                    c22831a.m142412b(num);
                }
            }
            c22831a.m142412b((Object) 2);
            return sl0.m140782a(c22831a.m143227a());
        }
    }

    public C22557uf(@Nullable int[] iArr, int i3) {
        if (iArr != null) {
            int[] iArrCopyOf = Arrays.copyOf(iArr, iArr.length);
            this.f159198a = iArrCopyOf;
            Arrays.sort(iArrCopyOf);
        } else {
            this.f159198a = new int[0];
        }
        this.f159199b = i3;
    }

    /* JADX INFO: renamed from: a */
    public static C22557uf m141403a(Context context) {
        Intent intentRegisterReceiver = context.registerReceiver(null, new IntentFilter("android.media.action.HDMI_AUDIO_PLUG"));
        int i3 = u12.f159069a;
        if (i3 >= 17) {
            C22627vf c22627vf = f159194c;
            String strM141995a = c22627vf.m141995a();
            String str = u12.f159071c;
            if ((strM141995a.equals(str) || c22627vf.m141997c().equals(str)) && Settings.Global.getInt(context.getContentResolver(), "external_surround_sound_enabled", 0) == 1) {
                return f159196e;
            }
        }
        if (i3 < 29 || (!u12.m141321d(context) && (i3 < 23 || !context.getPackageManager().hasSystemFeature("android.hardware.type.automotive")))) {
            return (intentRegisterReceiver == null || intentRegisterReceiver.getIntExtra("android.media.extra.AUDIO_PLUG_STATE", 0) == 0) ? f159195d : new C22557uf(intentRegisterReceiver.getIntArrayExtra("android.media.extra.ENCODINGS"), intentRegisterReceiver.getIntExtra("android.media.extra.MAX_CHANNEL_COUNT", 8));
        }
        return new C22557uf(a.m141407a(), 8);
    }

    /* JADX WARN: Code duplicated, block: B:47:0x008b  */
    @Nullable
    /* JADX INFO: renamed from: a */
    public final Pair<Integer, Integer> m141405a(k80 k80Var) {
        String str = k80Var.f154455m;
        str.getClass();
        int iM142841b = xv0.m142841b(str, k80Var.f154452j);
        zf0<Integer, Integer> zf0Var = f159197f;
        if (!zf0Var.containsKey(Integer.valueOf(iM142841b))) {
            return null;
        }
        int i3 = 6;
        if (iM142841b == 18 && Arrays.binarySearch(this.f159198a, 18) < 0) {
            iM142841b = 6;
        } else if (iM142841b == 8 && Arrays.binarySearch(this.f159198a, 8) < 0) {
            iM142841b = 7;
        }
        if (Arrays.binarySearch(this.f159198a, iM142841b) < 0) {
            return null;
        }
        int iIntValue = k80Var.f154468z;
        if (iIntValue == -1 || iM142841b == 18) {
            int i4 = k80Var.f154437A;
            if (i4 == -1) {
                i4 = 48000;
            }
            if (u12.f159069a >= 29) {
                iIntValue = a.m141406a(iM142841b, i4);
            } else {
                Integer num = zf0Var.get(Integer.valueOf(iM142841b));
                iIntValue = (num != null ? num : 0).intValue();
            }
        } else if (iIntValue > this.f159199b) {
            return null;
        }
        int i5 = u12.f159069a;
        if (i5 > 28) {
            i3 = iIntValue;
        } else if (iIntValue == 7) {
            i3 = 8;
        } else if (iIntValue != 3 && iIntValue != 4 && iIntValue != 5) {
            i3 = iIntValue;
        }
        if (i5 <= 26 && f159194c.m141996b().equals(u12.f159070b) && i3 == 1) {
            i3 = 2;
        }
        int iM141275a = u12.m141275a(i3);
        if (iM141275a == 0) {
            return null;
        }
        return Pair.create(Integer.valueOf(iM142841b), Integer.valueOf(iM141275a));
    }

    public final boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C22557uf)) {
            return false;
        }
        C22557uf c22557uf = (C22557uf) obj;
        return Arrays.equals(this.f159198a, c22557uf.f159198a) && this.f159199b == c22557uf.f159199b;
    }

    public final int hashCode() {
        return (Arrays.hashCode(this.f159198a) * 31) + this.f159199b;
    }

    public final String toString() {
        return "AudioCapabilities[maxChannelCount=" + this.f159199b + ", supportedEncodings=" + Arrays.toString(this.f159198a) + C14170v8.i.f104248e;
    }
}
