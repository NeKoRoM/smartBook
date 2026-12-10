package androidx.media3.exoplayer.audio;

import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.media.AudioAttributes;
import android.media.AudioDeviceInfo;
import android.media.AudioFormat;
import android.media.AudioManager;
import android.media.AudioTrack;
import android.net.Uri;
import android.provider.Settings;
import android.util.Pair;
import androidx.annotation.DoNotInline;
import androidx.annotation.RequiresApi;
import androidx.media3.common.Format;
import androidx.media3.common.MimeTypes;
import androidx.media3.common.util.Assertions;
import androidx.media3.common.util.UnstableApi;
import androidx.media3.common.util.Util;
import com.google.common.collect.ImmutableList;
import com.google.common.collect.ImmutableMap;
import com.google.common.collect.ImmutableSet;
import com.google.common.collect.UnmodifiableIterator;
import com.google.common.primitives.Ints;
import com.json.C14170v8;
import java.util.Arrays;

/* JADX INFO: loaded from: classes12.dex */
@UnstableApi
public final class AudioCapabilities {

    /* JADX INFO: renamed from: c */
    public static final AudioCapabilities f41186c = new AudioCapabilities(new int[]{2}, 10);

    /* JADX INFO: renamed from: d */
    private static final ImmutableList f41187d = ImmutableList.m80196C(2, 5, 6);

    /* JADX INFO: renamed from: e */
    private static final ImmutableMap f41188e = new ImmutableMap.Builder().mo80170g(5, 6).mo80170g(17, 6).mo80170g(7, 6).mo80170g(30, 10).mo80170g(18, 6).mo80170g(6, 8).mo80170g(8, 8).mo80170g(14, 8).mo80169d();

    /* JADX INFO: renamed from: a */
    private final int[] f41189a;

    /* JADX INFO: renamed from: b */
    private final int f41190b;

    /* JADX INFO: loaded from: classes4.dex */
    @RequiresApi
    private static final class Api23 {
        @DoNotInline
        /* JADX INFO: renamed from: a */
        private static final ImmutableSet<Integer> m34533a() {
            ImmutableSet.Builder builderMo80316j = new ImmutableSet.Builder().mo80316j(8, 7);
            int i3 = Util.f39943a;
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
        public static final boolean m34534b(Context context) {
            AudioDeviceInfo[] devices = ((AudioManager) Assertions.m32644e((AudioManager) context.getSystemService("audio"))).getDevices(2);
            ImmutableSet<Integer> immutableSetM34533a = m34533a();
            for (AudioDeviceInfo audioDeviceInfo : devices) {
                if (immutableSetM34533a.contains(Integer.valueOf(audioDeviceInfo.getType()))) {
                    return true;
                }
            }
            return false;
        }
    }

    /* JADX INFO: loaded from: classes10.dex */
    @RequiresApi
    private static final class Api29 {

        /* JADX INFO: renamed from: a */
        private static final AudioAttributes f41191a = new AudioAttributes.Builder().setUsage(1).setContentType(3).setFlags(0).build();

        /* JADX WARN: Multi-variable type inference failed */
        @DoNotInline
        /* JADX INFO: renamed from: a */
        public static ImmutableList<Integer> m34535a() {
            ImmutableList.Builder builderM80202o = ImmutableList.m80202o();
            UnmodifiableIterator it = AudioCapabilities.f41188e.keySet().iterator();
            while (it.hasNext()) {
                Integer num = (Integer) it.next();
                int iIntValue = num.intValue();
                if (Util.f39943a >= Util.m32935G(iIntValue) && AudioTrack.isDirectPlaybackSupported(new AudioFormat.Builder().setChannelMask(12).setEncoding(iIntValue).setSampleRate(48000).build(), f41191a)) {
                    builderM80202o.mo80186a(num);
                }
            }
            builderM80202o.mo80186a(2);
            return builderM80202o.m80218m();
        }

        @DoNotInline
        /* JADX INFO: renamed from: b */
        public static int m34536b(int i3, int i4) {
            for (int i5 = 10; i5 > 0; i5--) {
                int iM32939I = Util.m32939I(i5);
                if (iM32939I != 0 && AudioTrack.isDirectPlaybackSupported(new AudioFormat.Builder().setEncoding(i3).setSampleRate(i4).setChannelMask(iM32939I).build(), f41191a)) {
                    return i5;
                }
            }
            return 0;
        }
    }

    public AudioCapabilities(int[] iArr, int i3) {
        if (iArr != null) {
            int[] iArrCopyOf = Arrays.copyOf(iArr, iArr.length);
            this.f41189a = iArrCopyOf;
            Arrays.sort(iArrCopyOf);
        } else {
            this.f41189a = new int[0];
        }
        this.f41190b = i3;
    }

