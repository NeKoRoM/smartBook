package com.json.adqualitysdk.sdk.p209i;

import android.content.Context;
import android.graphics.Color;
import android.graphics.PointF;
import android.graphics.drawable.Drawable;
import android.media.AudioTrack;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Process;
import android.os.SystemClock;
import android.text.AndroidCharacter;
import android.text.TextUtils;
import android.util.TypedValue;
import android.view.Gravity;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.widget.ExpandableListView;
import androidx.annotation.AnyThread;
import com.json.InterfaceC13347c3;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.ironsource.adqualitysdk.sdk.i.ae */
/* JADX INFO: loaded from: classes.dex */
public final class C13001ae extends C13258js {

    /* JADX INFO: renamed from: ﭖ */
    private static int f96289 = 1;

    /* JADX INFO: renamed from: ﭸ */
    private static int f96290 = 0;

    /* JADX INFO: renamed from: ﮐ */
    private static int f96291 = 62;

    /* JADX INFO: renamed from: ﱟ */
    private static char f96292 = 60409;

    /* JADX INFO: renamed from: ﱡ */
    private static char f96293 = 47305;

    /* JADX INFO: renamed from: ﺙ */
    private static char f96294 = 7498;

    /* JADX INFO: renamed from: ﻏ */
    private static char f96295 = 33741;

    /* JADX INFO: renamed from: ﻐ */
    private int f96296;

    /* JADX INFO: renamed from: ﻛ */
    private int f96297;

    /* JADX INFO: renamed from: ｋ */
    private int f96298;

    /* JADX INFO: renamed from: ﾇ */
    private String f96299;

    /* JADX INFO: renamed from: ﾒ */
    private Handler f96300;

    /* JADX INFO: renamed from: com.ironsource.adqualitysdk.sdk.i.ae$c */
    public interface c {
        void onEventGenerated(JSONObject jSONObject);
    }

    C13001ae(Context context, C13008al c13008al, int i3, String str, long j3) {
        super(context, c13008al, j3);
        this.f96296 = i3;
        this.f96297 = 0;
        this.f96298 = 1;
        this.f96299 = str;
        HandlerThread handlerThread = new HandlerThread(m90798("\udfa7뻬⯸䴝喒艤ᵰ쳺胆\u1739ᦈኳ텭됥\uf37fѧ鴣䇖說\ueb51瘟㠷䃔⦃", 23 - Color.argb(0, 0, 0, 0)).intern());
        handlerThread.start();
        this.f96300 = new Handler(handlerThread.getLooper());
    }

    /* JADX INFO: renamed from: ﻐ */
    static /* synthetic */ int m90797(C13001ae c13001ae) {
        int i3 = (f96289 + 117) % 128;
        f96290 = i3;
        int i4 = c13001ae.f96298;
        c13001ae.f96298 = i4 + 1;
        f96289 = (i3 + 67) % 128;
        return i4;
    }

