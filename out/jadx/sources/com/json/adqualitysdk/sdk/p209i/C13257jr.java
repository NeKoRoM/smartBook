package com.json.adqualitysdk.sdk.p209i;

import android.graphics.Color;
import android.graphics.drawable.Drawable;
import android.media.AudioTrack;
import android.media.MediaPlayer;
import android.os.Process;
import android.os.SystemClock;
import android.text.AndroidCharacter;
import android.text.TextUtils;
import android.util.TypedValue;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.widget.VideoView;
import com.json.InterfaceC13347c3;
import java.lang.reflect.Field;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import okhttp3.internal.http2.Settings;

/* JADX INFO: renamed from: com.ironsource.adqualitysdk.sdk.i.jr */
/* JADX INFO: loaded from: classes2.dex */
public final class C13257jr {

    /* JADX INFO: renamed from: ﭖ */
    private static int f98936 = 0;

    /* JADX INFO: renamed from: ﭴ */
    private static long f98937 = 0;

    /* JADX INFO: renamed from: ﭸ */
    private static char f98938 = 46988;

    /* JADX INFO: renamed from: ﮉ */
    private static int f98939 = 1;

    /* JADX INFO: renamed from: ﮌ */
    private static int f98940 = 0;

    /* JADX INFO: renamed from: ﮐ */
    private static char f98941 = 24032;

    /* JADX INFO: renamed from: ﱟ */
    private static char f98942 = 13866;

    /* JADX INFO: renamed from: ﱡ */
    private static char f98943 = 34642;

    /* JADX INFO: renamed from: ﺙ */
    private static char f98944 = 12078;

    /* JADX INFO: renamed from: ﻏ */
    private static Field f98945;

    /* JADX INFO: renamed from: ﻐ */
    private static Field f98946;

    /* JADX INFO: renamed from: ﻛ */
    private static Class f98947;

    /* JADX INFO: renamed from: ｋ */
    private static Field f98948;

    /* JADX INFO: renamed from: ﾇ */
    private static Object f98949;

    /* JADX INFO: renamed from: ﾒ */
    private static Field f98950;