    /* JADX INFO: renamed from: b */
    private static boolean m34524b() {
        if (Util.f39943a >= 17) {
            String str = Util.f39945c;
            if ("Amazon".equals(str) || "Xiaomi".equals(str)) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: c */
    public static AudioCapabilities m34525c(Context context) {
        return m34526d(context, context.registerReceiver(null, new IntentFilter("android.media.action.HDMI_AUDIO_PLUG")));
    }

    /* JADX INFO: renamed from: d */
    static AudioCapabilities m34526d(Context context, Intent intent) {
        int i3 = Util.f39943a;
        if (i3 >= 23 && Api23.m34534b(context)) {
            return f41186c;
        }
        ImmutableSet.Builder builder = new ImmutableSet.Builder();
        if (m34524b() && Settings.Global.getInt(context.getContentResolver(), "external_surround_sound_enabled", 0) == 1) {
            builder.mo80317k(f41187d);
        }
        if (i3 >= 29 && (Util.m32924A0(context) || Util.m33031u0(context))) {
            builder.mo80317k(Api29.m34535a());
            return new AudioCapabilities(Ints.m81720n(builder.mo80319n()), 10);
        }
        if (intent == null || intent.getIntExtra("android.media.extra.AUDIO_PLUG_STATE", 0) != 1) {
            ImmutableSet immutableSetMo80319n = builder.mo80319n();
            return !immutableSetMo80319n.isEmpty() ? new AudioCapabilities(Ints.m81720n(immutableSetMo80319n), 10) : f41186c;
        }
        int[] intArrayExtra = intent.getIntArrayExtra("android.media.extra.ENCODINGS");
        if (intArrayExtra != null) {
            builder.mo80317k(Ints.m81709c(intArrayExtra));
        }
        return new AudioCapabilities(Ints.m81720n(builder.mo80319n()), intent.getIntExtra("android.media.extra.MAX_CHANNEL_COUNT", 10));
    }

    /* JADX INFO: renamed from: e */
    private static int m34527e(int i3) {
        int i4 = Util.f39943a;
        if (i4 <= 28) {
            if (i3 == 7) {
                i3 = 8;
            } else if (i3 == 3 || i3 == 4 || i3 == 5) {
                i3 = 6;
            }
        }
        if (i4 <= 26 && "fugu".equals(Util.f39944b) && i3 == 1) {
            i3 = 2;
        }
        return Util.m32939I(i3);
    }

    /* JADX INFO: renamed from: g */
    static Uri m34528g() {
        if (m34524b()) {
            return Settings.Global.getUriFor("external_surround_sound_enabled");
        }
        return null;
    }

    /* JADX INFO: renamed from: h */
    private static int m34529h(int i3, int i4) {
        return Util.f39943a >= 29 ? Api29.m34536b(i3, i4) : ((Integer) Assertions.m32644e((Integer) f41188e.getOrDefault(Integer.valueOf(i3), 0))).intValue();
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof AudioCapabilities)) {
            return false;
        }
        AudioCapabilities audioCapabilities = (AudioCapabilities) obj;
        return Arrays.equals(this.f41189a, audioCapabilities.f41189a) && this.f41190b == audioCapabilities.f41190b;
    }

    /* JADX INFO: renamed from: f */
    public Pair m34530f(Format format) {
        int iM32118f = MimeTypes.m32118f((String) Assertions.m32644e(format.f38947n), format.f38944k);
        if (!f41188e.containsKey(Integer.valueOf(iM32118f))) {
            return null;
        }
        if (iM32118f == 18 && !m34532j(18)) {
            iM32118f = 6;
        } else if ((iM32118f == 8 && !m34532j(8)) || (iM32118f == 30 && !m34532j(30))) {
            iM32118f = 7;
        }
        if (!m34532j(iM32118f)) {
            return null;
        }
        int iM34529h = format.f38925A;
        if (iM34529h == -1 || iM32118f == 18) {
            int i3 = format.f38926B;
            if (i3 == -1) {
                i3 = 48000;
            }
            iM34529h = m34529h(iM32118f, i3);
        } else if (format.f38947n.equals("audio/vnd.dts.uhd;profile=p2")) {
            if (iM34529h > 10) {
                return null;
            }
        } else if (iM34529h > this.f41190b) {
            return null;
        }
        int iM34527e = m34527e(iM34529h);
        if (iM34527e == 0) {
            return null;
        }
        return Pair.create(Integer.valueOf(iM32118f), Integer.valueOf(iM34527e));
    }

    public int hashCode() {
        return this.f41190b + (Arrays.hashCode(this.f41189a) * 31);
    }

    /* JADX INFO: renamed from: i */
    public boolean m34531i(Format format) {
        return m34530f(format) != null;
    }

    /* JADX INFO: renamed from: j */
    public boolean m34532j(int i3) {
        return Arrays.binarySearch(this.f41189a, i3) >= 0;
    }

    public String toString() {
        return "AudioCapabilities[maxChannelCount=" + this.f41190b + ", supportedEncodings=" + Arrays.toString(this.f41189a) + C14170v8.i.f104248e;
    }
}