    /* JADX INFO: renamed from: ﻐ */
    private static String m90798(String str, int i3) {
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
                            char c5 = (char) (c3 - (((c4 + i5) ^ ((c4 << 4) + f96295)) ^ ((c4 >>> 5) + f96292)));
                            cArr3[1] = c5;
                            cArr3[0] = (char) (c4 - (((c5 >>> 5) + f96293) ^ ((c5 + i5) ^ ((c5 << 4) + f96294))));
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

    /* JADX INFO: renamed from: ﻛ */
    static /* synthetic */ int m90799(C13001ae c13001ae) {
        int i3 = f96290;
        f96289 = (i3 + 45) % 128;
        int i4 = c13001ae.f96297;
        c13001ae.f96297 = i4 + 1;
        f96289 = (i3 + 13) % 128;
        return i4;
    }

    /* JADX INFO: renamed from: ｋ */
    private synchronized void m90800(JSONObject jSONObject) {
        f96290 = (f96289 + 123) % 128;
        C13220ih c13220ihM93049 = C13242jc.m93041().m93049();
        try {
            jSONObject.put(m90798("ḓ䁚纝\ueabb㖖\u2d6d瑟\uf0b9\ued55儑", 9 - (TypedValue.complexToFloat(0) > 0.0f ? 1 : (TypedValue.complexToFloat(0) == 0.0f ? 0 : -1))).intern(), C13263jx.m93213(c13220ihM93049.m92907(), c13220ihM93049.m92908(), c13220ihM93049.m92905(), c13220ihM93049.m92906()));
            int i3 = f96289 + 89;
            f96290 = i3 % 128;
            if (i3 % 2 != 0) {
                int i4 = 44 / 0;
            }
        } catch (JSONException e3) {
            C13270l.m93303(m90798("\udfa7뻬⯸䴝喒艤ᵰ쳺胆\u1739ᦈኳ텭됥\uf37fѧ鴣䇖說\ueb51瘟㠷䃔⦃", (ExpandableListView.getPackedPositionForChild(0, 0) > 0L ? 1 : (ExpandableListView.getPackedPositionForChild(0, 0) == 0L ? 0 : -1)) + 24).intern(), m90802(true, "\u0012\u0000\u000b\uffbf\u0006\r\b\u0003\u0003\u0000\uffbf\u0011\u000e\u0011\u0011\u0004\u0013\r\u0004\u0015\u0004\uffbf\u000e\u0013\uffbf\u0007\u0002\u0014\u000e\u0013", TextUtils.lastIndexOf("", '0', 0, 0) + 160, 16 - TextUtils.indexOf("", "", 0), View.MeasureSpec.getMode(0) + 30).intern(), e3);
        }
    }

    /* JADX INFO: renamed from: ﾇ */
    static /* synthetic */ int m90801(C13001ae c13001ae) {
        int i3 = f96290;
        f96289 = (i3 + 105) % 128;
        int i4 = c13001ae.f96298;
        f96289 = (i3 + 97) % 128;
        return i4;
    }

    /* JADX INFO: renamed from: ﾇ */
    private static String m90802(boolean z2, String str, int i3, int i4, int i5) {
        String str2;
        Object charArray = str;
        if (str != null) {
            charArray = str.toCharArray();
        }
        char[] cArr = (char[]) charArray;
        synchronized (C12995a.f96254) {
            try {
                char[] cArr2 = new char[i5];
                C12995a.f96253 = 0;
                while (true) {
                    int i6 = C12995a.f96253;
                    if (i6 >= i5) {
                        break;
                    }
                    C12995a.f96251 = cArr[i6];
                    cArr2[C12995a.f96253] = (char) (C12995a.f96251 + i3);
                    int i7 = C12995a.f96253;
                    cArr2[i7] = (char) (cArr2[i7] - f96291);
                    C12995a.f96253 = i7 + 1;
                }
                if (i4 > 0) {
                    C12995a.f96252 = i4;
                    char[] cArr3 = new char[i5];
                    System.arraycopy(cArr2, 0, cArr3, 0, i5);
                    int i8 = C12995a.f96252;
                    System.arraycopy(cArr3, 0, cArr2, i5 - i8, i8);
                    int i9 = C12995a.f96252;
                    System.arraycopy(cArr3, i9, cArr2, 0, i5 - i9);
                }
                if (z2) {
                    char[] cArr4 = new char[i5];
                    C12995a.f96253 = 0;
                    while (true) {
                        int i10 = C12995a.f96253;
                        if (i10 >= i5) {
                            break;
                        }
                        cArr4[i10] = cArr2[(i5 - i10) - 1];
                        C12995a.f96253 = i10 + 1;
                    }
                    cArr2 = cArr4;
                }
                str2 = new String(cArr2);
            } catch (Throwable th) {
                throw th;
            }
        }
        return str2;
    }

    /* JADX INFO: renamed from: ﾒ */
    private int m90803() {
        int i3 = f96289;
        int i4 = (i3 + InterfaceC13347c3.d.b.INSTANCE_SUCCESSFUL_RECOVERY_ERROR) % 128;
        f96290 = i4;
        int i5 = this.f96297;
        if (i5 != 0) {
            int i6 = i4 + 67;
            f96289 = i6 % 128;
            if (i6 % 2 != 0) {
                return i5;
            }
            throw null;
        }
        int i7 = i3 + 59;
        int i8 = i7 % 128;
        f96290 = i8;
        int i9 = i7 % 2 != 0 ? 0 : 1;
        int i10 = i8 + 97;
        f96289 = i10 % 128;
        if (i10 % 2 != 0) {
            return i9;
        }
        throw null;
    }

    /* JADX INFO: renamed from: ﻛ */
    public final synchronized void m90804(final String str, final JSONObject jSONObject, final JSONObject jSONObject2, final boolean z2, final c cVar) {
        this.f96300.post(new AbstractRunnableC13227io() { // from class: com.ironsource.adqualitysdk.sdk.i.ae.3

            /* JADX INFO: renamed from: ﮐ */
            private static int f96301 = 0;

            /* JADX INFO: renamed from: ﱟ */
            private static int f96302 = 1;

            /* JADX INFO: renamed from: ﻏ */
            private static long f96303 = -1043968294105785616L;

            /* JADX INFO: renamed from: ﾒ */
            private static String m90807(String str2, int i3) {
                String str3;
                Object charArray = str2;
                if (str2 != null) {
                    charArray = str2.toCharArray();
                }
                char[] cArr = (char[]) charArray;
                synchronized (C13212i.f98522) {
                    try {
                        char[] cArrM92874 = C13212i.m92874(f96303, cArr, i3);
                        C13212i.f98521 = 4;
                        while (true) {
                            int i4 = C13212i.f98521;
                            if (i4 < cArrM92874.length) {
                                C13212i.f98520 = i4 - 4;
                                int i5 = C13212i.f98521;
                                cArrM92874[i5] = (char) (((long) (cArrM92874[i5] ^ cArrM92874[i5 % 4])) ^ (((long) C13212i.f98520) * f96303));
                                C13212i.f98521++;
                            } else {
                                str3 = new String(cArrM92874, 4, cArrM92874.length - 4);
                            }
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
                return str3;
            }

            @Override // com.json.adqualitysdk.sdk.p209i.AbstractRunnableC13227io
            /* JADX INFO: renamed from: ｋ */
            public final void mo90808() throws Exception {
                if (str.equals(m90807("홲黫퉣詯혆䑫柜ᫌ뷗\ud828\uf3b0皠Ɓ⳯形\ue24d镆", KeyEvent.normalizeMetaState(0)).intern())) {
                    C13001ae.m90799(C13001ae.this);
                    f96301 = (f96302 + 9) % 128;
                }
                int iM90801 = C13001ae.m90801(C13001ae.this);
                C13001ae.m90797(C13001ae.this);
                JSONObject jSONObjectM93199 = C13263jx.m93199(jSONObject);
                jSONObjectM93199.put(m90807("컟紪ꗊ畐캱ꞻ၇\ue5e5", Process.myPid() >> 22).intern(), str);
                jSONObjectM93199.put(m90807("≋\udc1d㒨鵺∮ڃ", ExpandableListView.getPackedPositionGroup(0L)).intern(), iM90801);
                String strIntern = m90807("䞿푯\uef44줃䟋\u0eed嫅妰Ⱊ銽캅㗰達", View.resolveSize(0, 0)).intern();
                JSONObject jSONObject3 = jSONObject2;
                if (jSONObject3 != null) {
                    f96302 = (f96301 + 99) % 128;
                    strIntern = jSONObject3.optString(C13223ik.f98634);
                    String str2 = C13223ik.f98592;
                    jSONObjectM93199.put(str2, jSONObject2.optString(str2, null));
                }
                if (TextUtils.isEmpty(strIntern)) {
                    int i3 = f96302 + 7;
                    f96301 = i3 % 128;
                    strIntern = i3 % 2 != 0 ? m90807("誱퍶〱\udee6諟৩薿乓", 'l' % AndroidCharacter.getMirror('3')).intern() : m90807("誱퍶〱\udee6諟৩薿乓", '0' - AndroidCharacter.getMirror('0')).intern();
                }
                jSONObjectM93199.put(C13223ik.f98638, strIntern);
                if (!jSONObjectM93199.has(C13223ik.f98637)) {
                    jSONObjectM93199.put(C13223ik.f98637, strIntern);
                }
                final JSONObject jSONObjectMo90806 = C13001ae.this.mo90806(jSONObjectM93199, z2, true, str.equals(m90807("룜\uf33f⥉\uf04c뢨⦿鳶惵퍲뗦࢝", MotionEvent.axisFromString("") + 1).intern()));
                C13278t.m93389(new AbstractRunnableC13227io() { // from class: com.ironsource.adqualitysdk.sdk.i.ae.3.4
                    @Override // com.json.adqualitysdk.sdk.p209i.AbstractRunnableC13227io
                    /* JADX INFO: renamed from: ｋ */
                    public final void mo90808() {
                        cVar.onEventGenerated(jSONObjectMo90806);
                    }
                });
            }
        });
        f96290 = (f96289 + 59) % 128;
    }

    /* JADX INFO: renamed from: ﻛ */
    public final void m90805(final JSONArray jSONArray, final boolean z2, final c cVar) {
        this.f96300.post(new AbstractRunnableC13227io() { // from class: com.ironsource.adqualitysdk.sdk.i.ae.5

            /* JADX INFO: renamed from: ﱟ */
            private static int f96312 = 0;

            /* JADX INFO: renamed from: ﱡ */
            private static int f96313 = 1;

            /* JADX INFO: renamed from: ｋ */
            private static char[] f96315 = {41142, 31759, 6626, 13635, 53775, 61426, 'A', 56516, 47413, 38290, 29393, 20262, 11157, 2245, 58659, 49599, 40658, 31531, 22422, 13526, 4363, 60819, 51918, 42799, 33670, 24831, 15676, 6557, 63214, 47020, 27441, 3791, 8824, 50483, 63643, 40054, 48957, 21212, 30322, 10553, 52430, 57471, 33580, 42629, 23162, 32063, 4294, 13427, 55043, 35564, 44670, 16641, 25806};

            /* JADX INFO: renamed from: ﺙ */
            private static long f96314 = -1632652314227581782L;

            /* JADX INFO: renamed from: ﻐ */
            private static String m90809(char c3, int i3, int i4) {
                String str;
                synchronized (C13077d.f97765) {
                    try {
                        char[] cArr = new char[i3];
                        C13077d.f97764 = 0;
                        while (true) {
                            int i5 = C13077d.f97764;
                            if (i5 < i3) {
                                cArr[i5] = (char) ((((long) f96315[i4 + i5]) ^ (((long) i5) * f96314)) ^ ((long) c3));
                                C13077d.f97764 = i5 + 1;
                            } else {
                                str = new String(cArr);
                            }
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
                return str;
            }

            @Override // com.json.adqualitysdk.sdk.p209i.AbstractRunnableC13227io
            /* JADX INFO: renamed from: ｋ */
            public final void mo90808() throws Exception {
                f96313 = (f96312 + 63) % 128;
                final JSONObject jSONObjectMo90806 = C13001ae.this.mo90806(null, z2, false, false);
                try {
                    jSONObjectMo90806.put(m90809((char) (41171 - ((Process.getThreadPriority(0) + 20) >> 6)), (PointF.length(0.0f, 0.0f) > 0.0f ? 1 : (PointF.length(0.0f, 0.0f) == 0.0f ? 0 : -1)) + 6, TextUtils.getTrimmedLength("")).intern(), jSONArray);
                    f96313 = (f96312 + 13) % 128;
                } catch (JSONException e3) {
                    C13270l.m93303(m90809((char) Color.alpha(0), MotionEvent.axisFromString("") + 24, TextUtils.lastIndexOf("", '0', 0, 0) + 7).intern(), m90809((char) ((ViewConfiguration.getScrollBarFadeDuration() >> 16) + 47081), 24 - (PointF.length(0.0f, 0.0f) > 0.0f ? 1 : (PointF.length(0.0f, 0.0f) == 0.0f ? 0 : -1)), (TypedValue.complexToFloat(0) > 0.0f ? 1 : (TypedValue.complexToFloat(0) == 0.0f ? 0 : -1)) + 29).intern(), e3);
                }
                C13278t.m93389(new AbstractRunnableC13227io() { // from class: com.ironsource.adqualitysdk.sdk.i.ae.5.1
                    @Override // com.json.adqualitysdk.sdk.p209i.AbstractRunnableC13227io
                    /* JADX INFO: renamed from: ｋ */
                    public final void mo90808() {
                        cVar.onEventGenerated(jSONObjectMo90806);
                    }
                });
            }
        });
        int i3 = f96290 + 121;
        f96289 = i3 % 128;
        if (i3 % 2 == 0) {
            int i4 = 70 / 0;
        }
    }

    @Override // com.json.adqualitysdk.sdk.p209i.C13258js
    @AnyThread
    /* JADX INFO: renamed from: ﾇ */
    public final JSONObject mo90806(JSONObject jSONObject, boolean z2, boolean z3, boolean z4) throws JSONException {
        long jM93128;
        long jM93129;
        synchronized (this) {
            jM93128 = C13255jp.m93128();
            jM93129 = C13255jp.m93129();
        }
        JSONObject jSONObjectMo90806 = super.mo90806(jSONObject, z2, z3, z4);
        try {
            long jOptLong = jSONObjectMo90806.optLong(C13223ik.f98631);
            jSONObjectMo90806.remove(C13223ik.f98631);
            if (jOptLong != 0) {
                long j3 = jM93129 - (jM93128 - jOptLong);
                jSONObjectMo90806.put(m90798("纝\ueabb䈳\uee08", 3 - (ViewConfiguration.getKeyRepeatTimeout() >> 16)).intern(), jM93128);
                jSONObjectMo90806.put(m90802(false, "\u0001\u0000\uffff", 179 - (SystemClock.elapsedRealtime() > 0L ? 1 : (SystemClock.elapsedRealtime() == 0L ? 0 : -1)), (SystemClock.currentThreadTimeMillis() > (-1L) ? 1 : (SystemClock.currentThreadTimeMillis() == (-1L) ? 0 : -1)) + 1, Color.green(0) + 3).intern(), jM93129);
                jM93128 = jOptLong;
                jM93129 = j3;
            }
            jSONObjectMo90806.put(m90798("\uedab䦴䈳\uee08", 4 - (AudioTrack.getMaxVolume() > 0.0f ? 1 : (AudioTrack.getMaxVolume() == 0.0f ? 0 : -1))).intern(), jM93128);
            jSONObjectMo90806.put(m90802(true, "\u0001\u0000", 179 - (SystemClock.elapsedRealtime() > 0L ? 1 : (SystemClock.elapsedRealtime() == 0L ? 0 : -1)), -TextUtils.lastIndexOf("", '0', 0), 2 - TextUtils.getTrimmedLength("")).intern(), jM93129);
            jSONObjectMo90806.put(m90802(true, "\u0006\ufff7￼\b", 172 - (ViewConfiguration.getZoomControlsTimeout() > 0L ? 1 : (ViewConfiguration.getZoomControlsTimeout() == 0L ? 0 : -1)), TextUtils.indexOf("", "", 0) + 1, 4 - Drawable.resolveOpacity(0, 0)).intern(), this.f96299);
            jSONObjectMo90806.put(m90798("ꪥ킭옻ᢓ", 3 - View.resolveSizeAndState(0, 0, 0)).intern(), this.f96296);
            jSONObjectMo90806.put(m90802(true, "\uffff\u0004\ufffe", 173 - Gravity.getAbsoluteGravity(0, 0), TextUtils.indexOf("", "") + 2, 3 - (ViewConfiguration.getPressedStateDuration() >> 16)).intern(), m90803());
            if (AbstractC13011ao.m90959().mo90961()) {
                jSONObjectMo90806.put(m90802(false, "\ufffa\n\u0003\ufffb", 167 - (TypedValue.complexToFraction(0, 0.0f, 0.0f) > 0.0f ? 1 : (TypedValue.complexToFraction(0, 0.0f, 0.0f) == 0.0f ? 0 : -1)), 4 - View.resolveSize(0, 0), AndroidCharacter.getMirror('0') - ',').intern(), true);
            }
            if (z3) {
                m90800(jSONObjectMo90806);
            }
        } catch (JSONException e3) {
            C13270l.m93303(m90798("\udfa7뻬⯸䴝喒艤ᵰ쳺胆\u1739ᦈኳ텭됥\uf37fѧ鴣䇖說\ueb51瘟㠷䃔⦃", TextUtils.getOffsetAfter("", 0) + 23).intern(), m90798("風䚧\ue910姆ꔌ◥獈؇꺊\uf040鬒劥Ꭻ坟\ue54e䂊ᦈኳ텭됥‘㋭㝫廷", 24 - (ExpandableListView.getPackedPositionForGroup(0) > 0L ? 1 : (ExpandableListView.getPackedPositionForGroup(0) == 0L ? 0 : -1))).intern(), e3);
        }
        return jSONObjectMo90806;
    }
}