    /* JADX INFO: renamed from: ﻐ */
    public static View.OnTouchListener m93135(View view) {
        try {
            Object objM93137 = m93137(view);
            if (objM93137 == null) {
                return null;
            }
            Class<?> cls = objM93137.getClass();
            synchronized (C13255jp.class) {
                try {
                    if (f98945 == null) {
                        f98945 = m93140(cls, m93139("삲\uea10훡ɺ뻪\u192c훋⋯뿧邱쑑적ꅁ\uece1䫟跠", 15 - ((byte) KeyEvent.getModifierMetaStateMask())).intern());
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
            return (View.OnTouchListener) f98945.get(objM93137);
        } catch (Exception unused) {
            return null;
        }
    }

    /* JADX INFO: renamed from: ﻛ */
    public static MediaPlayer m93136(VideoView videoView) {
        f98939 = (f98940 + 17) % 128;
        try {
            Field fieldM93140 = m93140(VideoView.class, m93139("챓ⓠ輕摡妱│鹖\uef9c塱ꄱ䫟跠", 11 - TextUtils.lastIndexOf("", '0', 0, 0)).intern());
            if (fieldM93140 != null) {
                return (MediaPlayer) fieldM93140.get(videoView);
            }
            f98940 = (f98939 + 73) % 128;
            return null;
        } catch (Exception e3) {
            C13262jw.m93190(m93139("ᗜꥋꏕ莙힜ﯴ䲿듂閥⮄⭞䷃", 12 - (TypedValue.complexToFloat(0) > 0.0f ? 1 : (TypedValue.complexToFloat(0) == 0.0f ? 0 : -1))).intern(), m93139("䫟跠耿不\ude4c⫑\ue3fb䵨䠧\u1ae9⢊쏓\ue96a龁碂\ue1da堩瞀抧\ue86c抚\uf33d蒍덊", 23 - TextUtils.getOffsetAfter("", 0)).intern(), (Throwable) e3, false);
            return null;
        }
    }

    /* JADX INFO: renamed from: ﻛ */
    private static Object m93137(View view) {
        try {
            synchronized (C13255jp.class) {
                try {
                    if (f98950 == null) {
                        f98950 = m93140(View.class, m93143("\u0000\u0000\u0000\u0000", "裒\ua8cbᝤ༠歰↕柞᱃\uf4cb鶒깃廃ሺ", "骶\ue2e9몧ﻪ", (char) (60090 - (ViewConfiguration.getKeyRepeatTimeout() >> 16)), (-1478301286) - (ViewConfiguration.getScrollBarFadeDuration() >> 16)).intern());
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
            return f98950.get(view);
        } catch (Exception unused) {
            return null;
        }
    }

    /* JADX INFO: renamed from: ﻛ */
    public static void m93138(View view, ViewOnTouchListenerC13189hd.e eVar) {
        f98939 = (f98940 + 43) % 128;
        View.OnTouchListener onTouchListenerM93135 = m93135(view);
        if (!(onTouchListenerM93135 instanceof ViewOnTouchListenerC13189hd)) {
            view.setOnTouchListener(new ViewOnTouchListenerC13189hd(onTouchListenerM93135, eVar));
        }
        f98940 = (f98939 + InterfaceC13347c3.d.b.f99518i) % 128;
    }

    /* JADX INFO: renamed from: ｋ */
    private static String m93139(String str, int i3) {
        String str2;
        Object charArray = str;
        if (str != null) {
            charArray = str.toCharArray();
        }
        char[] cArr = (char[]) charArray;
        synchronized (C13265k.f98996) {
            try {
                char[] cArr2 = new char[cArr.length];
                C13265k.f98995 = 0;
                char[] cArr3 = new char[2];
                while (true) {
                    int i4 = C13265k.f98995;
                    if (i4 < cArr.length) {
                        cArr3[0] = cArr[i4];
                        cArr3[1] = cArr[i4 + 1];
                        int i5 = 58224;
                        for (int i6 = 0; i6 < 16; i6++) {
                            char c3 = cArr3[1];
                            char c4 = cArr3[0];
                            char c5 = (char) (c3 - (((c4 + i5) ^ ((c4 << 4) + f98941)) ^ ((c4 >>> 5) + f98943)));
                            cArr3[1] = c5;
                            cArr3[0] = (char) (c4 - (((c5 >>> 5) + f98942) ^ ((c5 + i5) ^ ((c5 << 4) + f98944))));
                            i5 -= 40503;
                        }
                        int i7 = C13265k.f98995;
                        cArr2[i7] = cArr3[0];
                        cArr2[i7 + 1] = cArr3[1];
                        C13265k.f98995 = i7 + 2;
                    } else {
                        str2 = new String(cArr2, 0, i3);
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return str2;
    }

    /* JADX INFO: renamed from: ｋ */
    private static Field m93140(Class cls, String str) {
        int i3 = f98940 + 63;
        f98939 = i3 % 128;
        try {
            Field declaredField = i3 % 2 == 0 ? cls.getDeclaredField(str) : cls.getDeclaredField(str);
            declaredField.setAccessible(true);
            return declaredField;
        } catch (Exception e3) {
            C13262jw.m93190(m93139("ᗜꥋꏕ莙힜ﯴ䲿듂閥⮄⭞䷃", (ViewConfiguration.getWindowTouchSlop() >> 8) + 12).intern(), m93143("\u0000\u0000\u0000\u0000", "珱بᵙ鉞毴嗖㭐绺ﾸཔ㤯\ue1ab鲛㽾鳱텒\uf621ࢵ\udf5b\ueb6fǕ喼䲺쫃帧", "ⶽℜ繎ㆢ", (char) (Process.getGidForName("") + 1), 1310792749 - TextUtils.getCapsMode("", 0, 0)).intern(), (Throwable) e3, false);
            return null;
        }
    }

    /* JADX INFO: renamed from: ｋ */
    public static void m93141(MediaPlayer mediaPlayer, C13182gx.c cVar) {
        Field fieldM93140;
        MediaPlayer.OnCompletionListener onCompletionListener;
        int i3 = f98940 + 1;
        f98939 = i3 % 128;
        try {
            if (i3 % 2 == 0) {
                fieldM93140 = m93140(MediaPlayer.class, m93139("삲\uea10㵣蛏\ue774ོ祜쉘⢊쏓哊漢ꬲ嫘䉱㩒䴻쟷คꗣ蒍덊", 108 % View.resolveSizeAndState(1, 1, 0)).intern());
                onCompletionListener = (MediaPlayer.OnCompletionListener) fieldM93140.get(mediaPlayer);
                if (!(onCompletionListener instanceof C13182gx)) {
                    fieldM93140.set(mediaPlayer, new C13182gx(onCompletionListener, cVar));
                }
            } else {
                fieldM93140 = m93140(MediaPlayer.class, m93139("삲\uea10㵣蛏\ue774ོ祜쉘⢊쏓哊漢ꬲ嫘䉱㩒䴻쟷คꗣ蒍덊", View.resolveSizeAndState(0, 0, 0) + 21).intern());
                onCompletionListener = (MediaPlayer.OnCompletionListener) fieldM93140.get(mediaPlayer);
                if (!(onCompletionListener instanceof C13182gx)) {
                    fieldM93140.set(mediaPlayer, new C13182gx(onCompletionListener, cVar));
                }
            }
            f98939 = (f98940 + 119) % 128;
        } catch (Exception e3) {
            C13262jw.m93190(m93139("ᗜꥋꏕ莙힜ﯴ䲿듂閥⮄⭞䷃", 11 - TextUtils.indexOf((CharSequence) "", '0')).intern(), m93139("䫟跠耿不\ude4c⫑\ue3fb䵨\uf369쫙馨䗴抧\ue86c⺴付ꂸߌ\ue96a龁碂\ue1da\u187c蹊\ue774ོ祜쉘⢊쏓哊漢ꬲ嫘䉱㩒䴻쟷คꗣ蒍덊", 40 - TextUtils.lastIndexOf("", '0', 0, 0)).intern(), (Throwable) e3, false);
        }
    }

    /* JADX INFO: renamed from: ｋ */
    public static void m93142(MediaPlayer mediaPlayer, C13191hf.b bVar) {
        try {
            Field fieldM93140 = m93140(MediaPlayer.class, m93139("삲\uea10∏⪤募᮷竂\ud9bf\ue774ོ祜쉘⢊쏓⅁㪬䉱㩒䴻쟷คꗣ蒍덊", TextUtils.indexOf((CharSequence) "", '0', 0, 0) + 24).intern());
            MediaPlayer.OnSeekCompleteListener onSeekCompleteListener = (MediaPlayer.OnSeekCompleteListener) fieldM93140.get(mediaPlayer);
            if (!(onSeekCompleteListener instanceof C13191hf)) {
                fieldM93140.set(mediaPlayer, new C13191hf(onSeekCompleteListener, bVar));
                f98939 = (f98940 + InterfaceC13347c3.d.b.f99518i) % 128;
            }
            int i3 = f98940 + 37;
            f98939 = i3 % 128;
            if (i3 % 2 == 0) {
                throw null;
            }
        } catch (Exception e3) {
            C13262jw.m93190(m93139("ᗜꥋꏕ莙힜ﯴ䲿듂閥⮄⭞䷃", 12 - (ViewConfiguration.getLongPressTimeout() >> 16)).intern(), m93143("\u0000\u0000\u0000\u0000", "雐螣䷍ꠞ㿇頥\udf56ራ\ue95d㊯㻔\uef65뱡釭ᜈ㳹擰\udf16颚丧䷃牨儯ྪ纈澔\uf780뚦㑃䘙ᲃ還软Ꮦ\uec69퉿\ue34d\udd15", "໘ᤜ쓊ᚡ", (char) (ViewConfiguration.getJumpTapTimeout() >> 16), KeyEvent.getMaxKeyCode() >> 16).intern(), (Throwable) e3, false);
        }
    }

    /* JADX INFO: renamed from: ﾇ */
    private static String m93143(String str, String str2, String str3, char c3, int i3) {
        String str4;
        Object charArray = str3;
        if (str3 != null) {
            charArray = str3.toCharArray();
        }
        char[] cArr = (char[]) charArray;
        Object charArray2 = str2;
        if (str2 != null) {
            charArray2 = str2.toCharArray();
        }
        char[] cArr2 = (char[]) charArray2;
        Object charArray3 = str;
        if (str != null) {
            charArray3 = str.toCharArray();
        }
        char[] cArr3 = (char[]) charArray3;
        synchronized (C13239j.f98781) {
            try {
                char[] cArr4 = (char[]) cArr.clone();
                char[] cArr5 = (char[]) cArr3.clone();
                cArr4[0] = (char) (c3 ^ cArr4[0]);
                cArr5[2] = (char) (cArr5[2] + ((char) i3));
                int length = cArr2.length;
                char[] cArr6 = new char[length];
                C13239j.f98779 = 0;
                while (true) {
                    int i4 = C13239j.f98779;
                    if (i4 < length) {
                        int i5 = (i4 + 2) % 4;
                        int i6 = (i4 + 3) % 4;
                        int i7 = cArr4[i4 % 4] * 32718;
                        char c4 = cArr5[i5];
                        char c5 = (char) ((i7 + c4) % Settings.DEFAULT_INITIAL_WINDOW_SIZE);
                        C13239j.f98780 = c5;
                        cArr5[i6] = (char) (((cArr4[i6] * 32718) + c4) / Settings.DEFAULT_INITIAL_WINDOW_SIZE);
                        cArr4[i6] = c5;
                        int i8 = C13239j.f98779;
                        cArr6[i8] = (char) (((((long) (c5 ^ cArr2[i8])) ^ f98937) ^ ((long) f98936)) ^ ((long) f98938));
                        C13239j.f98779 = i8 + 1;
                    } else {
                        str4 = new String(cArr6);
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return str4;
    }

    /* JADX INFO: renamed from: ﾇ */
    public static List<View> m93144() {
        f98939 = (f98940 + 125) % 128;
        f98940 = (f98939 + 71) % 128;
        try {
            if (f98947 == null || f98949 == null) {
                Class<?> cls = Class.forName(m93139("쎫\ude63ꏕ莙힜ﯴꉉᒃ㶠紒犑যꦃ뮂\ue3fb䵨陌濆Ý堙쎫\ude63捾꺻䫟跠斄꺿徲㱤베ꌶ", 31 - ((byte) KeyEvent.getModifierMetaStateMask())).intern());
                f98947 = cls;
                f98949 = cls.getMethod(m93139("롨ᩋ쬸\ue720噥鄏太仲稇沉\u1fdc琪", (-16777205) - Color.rgb(0, 0, 0)).intern(), null).invoke(null, null);
            }
            return m93146(f98947, f98949);
        } catch (Throwable th) {
            String strIntern = m93139("ᗜꥋꏕ莙힜ﯴ䲿듂閥⮄⭞䷃", View.getDefaultSize(0, 0) + 12).intern();
            StringBuilder sb = new StringBuilder();
            sb.append(m93143("\u0000\u0000\u0000\u0000", "ㆨ热ဥ僕ꨕ鈴\u19ae봾漻殎㦏嫃펆唰ꏚ\uec17ዮ搅Ḧ韰ҫ䥀Dᑍ\ue6b1愼汫᜔\uf0ad蓆\ue067閻嬑舮춌", "ス왲㢓䲨", (char) TextUtils.getOffsetAfter("", 0), (SystemClock.elapsedRealtime() > 0L ? 1 : (SystemClock.elapsedRealtime() == 0L ? 0 : -1)) - 1815711185).intern());
            sb.append(th.getLocalizedMessage());
            C13270l.m93292(strIntern, sb.toString());
            return new ArrayList();
        }
    }

    /* JADX INFO: renamed from: ﾒ */
    public static View.OnClickListener m93145(View view) {
        try {
            Object objM93137 = m93137(view);
            if (objM93137 == null) {
                return null;
            }
            Class<?> cls = objM93137.getClass();
            synchronized (C13255jp.class) {
                try {
                    if (f98946 == null) {
                        f98946 = m93140(cls, m93143("\u0000\u0000\u0000\u0000", "庭媲㎋ﬧ憨\uedf7⁏擢ఘ꺈梨亱䤩ᦨ\uef0a髑", "ᔗ틡習桢", (char) (25215 - (KeyEvent.getMaxKeyCode() >> 16)), TextUtils.lastIndexOf("", '0') + 1).intern());
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
            return (View.OnClickListener) f98946.get(objM93137);
        } catch (Exception unused) {
            return null;
        }
    }

    /* JADX INFO: renamed from: ﾒ */
    private static List<View> m93146(Class cls, Object obj) throws Exception {
        if (f98948 == null) {
            int i3 = f98939 + 23;
            f98940 = i3 % 128;
            if (i3 % 2 != 0) {
                Field declaredField = cls.getDeclaredField(m93143("\u0000\u0000\u0000\u0000", "⢻龣豾\uf3e3韭ﻵ", "熈⠯\ue761\udb83", (char) ((KeyEvent.getMaxKeyCode() << 57) + 33767), (AudioTrack.getMinVolume() > 1.0f ? 1 : (AudioTrack.getMinVolume() == 1.0f ? 0 : -1))).intern());
                f98948 = declaredField;
                declaredField.setAccessible(false);
            } else {
                Field declaredField2 = cls.getDeclaredField(m93143("\u0000\u0000\u0000\u0000", "⢻龣豾\uf3e3韭ﻵ", "熈⠯\ue761\udb83", (char) (33767 - (KeyEvent.getMaxKeyCode() >> 16)), (AudioTrack.getMinVolume() > 0.0f ? 1 : (AudioTrack.getMinVolume() == 0.0f ? 0 : -1))).intern());
                f98948 = declaredField2;
                declaredField2.setAccessible(true);
            }
        }
        Object obj2 = f98948.get(obj);
        if (obj2 instanceof List) {
            f98939 = (f98940 + 41) % 128;
            return (List) f98948.get(obj);
        }
        if (!(obj2 instanceof View[])) {
            return new ArrayList();
        }
        f98940 = (f98939 + 79) % 128;
        List<View> listAsList = Arrays.asList((View[]) f98948.get(obj));
        int i4 = f98940 + 31;
        f98939 = i4 % 128;
        if (i4 % 2 != 0) {
            return listAsList;
        }
        throw null;
    }

    /* JADX INFO: renamed from: ﾒ */
    public static void m93147(MediaPlayer mediaPlayer, C13188hc.a aVar) {
        f98939 = (f98940 + 7) % 128;
        try {
            Field fieldM93140 = m93140(MediaPlayer.class, m93143("\u0000\u0000\u0000\u0000", "딚\uebc2괞뫖兕織ᾀ䓗㎱棤\ueb39襽濚硭稻樔䮌镰䳴", "胗䅁戄\uf49d", (char) (40290 - (ViewConfiguration.getKeyRepeatTimeout() >> 16)), View.MeasureSpec.makeMeasureSpec(0, 0) + 71385472).intern());
            MediaPlayer.OnPreparedListener onPreparedListener = (MediaPlayer.OnPreparedListener) fieldM93140.get(mediaPlayer);
            if (onPreparedListener instanceof C13188hc) {
                return;
            }
            fieldM93140.set(mediaPlayer, new C13188hc(onPreparedListener, aVar));
            f98940 = (f98939 + 11) % 128;
        } catch (Exception e3) {
            C13262jw.m93190(m93139("ᗜꥋꏕ莙힜ﯴ䲿듂閥⮄⭞䷃", TextUtils.getOffsetBefore("", 0) + 12).intern(), m93139("䫟跠耿不\ude4c⫑\ue3fb䵨\uf369쫙馨䗴抧\ue86c⺴付ꂸߌ\ue96a龁碂\ue1da堩瞀ﰥ˱\udb5d명ﰥ˱┹瀓䉱㩒䴻쟷คꗣ蒍덊", Drawable.resolveOpacity(0, 0) + 39).intern(), (Throwable) e3, false);
        }
    }

    /* JADX INFO: renamed from: ﾒ */
    public static void m93148(MediaPlayer mediaPlayer, C13190he.a aVar) {
        Field fieldM93140;
        MediaPlayer.OnInfoListener onInfoListener;
        int i3 = f98939 + 33;
        f98940 = i3 % 128;
        try {
            if (i3 % 2 != 0) {
                fieldM93140 = m93140(MediaPlayer.class, m93139("삲\uea10॥ꊒӑﴙắ捎䉱㩒䴻쟷คꗣ蒍덊", 117 / View.MeasureSpec.getMode(1)).intern());
                onInfoListener = (MediaPlayer.OnInfoListener) fieldM93140.get(mediaPlayer);
                if (!(onInfoListener instanceof C13190he)) {
                    fieldM93140.set(mediaPlayer, new C13190he(onInfoListener, aVar));
                }
            } else {
                fieldM93140 = m93140(MediaPlayer.class, m93139("삲\uea10॥ꊒӑﴙắ捎䉱㩒䴻쟷คꗣ蒍덊", 15 - View.MeasureSpec.getMode(0)).intern());
                onInfoListener = (MediaPlayer.OnInfoListener) fieldM93140.get(mediaPlayer);
                if (!(onInfoListener instanceof C13190he)) {
                    fieldM93140.set(mediaPlayer, new C13190he(onInfoListener, aVar));
                }
            }
            f98939 = (f98940 + 17) % 128;
        } catch (Exception e3) {
            C13262jw.m93190(m93139("ᗜꥋꏕ莙힜ﯴ䲿듂閥⮄⭞䷃", AndroidCharacter.getMirror('0') - '$').intern(), m93143("\u0000\u0000\u0000\u0000", "ꥪ౽索ढ溺戥䳃ﭟ⊹ℎꏨ鹊䄪寚赍\ue654忂錵递眎㻜\uf79a\uf279㯽큑枹뒧≋쨩◡䩻\u197f빝ฮㄱ", "ε䩖․㙼", (char) (1 - (Process.getElapsedCpuTime() > 0L ? 1 : (Process.getElapsedCpuTime() == 0L ? 0 : -1))), 608851459 - View.getDefaultSize(0, 0)).intern(), (Throwable) e3, false);
        }
    }

    /* JADX INFO: renamed from: ﾒ */
    public static void m93149(View view, ViewOnClickListenerC13184gz.b bVar) {
        int i3 = f98939 + 1;
        f98940 = i3 % 128;
        if (i3 % 2 != 0) {
            boolean z2 = m93145(view) instanceof ViewOnClickListenerC13184gz;
            throw null;
        }
        View.OnClickListener onClickListenerM93145 = m93145(view);
        if (onClickListenerM93145 instanceof ViewOnClickListenerC13184gz) {
            return;
        }
        view.setOnClickListener(new ViewOnClickListenerC13184gz(onClickListenerM93145, bVar));
        f98939 = (f98940 + 73) % 128;
    }
}
