package com.google.android.exoplayer2.audio;

import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.media.AudioDeviceInfo;
import android.media.AudioFormat;
import android.media.AudioManager;
import android.media.AudioTrack;
import android.net.Uri;
import android.provider.Settings;
import android.util.Pair;
import androidx.annotation.DoNotInline;
import androidx.annotation.RequiresApi;
import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.util.Assertions;
import com.google.android.exoplayer2.util.MimeTypes;
import com.google.android.exoplayer2.util.Util;
import com.google.common.collect.ImmutableList;
import com.google.common.collect.ImmutableMap;
import com.google.common.collect.ImmutableSet;
import com.google.common.collect.UnmodifiableIterator;
import com.google.common.primitives.Ints;
import com.json.C14170v8;
import java.util.Arrays;

/* JADX INFO: loaded from: classes2.dex */
@Deprecated
public final class AudioCapabilities {

    /* JADX INFO: renamed from: c */
    public static final AudioCapabilities f74620c = new AudioCapabilities(new int[]{2}, 10);

    /* JADX INFO: renamed from: d */
    private static final ImmutableList f74621d = ImmutableList.m80196C(2, 5, 6);

    /* JADX INFO: renamed from: e */
    private static final ImmutableMap f74622e = new ImmutableMap.Builder().mo80170g(5, 6).mo80170g(17, 6).mo80170g(7, 6).mo80170g(30, 10).mo80170g(18, 6).mo80170g(6, 8).mo80170g(8, 8).mo80170g(14, 8).mo80169d();

    /* JADX INFO: renamed from: a */
    private final int[] f74623a;

    /* JADX INFO: renamed from: b */
    private final int f74624b;

    /* JADX INFO: loaded from: classes4.dex */
    @RequiresApi
    private static final class Api23 {
        @DoNotInline
        /* JADX INFO: renamed from: a */
        private static final ImmutableSet<Integer> m68686a() {
            ImmutableSet.Builder builderMo80316j = new ImmutableSet.Builder().mo80316j(8, 7);
            int i3 = Util.f80617a;
            if (i3 >= 31) {
                builderMo80316j.mo80316j(26, 27);
            }
            if (i3 >= 33) {
                builderMo80316j.mo80186a(30);
            }
            return builderMo80316j.mo80319n();
        }

        @DoNotInline
        /* JADX INFO: renamed from: b */
        public static final boolean m68687b(Context context) {
            AudioDeviceInfo[] devices = ((AudioManager) Assertions.m73586e((AudioManager) context.getSystemService("audio"))).getDevices(2);
            ImmutableSet<Integer> immutableSetM68686a = m68686a();
            for (AudioDeviceInfo audioDeviceInfo : devices) {
                if (immutableSetM68686a.contains(Integer.valueOf(audioDeviceInfo.getType()))) {
                    return true;
                }
            }
            return false;
        }
    }

    /* JADX INFO: loaded from: classes11.dex */
    @RequiresApi
    private static final class Api29 {

        /* JADX INFO: renamed from: a */
        private static final android.media.AudioAttributes f74625a = new android.media.AudioAttributes.Builder().setUsage(1).setContentType(3).setFlags(0).build();

        /* JADX WARN: Multi-variable type inference failed */
        @DoNotInline
        /* JADX INFO: renamed from: a */
        public static ImmutableList<Integer> m68688a() {
            ImmutableList.Builder builderM80202o = ImmutableList.m80202o();
            UnmodifiableIterator it = AudioCapabilities.f74622e.keySet().iterator();
            while (it.hasNext()) {
                Integer num = (Integer) it.next();
                int iIntValue = num.intValue();
                if (Util.f80617a >= 34 || iIntValue != 30) {
                    if (AudioTrack.isDirectPlaybackSupported(new AudioFormat.Builder().setChannelMask(12).setEncoding(iIntValue).setSampleRate(48000).build(), f74625a)) {
                        builderM80202o.mo80186a(num);
                    }
                }
            }
            builderM80202o.mo80186a(2);
            return builderM80202o.m80218m();
        }

        @DoNotInline
        /* JADX INFO: renamed from: b */
        public static int m68689b(int i3, int i4) {
            for (int i5 = 10; i5 > 0; i5--) {
                if (AudioTrack.isDirectPlaybackSupported(new AudioFormat.Builder().setEncoding(i3).setSampleRate(i4).setChannelMask(Util.m73969G(i5)).build(), f74625a)) {
                    return i5;
                }
            }
            return 0;
        }
    }

    public AudioCapabilities(int[] iArr, int i3) {
        if (iArr != null) {
            int[] iArrCopyOf = Arrays.copyOf(iArr, iArr.length);
            this.f74623a = iArrCopyOf;
            Arrays.sort(iArrCopyOf);
        } else {
            this.f74623a = new int[0];
        }
        this.f74624b = i3;
    }

