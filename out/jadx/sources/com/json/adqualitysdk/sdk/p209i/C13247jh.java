package com.json.adqualitysdk.sdk.p209i;

import android.app.Activity;
import android.graphics.Color;
import android.graphics.drawable.Drawable;
import android.media.AudioTrack;
import android.os.Handler;
import android.os.Looper;
import android.os.Process;
import android.os.SystemClock;
import android.text.AndroidCharacter;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewConfiguration;
import com.applovin.exoplayer2.common.base.Ascii;
import java.util.HashMap;
import java.util.Map;
import okio.Utf8;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.ironsource.adqualitysdk.sdk.i.jh */
/* JADX INFO: loaded from: classes14.dex */
public final class C13247jh {

    /* JADX INFO: renamed from: ﾒ */
    private static C13247jh f98876;

    /* JADX INFO: renamed from: ﻛ */
    private Map<String, e> f98877;

    /* JADX INFO: renamed from: ｋ */
    private Map<String, e> f98878 = new HashMap();

    /* JADX INFO: renamed from: ﾇ */
    private Handler f98879 = new Handler(Looper.getMainLooper());

    /* JADX INFO: renamed from: com.ironsource.adqualitysdk.sdk.i.jh$e */
    /* JADX INFO: loaded from: classes13.dex */
    public enum e {
        f98890,
        f98893,
        f98891;


        /* JADX INFO: renamed from: ﭴ */
        private static int f98883 = 1;

        /* JADX INFO: renamed from: ﮐ */
        private static byte[] f98884;

        /* JADX INFO: renamed from: ﱟ */
        private static int f98885;

        /* JADX INFO: renamed from: ﱡ */
        private static int f98886;

        /* JADX INFO: renamed from: ﺙ */
        private static short[] f98887;

        /* JADX INFO: renamed from: ﻏ */
        private static int f98888;

        /* JADX INFO: renamed from: ﾇ */
        private static int f98892;

        static {
            m93093();
            f98883 = (f98886 + 97) % 128;
        }

        public static e valueOf(String str) {
            int i3 = f98883 + 39;
            f98886 = i3 % 128;
            int i4 = i3 % 2;
            e eVar = (e) Enum.valueOf(e.class, str);
            if (i4 != 0) {
                int i5 = 66 / 0;
            }
            int i6 = f98886 + 53;
            f98883 = i6 % 128;
            if (i6 % 2 != 0) {
                return eVar;
            }
            throw null;
        }

        /* JADX INFO: renamed from: values, reason: to resolve conflict with enum method */
        public static e[] valuesCustom() {
            int i3 = f98886 + 123;
            f98883 = i3 % 128;
            if (i3 % 2 != 0) {
                return (e[]) values().clone();
            }
            int i4 = 58 / 0;
            return (e[]) values().clone();
        }

        /* JADX INFO: renamed from: ﻛ */
        public static e m93092(String str) {
            f98886 = (f98883 + 65) % 128;
            if (TextUtils.isEmpty(str)) {
                return null;
            }
            int iHashCode = str.hashCode();
            byte b3 = -1;
            if (iHashCode != 3642) {
                if (iHashCode != 96921) {
                    if (iHashCode == 109261 && str.equals(m93094((-1256766598) - (ViewConfiguration.getTouchSlop() >> 8), 402451760 - Color.alpha(0), (AudioTrack.getMinVolume() > 0.0f ? 1 : (AudioTrack.getMinVolume() == 0.0f ? 0 : -1)) - 124, (short) (View.MeasureSpec.getMode(0) - 30), (byte) View.combineMeasuredStates(0, 0)).intern())) {
                        b3 = 0;
                    }
                } else if (str.equals(m93094(Drawable.resolveOpacity(0, 0) - 1256766611, ((Process.getThreadPriority(0) + 20) >> 6) + 402451763, ((Process.getThreadPriority(0) + 20) >> 6) - 124, (short) (AndroidCharacter.getMirror('0') + '\r'), (byte) (ViewConfiguration.getPressedStateDuration() >> 16)).intern())) {
                    f98883 = (f98886 + 11) % 128;
                    b3 = 1;
                }
            } else if (str.equals(m93094((SystemClock.elapsedRealtime() > 0L ? 1 : (SystemClock.elapsedRealtime() == 0L ? 0 : -1)) - 1256766595, (ViewConfiguration.getJumpTapTimeout() >> 16) + 402451766, View.resolveSizeAndState(0, 0, 0) - 124, (short) (View.resolveSizeAndState(0, 0, 0) - 63), (byte) ((-1) - TextUtils.lastIndexOf("", '0', 0, 0))).intern())) {
                f98886 = (f98883 + 37) % 128;
                b3 = 2;
            }
            if (b3 == 0) {
                return f98890;
            }
            if (b3 == 1) {
                return f98893;
            }
            if (b3 != 2) {
                return null;
            }
            return f98891;
        }

