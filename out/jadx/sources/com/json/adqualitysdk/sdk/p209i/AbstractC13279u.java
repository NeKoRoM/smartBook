package com.json.adqualitysdk.sdk.p209i;

import android.graphics.Color;
import android.os.SystemClock;
import android.text.AndroidCharacter;
import android.text.TextUtils;
import android.util.TypedValue;
import android.view.KeyEvent;
import android.view.ViewConfiguration;
import android.widget.ExpandableListView;
import io.appmetrica.analytics.BuildConfig;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.ironsource.adqualitysdk.sdk.i.u */
/* JADX INFO: loaded from: classes8.dex */
public abstract class AbstractC13279u<K, T> implements InterfaceC13275q<K, T> {

    /* JADX INFO: renamed from: ﮐ */
    private static int f99131 = 0;

    /* JADX INFO: renamed from: ﻏ */
    private static int f99132 = 1;

    /* JADX INFO: renamed from: ﻐ */
    private static char f99133 = 6;

    /* JADX INFO: renamed from: ﻛ */
    private InterfaceC13275q<K, T> f99136;

    /* JADX INFO: renamed from: ﾇ */
    private InterfaceC13275q<K, T> f99137 = new InterfaceC13275q<K, T>() { // from class: com.ironsource.adqualitysdk.sdk.i.u.3
        @Override // com.json.adqualitysdk.sdk.p209i.InterfaceC13275q
        /* JADX INFO: renamed from: ﻐ */
        public final void mo90781(JSONObject jSONObject, K k3, T t2) {
        }

        @Override // com.json.adqualitysdk.sdk.p209i.InterfaceC13275q
        /* JADX INFO: renamed from: ﻛ */
        public final void mo92068(JSONObject jSONObject, K k3, T t2) {
        }

        @Override // com.json.adqualitysdk.sdk.p209i.InterfaceC13275q
        /* JADX INFO: renamed from: ﻛ */
        public final void mo92069(JSONObject jSONObject, K k3, Object obj, T t2) {
        }

        @Override // com.json.adqualitysdk.sdk.p209i.InterfaceC13275q
        /* JADX INFO: renamed from: ｋ */
        public final void mo92071(JSONObject jSONObject, K k3, T t2) {
        }

        @Override // com.json.adqualitysdk.sdk.p209i.InterfaceC13275q
        /* JADX INFO: renamed from: ｋ */
        public final void mo92072(JSONObject jSONObject, K k3, Object obj, T t2) {
        }

        @Override // com.json.adqualitysdk.sdk.p209i.InterfaceC13275q
        /* JADX INFO: renamed from: ﾇ */
        public final void mo92075(JSONObject jSONObject, K k3, T t2) {
        }

        @Override // com.json.adqualitysdk.sdk.p209i.InterfaceC13275q
        /* JADX INFO: renamed from: ﾒ */
        public final void mo90789(JSONObject jSONObject, K k3, T t2) {
        }

        @Override // com.json.adqualitysdk.sdk.p209i.InterfaceC13275q
        /* JADX INFO: renamed from: ﾒ */
        public final void mo92077(JSONObject jSONObject, K k3, Object obj, T t2) {
        }
    };

    /* JADX INFO: renamed from: ﾒ */
    private static char[] f99135 = {'A', 'd', ' ', 'i', 's', 'p', 'l', 'a', 'y', 'e', ':', 'c', 'k', 'f', 'r', 'o', 'm', 'j', 'v', 'w', 't', 'h', 'W', 'n', 'H', 'P', 'x', '-', 'B', 'C', 'D', 'E', 'F', 'G', 'I', 'J'};

    /* JADX INFO: renamed from: ｋ */
    private static long f99134 = -5356693808108534567L;

