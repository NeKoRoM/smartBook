package com.applovin.impl;

import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.media.AudioAttributes;
import android.media.AudioFormat;
import android.media.AudioTrack;
import android.provider.Settings;
import com.json.C14170v8;
import java.util.Arrays;

/* JADX INFO: renamed from: com.applovin.impl.n1 */
/* JADX INFO: loaded from: classes14.dex */
public final class C4743n1 {

    /* JADX INFO: renamed from: c */
    public static final C4743n1 f56837c = new C4743n1(new int[]{2}, 8);

    /* JADX INFO: renamed from: d */
    private static final C4743n1 f56838d = new C4743n1(new int[]{2, 5, 6}, 8);

    /* JADX INFO: renamed from: e */
    private static final int[] f56839e = {5, 6, 18, 17, 14, 7, 8};

    /* JADX INFO: renamed from: a */
    private final int[] f56840a;

    /* JADX INFO: renamed from: b */
    private final int f56841b;

    /* JADX INFO: renamed from: com.applovin.impl.n1$a */
    /* JADX INFO: loaded from: classes12.dex */
    private static final class a {
        /* JADX INFO: renamed from: a */
        public static int[] m50201a() {
            AbstractC4283db.a aVarM47270f = AbstractC4283db.m47270f();
            for (int i3 : C4743n1.f56839e) {
                if (AudioTrack.isDirectPlaybackSupported(new AudioFormat.Builder().setChannelMask(12).setEncoding(i3).setSampleRate(48000).build(), new AudioAttributes.Builder().setUsage(1).setContentType(3).setFlags(0).build())) {
                    aVarM47270f.m47277b(Integer.valueOf(i3));
                }
            }
            aVarM47270f.m47277b(2);
            return AbstractC5126tb.m52618a(aVarM47270f.m47276a());
        }
    }

    public C4743n1(int[] iArr, int i3) {
        if (iArr != null) {
            int[] iArrCopyOf = Arrays.copyOf(iArr, iArr.length);
            this.f56840a = iArrCopyOf;
            Arrays.sort(iArrCopyOf);
        } else {
            this.f56840a = new int[0];
        }
        this.f56841b = i3;
    }

    /* JADX INFO: renamed from: a */
    public static C4743n1 m50195a(Context context) {
        return m50196a(context, context.registerReceiver(null, new IntentFilter("android.media.action.HDMI_AUDIO_PLUG")));
    }

    /* JADX INFO: renamed from: a */
    static C4743n1 m50196a(Context context, Intent intent) {
        if (m50198b() && Settings.Global.getInt(context.getContentResolver(), "external_surround_sound_enabled", 0) == 1) {
            return f56838d;
        }
        if (AbstractC5288xp.f60487a < 29 || !AbstractC5288xp.m53987d(context)) {
            return (intent == null || intent.getIntExtra("android.media.extra.AUDIO_PLUG_STATE", 0) == 0) ? f56837c : new C4743n1(intent.getIntArrayExtra("android.media.extra.ENCODINGS"), intent.getIntExtra("android.media.extra.MAX_CHANNEL_COUNT", 8));
        }
        return new C4743n1(a.m50201a(), 8);
    }

    /* JADX INFO: renamed from: b */
    private static boolean m50198b() {
        if (AbstractC5288xp.f60487a >= 17) {
            String str = AbstractC5288xp.f60489c;
            if ("Amazon".equals(str) || "Xiaomi".equals(str)) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: a */
    public boolean m50199a(int i3) {
        return Arrays.binarySearch(this.f56840a, i3) >= 0;
    }

    /* JADX INFO: renamed from: c */
    public int m50200c() {
        return this.f56841b;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C4743n1)) {
            return false;
        }
        C4743n1 c4743n1 = (C4743n1) obj;
        return Arrays.equals(this.f56840a, c4743n1.f56840a) && this.f56841b == c4743n1.f56841b;
    }

    public int hashCode() {
        return this.f56841b + (Arrays.hashCode(this.f56840a) * 31);
    }

    public String toString() {
        return "AudioCapabilities[maxChannelCount=" + this.f56841b + ", supportedEncodings=" + Arrays.toString(this.f56840a) + C14170v8.i.f104248e;
    }
}