        /* JADX INFO: renamed from: ｋ */
        static void m93093() {
            f98892 = -402451760;
            f98885 = 123;
            f98888 = 1256766708;
            f98884 = new byte[]{-120, Ascii.f52484GS, Ascii.f52492US, -120, -69, -42, -121, 57, -119, -56, -48, -46, -106, 89, 56, 100, 65, 57, 87, 82, 85, Utf8.REPLACEMENT_BYTE, 93, 61, 73, 81, 89, 59, 74, -101, 19, -3, Ascii.f52489SI, -9, 7, Ascii.DLE, 3, -13, Ascii.f52484GS, Ascii.f52493VT, -12, Ascii.f52482FF, 1, -5, 32, 8, 8, -5, 2, 17, -7};
        }

        /* JADX INFO: renamed from: ﾒ */
        private static String m93094(int i3, int i4, int i5, short s2, byte b3) {
            String string;
            synchronized (C13271m.f99031) {
                try {
                    StringBuilder sb = new StringBuilder();
                    int i6 = f98885;
                    int i7 = i5 + i6;
                    int i8 = i7 == -1 ? 1 : 0;
                    if (i8 != 0) {
                        byte[] bArr = f98884;
                        i7 = bArr != null ? (byte) (bArr[f98892 + i4] + i6) : (short) (f98887[f98892 + i4] + i6);
                    }
                    if (i7 > 0) {
                        C13271m.f99036 = ((i4 + i7) - 2) + f98892 + i8;
                        C13271m.f99032 = b3;
                        char c3 = (char) (i3 + f98888);
                        C13271m.f99033 = c3;
                        sb.append(c3);
                        C13271m.f99035 = C13271m.f99033;
                        C13271m.f99034 = 1;
                        while (C13271m.f99034 < i7) {
                            byte[] bArr2 = f98884;
                            if (bArr2 != null) {
                                int i9 = C13271m.f99036;
                                C13271m.f99036 = i9 - 1;
                                C13271m.f99033 = (char) (C13271m.f99035 + (((byte) (bArr2[i9] + s2)) ^ C13271m.f99032));
                            } else {
                                short[] sArr = f98887;
                                int i10 = C13271m.f99036;
                                C13271m.f99036 = i10 - 1;
                                C13271m.f99033 = (char) (C13271m.f99035 + (((short) (sArr[i10] + s2)) ^ C13271m.f99032));
                            }
                            sb.append(C13271m.f99033);
                            C13271m.f99035 = C13271m.f99033;
                            C13271m.f99034++;
                        }
                    }
                    string = sb.toString();
                } catch (Throwable th) {
                    throw th;
                }
            }
            return string;
        }
    }

    /* JADX INFO: renamed from: ｋ */
    private synchronized e m93084(Activity activity) {
        if (activity != null) {
            String name = activity.getClass().getName();
            if (m93085().containsKey(name)) {
                return m93085().get(name);
            }
            if (m93088().containsKey(name)) {
                return m93088().get(name);
            }
        }
        return e.m93092(AbstractC13011ao.m90959().mo90966());
    }

    /* JADX INFO: renamed from: ｋ */
    private synchronized Map<String, e> m93085() {
        return new HashMap(this.f98878);
    }

    /* JADX INFO: renamed from: ﾇ */
    public static synchronized C13247jh m93087() {
        try {
            if (f98876 == null) {
                f98876 = new C13247jh();
            }
        } catch (Throwable th) {
            throw th;
        }
        return f98876;
    }

    /* JADX INFO: renamed from: ﾒ */
    private synchronized Map<String, e> m93088() {
        try {
            if (this.f98877 == null) {
                this.f98877 = new HashMap();
                JSONObject jSONObjectMo90965 = AbstractC13011ao.m90959().mo90965();
                if (jSONObjectMo90965 != null) {
                    this.f98877 = C13263jx.m93197(jSONObjectMo90965, new C13263jx.e<e>() { // from class: com.ironsource.adqualitysdk.sdk.i.jh.5
                        @Override // com.json.adqualitysdk.sdk.p209i.C13263jx.e
                        /* JADX INFO: renamed from: ｋ */
                        public final /* synthetic */ e mo91014(JSONObject jSONObject, String str) {
                            return e.m93092(jSONObject.optString(str));
                        }
                    });
                }
            }
        } catch (Throwable th) {
            throw th;
        }
        return this.f98877;
    }

    /* JADX INFO: renamed from: ﾇ */
    public final synchronized boolean m93089(Activity activity) {
        return e.f98893 == m93084(activity);
    }

    /* JADX INFO: renamed from: ﾒ */
    public final synchronized void m93090(final String str, final e eVar) {
        this.f98879.post(new AbstractRunnableC13227io() { // from class: com.ironsource.adqualitysdk.sdk.i.jh.3
            @Override // com.json.adqualitysdk.sdk.p209i.AbstractRunnableC13227io
            /* JADX INFO: renamed from: ｋ */
            public final void mo90808() {
                synchronized (C13247jh.this) {
                    C13247jh.this.f98878.put(str, eVar);
                }
            }
        });
    }

    /* JADX INFO: renamed from: ﾒ */
    public final synchronized boolean m93091(Activity activity) {
        return e.f98891 == m93084(activity);
    }
}