    /* JADX INFO: renamed from: ﻐ */
    private static String m93391(int i3, String str, byte b3) {
        String str2;
        Object charArray = str;
        if (str != null) {
            charArray = str.toCharArray();
        }
        char[] cArr = (char[]) charArray;
        synchronized (C13185h.f98353) {
            try {
                char[] cArr2 = f99135;
                char c3 = f99133;
                char[] cArr3 = new char[i3];
                if (i3 % 2 != 0) {
                    i3--;
                    cArr3[i3] = (char) (cArr[i3] - b3);
                }
                if (i3 > 1) {
                    C13185h.f98356 = 0;
                    while (true) {
                        int i4 = C13185h.f98356;
                        if (i4 >= i3) {
                            break;
                        }
                        C13185h.f98355 = cArr[i4];
                        C13185h.f98358 = cArr[C13185h.f98356 + 1];
                        if (C13185h.f98355 == C13185h.f98358) {
                            cArr3[C13185h.f98356] = (char) (C13185h.f98355 - b3);
                            cArr3[C13185h.f98356 + 1] = (char) (C13185h.f98358 - b3);
                        } else {
                            C13185h.f98359 = C13185h.f98355 / c3;
                            C13185h.f98354 = C13185h.f98355 % c3;
                            C13185h.f98357 = C13185h.f98358 / c3;
                            C13185h.f98352 = C13185h.f98358 % c3;
                            if (C13185h.f98354 == C13185h.f98352) {
                                C13185h.f98359 = ((C13185h.f98359 + c3) - 1) % c3;
                                C13185h.f98357 = ((C13185h.f98357 + c3) - 1) % c3;
                                int i5 = (C13185h.f98359 * c3) + C13185h.f98354;
                                int i6 = (C13185h.f98357 * c3) + C13185h.f98352;
                                int i7 = C13185h.f98356;
                                cArr3[i7] = cArr2[i5];
                                cArr3[i7 + 1] = cArr2[i6];
                            } else if (C13185h.f98359 == C13185h.f98357) {
                                C13185h.f98354 = ((C13185h.f98354 + c3) - 1) % c3;
                                C13185h.f98352 = ((C13185h.f98352 + c3) - 1) % c3;
                                int i8 = (C13185h.f98359 * c3) + C13185h.f98354;
                                int i9 = (C13185h.f98357 * c3) + C13185h.f98352;
                                int i10 = C13185h.f98356;
                                cArr3[i10] = cArr2[i8];
                                cArr3[i10 + 1] = cArr2[i9];
                            } else {
                                int i11 = (C13185h.f98359 * c3) + C13185h.f98352;
                                int i12 = (C13185h.f98357 * c3) + C13185h.f98354;
                                int i13 = C13185h.f98356;
                                cArr3[i13] = cArr2[i11];
                                cArr3[i13 + 1] = cArr2[i12];
                            }
                        }
                        C13185h.f98356 += 2;
                    }
                }
                str2 = new String(cArr3);
            } catch (Throwable th) {
                throw th;
            }
        }
        return str2;
    }

    /* JADX INFO: renamed from: ﻐ */
    private JSONObject m93392(JSONObject jSONObject, T t2) {
        f99132 = (f99131 + 99) % 128;
        try {
            if (!jSONObject.has(C13223ik.f98635)) {
                f99131 = (f99132 + 89) % 128;
                jSONObject.put(C13223ik.f98635, mo90785(t2));
            }
            if (!jSONObject.has(C13223ik.f98631)) {
                int i3 = f99132 + 17;
                f99131 = i3 % 128;
                if (i3 % 2 != 0) {
                    jSONObject.put(C13223ik.f98631, C13255jp.m93128());
                    throw null;
                }
                jSONObject.put(C13223ik.f98631, C13255jp.m93128());
            }
        } catch (JSONException e3) {
            C13270l.m93303(m93391('>' - AndroidCharacter.getMirror('0'), "\u0001\u0002\u0019\u0006\u0013\u0005\u0007\n\r\u001a\u000f\u0010 \u000e", (byte) (KeyEvent.getDeadChar(0, 0) + 96)).intern(), m93393("Ҝ汮픡㻹ꞿ༠瀤\ud9c8䊔꩕ጟ蓇\ued8b嚿븿✷裿\uf1a9奭숲⮝鲚ф洅훏", (KeyEvent.getMaxKeyCode() >> 16) + 26821).intern(), e3);
        }
        return jSONObject;
    }