    /* JADX INFO: renamed from: b */
    private static boolean m68677b() {
        if (Util.f80617a >= 17) {
            String str = Util.f80619c;
            if ("Amazon".equals(str) || "Xiaomi".equals(str)) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: c */
    public static AudioCapabilities m68678c(Context context) {
        return m68679d(context, context.registerReceiver(null, new IntentFilter("android.media.action.HDMI_AUDIO_PLUG")));
    }

    /* JADX INFO: renamed from: d */
    static AudioCapabilities m68679d(Context context, Intent intent) {
        int i3 = Util.f80617a;
        if (i3 >= 23 && Api23.m68687b(context)) {
            return f74620c;
        }
        ImmutableSet.Builder builder = new ImmutableSet.Builder();
        if (m68677b() && Settings.Global.getInt(context.getContentResolver(), "external_surround_sound_enabled", 0) == 1) {
            builder.mo80317k(f74621d);
        }
        if (i3 >= 29 && (Util.m74063w0(context) || Util.m74053r0(context))) {
            builder.mo80317k(Api29.m68688a());
            return new AudioCapabilities(Ints.m81720n(builder.mo80319n()), 10);
        }
        if (intent == null || intent.getIntExtra("android.media.extra.AUDIO_PLUG_STATE", 0) != 1) {
            ImmutableSet immutableSetMo80319n = builder.mo80319n();
            return !immutableSetMo80319n.isEmpty() ? new AudioCapabilities(Ints.m81720n(immutableSetMo80319n), 10) : f74620c;
        }
        int[] intArrayExtra = intent.getIntArrayExtra("android.media.extra.ENCODINGS");
        if (intArrayExtra != null) {
            builder.mo80317k(Ints.m81709c(intArrayExtra));
        }
        return new AudioCapabilities(Ints.m81720n(builder.mo80319n()), intent.getIntExtra("android.media.extra.MAX_CHANNEL_COUNT", 10));
    }

    /* JADX INFO: renamed from: e */
    private static int m68680e(int i3) {
        int i4 = Util.f80617a;
        if (i4 <= 28) {
            if (i3 == 7) {
                i3 = 8;
            } else if (i3 == 3 || i3 == 4 || i3 == 5) {
                i3 = 6;
            }
        }
        if (i4 <= 26 && "fugu".equals(Util.f80618b) && i3 == 1) {
            i3 = 2;
        }
        return Util.m73969G(i3);
    }

    /* JADX INFO: renamed from: g */
    static Uri m68681g() {
        if (m68677b()) {
            return Settings.Global.getUriFor("external_surround_sound_enabled");
        }
        return null;
    }

    /* JADX INFO: renamed from: h */
    private static int m68682h(int i3, int i4) {
        return Util.f80617a >= 29 ? Api29.m68689b(i3, i4) : ((Integer) Assertions.m73586e((Integer) f74622e.getOrDefault(Integer.valueOf(i3), 0))).intValue();
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof AudioCapabilities)) {
            return false;
        }
        AudioCapabilities audioCapabilities = (AudioCapabilities) obj;
        return Arrays.equals(this.f74623a, audioCapabilities.f74623a) && this.f74624b == audioCapabilities.f74624b;
    }

    /* JADX INFO: renamed from: f */
    public Pair m68683f(Format format) {
        int iM73769f = MimeTypes.m73769f((String) Assertions.m73586e(format.f73597n), format.f73594k);
        if (!f74622e.containsKey(Integer.valueOf(iM73769f))) {
            return null;
        }
        if (iM73769f == 18 && !m68685j(18)) {
            iM73769f = 6;
        } else if ((iM73769f == 8 && !m68685j(8)) || (iM73769f == 30 && !m68685j(30))) {
            iM73769f = 7;
        }
        if (!m68685j(iM73769f)) {
            return null;
        }
        int iM68682h = format.f73576A;
        if (iM68682h == -1 || iM73769f == 18) {
            int i3 = format.f73577B;
            if (i3 == -1) {
                i3 = 48000;
            }
            iM68682h = m68682h(iM73769f, i3);
        } else if (format.f73597n.equals("audio/vnd.dts.uhd;profile=p2")) {
            if (iM68682h > 10) {
                return null;
            }
        } else if (iM68682h > this.f74624b) {
            return null;
        }
        int iM68680e = m68680e(iM68682h);
        if (iM68680e == 0) {
            return null;
        }
        return Pair.create(Integer.valueOf(iM73769f), Integer.valueOf(iM68680e));
    }

    public int hashCode() {
        return this.f74624b + (Arrays.hashCode(this.f74623a) * 31);
    }

    /* JADX INFO: renamed from: i */
    public boolean m68684i(Format format) {
        return m68683f(format) != null;
    }

    /* JADX INFO: renamed from: j */
    public boolean m68685j(int i3) {
        return Arrays.binarySearch(this.f74623a, i3) >= 0;
    }

    public String toString() {
        return "AudioCapabilities[maxChannelCount=" + this.f74624b + ", supportedEncodings=" + Arrays.toString(this.f74623a) + C14170v8.i.f104248e;
    }
}