    /* JADX INFO: renamed from: ﻛ */
    private static String m93393(String str, int i3) {
        String str2;
        Object charArray = str;
        if (str != null) {
            charArray = str.toCharArray();
        }
        char[] cArr = (char[]) charArray;
        synchronized (C13131f.f98117) {
            try {
                C13131f.f98116 = i3;
                char[] cArr2 = new char[cArr.length];
                C13131f.f98118 = 0;
                while (true) {
                    int i4 = C13131f.f98118;
                    if (i4 < cArr.length) {
                        cArr2[i4] = (char) (((long) (cArr[i4] ^ (C13131f.f98116 * i4))) ^ f99134);
                        C13131f.f98118++;
                    } else {
                        str2 = new String(cArr2);
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return str2;
    }

    /* JADX INFO: renamed from: ｋ */
    private void m93394(String str, JSONObject jSONObject) {
        String strIntern = m93391(13 - TextUtils.indexOf((CharSequence) "", '0', 0), "\u0001\u0002\u0019\u0006\u0013\u0005\u0007\n\r\u001a\u000f\u0010 \u000e", (byte) (96 - (ViewConfiguration.getScrollBarFadeDuration() >> 16))).intern();
        StringBuilder sb = new StringBuilder();
        sb.append(getClass().getName());
        sb.append(m93391(3 - Color.red(0), "\u0003\u001a'", (byte) (Color.alpha(0) + 7)).intern());
        sb.append(str);
        C13270l.m93311(strIntern, sb.toString(), jSONObject);
        f99132 = (f99131 + 79) % 128;
    }

    /* JADX INFO: renamed from: ﾇ */
    private InterfaceC13275q<K, T> m93395() {
        int i3 = (f99131 + 43) % 128;
        f99132 = i3;
        InterfaceC13275q<K, T> interfaceC13275q = this.f99136;
        if (interfaceC13275q == null) {
            return this.f99137;
        }
        int i4 = i3 + 65;
        f99131 = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 36 / 0;
        }
        return interfaceC13275q;
    }

    @Override // com.json.adqualitysdk.sdk.p209i.InterfaceC13275q
    /* JADX INFO: renamed from: ﻐ */
    public void mo90781(JSONObject jSONObject, K k3, T t2) {
        f99132 = (f99131 + 43) % 128;
        JSONObject jSONObjectM93392 = m93392(jSONObject, t2);
        m93394(m93391(13 - (ViewConfiguration.getJumpTapTimeout() >> 16), "\u0001\u0002\u0003\u0002\u0004\u0005\u0000\u000b\b\t\u0007\u0003 ", (byte) ((TypedValue.complexToFloat(0) > 0.0f ? 1 : (TypedValue.complexToFloat(0) == 0.0f ? 0 : -1)) + 102)).intern(), jSONObjectM93392);
        m93395().mo90781(jSONObjectM93392, k3, t2);
        int i3 = f99131 + 1;
        f99132 = i3 % 128;
        if (i3 % 2 == 0) {
            throw null;
        }
    }

    @Override // com.json.adqualitysdk.sdk.p209i.InterfaceC13275q
    /* JADX INFO: renamed from: ﻛ */
    public final void mo92068(JSONObject jSONObject, K k3, T t2) {
        JSONObject jSONObjectM93392;
        int deadChar;
        int i3 = f99132 + 51;
        f99131 = i3 % 128;
        if (i3 % 2 != 0) {
            jSONObjectM93392 = m93392(jSONObject, t2);
            deadChar = 2880 / KeyEvent.getDeadChar(0, 0);
        } else {
            jSONObjectM93392 = m93392(jSONObject, t2);
            deadChar = KeyEvent.getDeadChar(0, 0) + 25889;
        }
        m93394(m93393("Ҙ憜캻⯙週ﴓ婬읛ⶵ", deadChar).intern(), jSONObjectM93392);
        m93395().mo92068(jSONObjectM93392, k3, t2);
        int i4 = f99132 + 11;
        f99131 = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 40 / 0;
        }
    }

    @Override // com.json.adqualitysdk.sdk.p209i.InterfaceC13275q
    /* JADX INFO: renamed from: ﻛ */
    public final void mo92069(JSONObject jSONObject, K k3, Object obj, T t2) {
        f99131 = (f99132 + 57) % 128;
        JSONObject jSONObjectM93392 = m93392(jSONObject, t2);
        m93394(m93391(11 - (SystemClock.uptimeMillis() > 0L ? 1 : (SystemClock.uptimeMillis() == 0L ? 0 : -1)), "\u0017\n\b\u0005\u0006\u0015\u000b\u0015\u0016\b", (byte) (57 - (ExpandableListView.getPackedPositionForChild(0, 0) > 0L ? 1 : (ExpandableListView.getPackedPositionForChild(0, 0) == 0L ? 0 : -1)))).intern(), jSONObjectM93392);
        m93395().mo92069(jSONObjectM93392, k3, obj, t2);
        int i3 = f99131 + 119;
        f99132 = i3 % 128;
        if (i3 % 2 == 0) {
            throw null;
        }
    }

    /* JADX INFO: renamed from: ｋ */
    protected abstract String mo90785(T t2);

    @Override // com.json.adqualitysdk.sdk.p209i.InterfaceC13275q
    /* JADX INFO: renamed from: ｋ */
    public final void mo92071(JSONObject jSONObject, K k3, T t2) {
        f99131 = (f99132 + 17) % 128;
        JSONObject jSONObjectM93392 = m93392(jSONObject, t2);
        m93394(m93393("Қ㺇烼ꨬ\uec1a♣姻鎑헷༿䄙筴뻧", TextUtils.lastIndexOf("", '0', 0) + 14892).intern(), jSONObjectM93392);
        m93395().mo92071(jSONObjectM93392, k3, t2);
        int i3 = f99131 + 43;
        f99132 = i3 % 128;
        if (i3 % 2 == 0) {
            throw null;
        }
    }

    @Override // com.json.adqualitysdk.sdk.p209i.InterfaceC13275q
    /* JADX INFO: renamed from: ｋ */
    public final void mo92072(JSONObject jSONObject, K k3, Object obj, T t2) {
        f99132 = (f99131 + 47) % 128;
        JSONObject jSONObjectM93392 = m93392(jSONObject, t2);
        m93394(m93391((ExpandableListView.getPackedPositionForGroup(0) > 0L ? 1 : (ExpandableListView.getPackedPositionForGroup(0) == 0L ? 0 : -1)) + 11, "\u0001\u0002\u0005\b\t\u0000\u0006\u0011\u0007\u0003<", (byte) (TextUtils.lastIndexOf("", '0', 0, 0) + 3)).intern(), jSONObjectM93392);
        m93395().mo92072(jSONObjectM93392, k3, obj, t2);
        int i3 = f99131 + 121;
        f99132 = i3 % 128;
        if (i3 % 2 == 0) {
            throw null;
        }
    }

    @Override // com.json.adqualitysdk.sdk.p209i.InterfaceC13275q
    /* JADX INFO: renamed from: ﾇ */
    public final void mo92075(JSONObject jSONObject, K k3, T t2) {
        f99132 = (f99131 + 65) % 128;
        JSONObject jSONObjectM93392 = m93392(jSONObject, t2);
        m93394(m93391(14 - Color.argb(0, 0, 0, 0), "\u0015\u0000\u0007\u0015\u0001\bÐÐ\b\u0006\u001b\u000f\u0004\u0007", (byte) (91 - (ExpandableListView.getPackedPositionForChild(0, 0) > 0L ? 1 : (ExpandableListView.getPackedPositionForChild(0, 0) == 0L ? 0 : -1)))).intern(), jSONObjectM93392);
        m93395().mo92075(jSONObjectM93392, k3, t2);
        int i3 = f99131 + 59;
        f99132 = i3 % 128;
        if (i3 % 2 == 0) {
            throw null;
        }
    }

    /* JADX INFO: renamed from: ﾒ */
    public final void m93396(InterfaceC13275q<K, T> interfaceC13275q) {
        int i3 = f99131;
        int i4 = i3 + 43;
        f99132 = i4 % 128;
        int i5 = i4 % 2;
        this.f99136 = interfaceC13275q;
        if (i5 == 0) {
            throw null;
        }
        f99132 = (i3 + 49) % 128;
    }

    @Override // com.json.adqualitysdk.sdk.p209i.InterfaceC13275q
    /* JADX INFO: renamed from: ﾒ */
    public void mo90789(JSONObject jSONObject, K k3, T t2) {
        f99132 = (f99131 + 65) % 128;
        JSONObject jSONObjectM93392 = m93392(jSONObject, t2);
        m93394(m93393("Ҙ籆\uf50f湌\ue75c塍텋䩨썠䑳뵲㙴꼽\u2003餛መ講ఓ蕅", TextUtils.lastIndexOf("", '0', 0, 0) + 30972).intern(), jSONObjectM93392);
        m93395().mo90789(jSONObjectM93392, k3, t2);
        int i3 = f99132 + 55;
        f99131 = i3 % 128;
        if (i3 % 2 != 0) {
            throw null;
        }
    }

    @Override // com.json.adqualitysdk.sdk.p209i.InterfaceC13275q
    /* JADX INFO: renamed from: ﾒ */
    public final void mo92077(JSONObject jSONObject, K k3, Object obj, T t2) {
        f99132 = (f99131 + 11) % 128;
        JSONObject jSONObjectM93392 = m93392(jSONObject, t2);
        m93394(m93391(TextUtils.indexOf((CharSequence) "", '0', 0, 0) + 20, "\u0001\u0002\u0005\b\t\u0000\u0006\u0011\u0007\u0003\u0001\u000e\u000f\u0010\u000e\u0004\u0010\u0005D", (byte) (10 - (ViewConfiguration.getMinimumFlingVelocity() >> 16))).intern(), jSONObjectM93392);
        m93395().mo92077(jSONObjectM93392, k3, obj, t2);
        int i3 = f99131 + BuildConfig.API_LEVEL;
        f99132 = i3 % 128;
        if (i3 % 2 == 0) {
            int i4 = 23 / 0;
        }
    }
}
