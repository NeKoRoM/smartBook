package com.json.adqualitysdk.sdk.p209i;

import android.graphics.Color;
import android.graphics.ImageFormat;
import android.graphics.PointF;
import android.media.AudioTrack;
import android.os.Process;
import android.os.SystemClock;
import android.text.AndroidCharacter;
import android.text.TextUtils;
import android.util.TypedValue;
import android.view.Gravity;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.widget.ExpandableListView;
import com.applovin.exoplayer2.common.base.Ascii;
import com.google.android.gms.drive.MetadataChangeSet;
import com.google.api.Service;
import com.google.protobuf.DescriptorProtos;
import com.json.InterfaceC13347c3;
import io.appmetrica.analytics.BuildConfig;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.ironsource.adqualitysdk.sdk.i.db */
/* JADX INFO: loaded from: classes2.dex */
public class C13079db extends C13078da implements InterfaceC13060cj {

    /* JADX INFO: renamed from: ﭴ */
    private static int f97769 = 0;

    /* JADX INFO: renamed from: ﭸ */
    private static int f97770 = 1;

    /* JADX INFO: renamed from: ﱟ */
    private static char f97772 = 5;

    /* JADX INFO: renamed from: ﮐ */
    private EnumC13197hl f97774;

    /* JADX INFO: renamed from: ﱡ */
    private EnumC13197hl f97775;

    /* JADX INFO: renamed from: ﺙ */
    private static char[] f97773 = {'g', 'e', 't', 'S', 'o', 'u', 'r', 'c', 'U', 'l', 's', 'I', 'm', 'a', 'E', 'n', 'd', 'C', 'i', 'v', 'T', 'y', 'p', 'V', 'h'};

    /* JADX INFO: renamed from: ﮌ */
    private static long f97771 = 8188162223087455565L;

    /* JADX INFO: renamed from: ﾒ */
    private final List<String> f97781 = new ArrayList();

    /* JADX INFO: renamed from: ｋ */
    private final List<String> f97779 = new ArrayList();

    /* JADX INFO: renamed from: ﾇ */
    private final List<String> f97780 = new ArrayList();

    /* JADX INFO: renamed from: ﻛ */
    private final List<String> f97778 = new ArrayList();

    /* JADX INFO: renamed from: ﻐ */
    private final List<String> f97777 = new ArrayList();

    /* JADX INFO: renamed from: ﻏ */
    private JSONObject f97776 = new JSONObject();

    /* JADX INFO: renamed from: טּ */
    private JSONObject m92281() {
        JSONObject jSONObject = new JSONObject();
        try {
            EnumC13197hl enumC13197hl = this.f97775;
            if (enumC13197hl != null) {
                jSONObject.put(C13223ik.f98619, enumC13197hl.m92697());
                f97770 = (f97769 + 41) % 128;
            }
            EnumC13197hl enumC13197hl2 = this.f97774;
            if (enumC13197hl2 != null) {
                jSONObject.put(C13223ik.f98616, enumC13197hl2.m92697());
            }
            if (this.f97781.size() > 0) {
                jSONObject.put(C13223ik.f98617, new JSONArray((Collection) this.f97781));
            }
            if (this.f97779.size() > 0) {
                jSONObject.put(C13223ik.f98609, new JSONArray((Collection) this.f97779));
            }
            if (this.f97780.size() > 0) {
                jSONObject.put(C13223ik.f98613, new JSONArray((Collection) this.f97780));
            }
            if (this.f97778.size() > 0) {
                jSONObject.put(C13223ik.f98618, new JSONArray((Collection) this.f97778));
            }
            if (this.f97777.size() > 0) {
                jSONObject.put(C13223ik.f98614, new JSONArray((Collection) this.f97777));
            }
            if (this.f97776.length() > 0) {
                int i3 = f97770 + 25;
                f97769 = i3 % 128;
                if (i3 % 2 != 0) {
                    jSONObject.putOpt(C13223ik.f98615, this.f97776.toString());
                    throw null;
                }
                jSONObject.putOpt(C13223ik.f98615, this.f97776.toString());
            }
        } catch (JSONException unused) {
        }
        return jSONObject;
    }

    /* JADX INFO: renamed from: ﭖ */
    private JSONObject m92282() {
        int i3 = f97770;
        JSONObject jSONObject = this.f97776;
        int i4 = i3 + 27;
        f97769 = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 60 / 0;
        }
        return jSONObject;
    }

    /* JADX INFO: renamed from: ﭴ */
    private String m92283() {
        f97770 = (f97769 + 13) % 128;
        String strOptString = this.f97776.optString(C13223ik.f98607);
        f97770 = (f97769 + 33) % 128;
        return strOptString;
    }

    /* JADX INFO: renamed from: ﭸ */
    private String m92284() {
        f97769 = (f97770 + 39) % 128;
        String strOptString = this.f97776.optString(C13223ik.f98618);
        f97770 = (f97769 + 117) % 128;
        return strOptString;
    }

    /* JADX INFO: renamed from: ﮉ */
    private String m92285() {
        int i3 = f97770 + 119;
        f97769 = i3 % 128;
        if (i3 % 2 == 0) {
            return this.f97776.optString(C13223ik.f98613);
        }
        int i4 = 2 / 0;
        return this.f97776.optString(C13223ik.f98613);
    }

    /* JADX WARN: Code duplicated, block: B:10:0x002b  */
    /* JADX INFO: renamed from: ﮌ */
    private Object m92286() {
        boolean z2;
        f97769 = (f97770 + 45) % 128;
        if (this.f97781.size() <= 0) {
            f97770 = (f97769 + 33) % 128;
            if (this.f97779.size() > 0 || this.f97777.size() > 0) {
                z2 = true;
            } else {
                z2 = false;
            }
        } else {
            z2 = true;
        }
        return Boolean.valueOf(z2);
    }

    /* JADX INFO: renamed from: ﮌ */
    private void m92287(String str) {
        f97769 = (f97770 + 83) % 128;
        try {
            this.f97776.put(C13223ik.f98607, str);
            f97769 = (f97770 + BuildConfig.API_LEVEL) % 128;
        } catch (JSONException unused) {
        }
    }

    /* JADX INFO: renamed from: ﮐ */
    private String m92288() {
        int i3 = f97770 + 13;
        f97769 = i3 % 128;
        if (i3 % 2 == 0) {
            return this.f97776.optString(C13223ik.f98614);
        }
        this.f97776.optString(C13223ik.f98614);
        throw null;
    }

    /* JADX INFO: renamed from: ﮐ */
    private void m92289(String str) {
        int i3 = f97769 + 27;
        f97770 = i3 % 128;
        try {
            if (i3 % 2 == 0) {
                this.f97776.put(C13223ik.f98618, str);
                int i4 = 11 / 0;
            } else {
                this.f97776.put(C13223ik.f98618, str);
            }
            int i5 = f97769 + 37;
            f97770 = i5 % 128;
            if (i5 % 2 == 0) {
                throw null;
            }
        } catch (JSONException unused) {
        }
    }

    /* JADX INFO: renamed from: ﱟ */
    private String m92290() {
        f97769 = (f97770 + 113) % 128;
        String strOptString = this.f97776.optString(C13223ik.f98609);
        int i3 = f97769 + 23;
        f97770 = i3 % 128;
        if (i3 % 2 != 0) {
            return strOptString;
        }
        throw null;
    }

    /* JADX INFO: renamed from: ﱟ */
    private void m92291(String str) {
        f97769 = (f97770 + 77) % 128;
        try {
            this.f97776.put(C13223ik.f98613, str);
            f97770 = (f97769 + 39) % 128;
        } catch (JSONException unused) {
        }
    }

    /* JADX INFO: renamed from: ﱡ */
    private EnumC13197hl m92292() {
        int i3 = f97769;
        EnumC13197hl enumC13197hl = this.f97775;
        f97770 = (i3 + 59) % 128;
        return enumC13197hl;
    }

    /* JADX INFO: renamed from: ﱡ */
    private void m92293(String str) {
        f97769 = (f97770 + 43) % 128;
        try {
            this.f97776.put(C13223ik.f98617, str);
            int i3 = f97770 + 35;
            f97769 = i3 % 128;
            if (i3 % 2 != 0) {
                throw null;
            }
        } catch (JSONException unused) {
        }
    }

    /* JADX INFO: renamed from: ﺙ */
    private String m92294() {
        int i3 = f97770 + 15;
        f97769 = i3 % 128;
        if (i3 % 2 == 0) {
            return this.f97776.optString(C13223ik.f98617);
        }
        this.f97776.optString(C13223ik.f98617);
        throw null;
    }

    /* JADX INFO: renamed from: ﺙ */
    private void m92295(String str) {
        f97769 = (f97770 + InterfaceC13347c3.d.b.f99513d) % 128;
        try {
            this.f97776.put(C13223ik.f98609, str);
            int i3 = f97769 + 51;
            f97770 = i3 % 128;
            if (i3 % 2 == 0) {
                throw null;
            }
        } catch (JSONException unused) {
        }
    }

    /* JADX INFO: renamed from: ﻏ */
    private EnumC13197hl m92296() {
        int i3 = (f97770 + 43) % 128;
        f97769 = i3;
        EnumC13197hl enumC13197hl = this.f97774;
        int i4 = i3 + 117;
        f97770 = i4 % 128;
        if (i4 % 2 != 0) {
            return enumC13197hl;
        }
        throw null;
    }

    /* JADX INFO: renamed from: ﻏ */
    private void m92297(String str) {
        f97770 = (f97769 + InterfaceC13347c3.d.b.f99518i) % 128;
        try {
            this.f97776.put(C13223ik.f98614, str);
            int i3 = f97770 + InterfaceC13347c3.d.b.f99513d;
            f97769 = i3 % 128;
            if (i3 % 2 != 0) {
                int i4 = 15 / 0;
            }
        } catch (JSONException unused) {
        }
    }

    /* JADX INFO: renamed from: ﻐ */
    private List<String> m92298() {
        int i3 = (f97770 + 23) % 128;
        f97769 = i3;
        List<String> list = this.f97777;
        f97770 = (i3 + 87) % 128;
        return list;
    }

    /* JADX INFO: renamed from: ﻐ */
    private void m92299(EnumC13197hl enumC13197hl) {
        int i3 = f97770;
        f97769 = (i3 + 55) % 128;
        if (enumC13197hl != null) {
            int i4 = i3 + 99;
            f97769 = i4 % 128;
            int i5 = i4 % 2;
            this.f97774 = enumC13197hl;
            if (i5 != 0) {
                throw null;
            }
        }
        int i6 = f97769 + 83;
        f97770 = i6 % 128;
        if (i6 % 2 == 0) {
            throw null;
        }
    }

    /* JADX INFO: renamed from: ﻐ */
    private void m92300(String str) {
        f97769 = (f97770 + 93) % 128;
        m92317(str, this.f97779);
        f97770 = (f97769 + 69) % 128;
    }

    /* JADX INFO: renamed from: ﻐ */
    private void m92301(List<String> list) {
        f97770 = (f97769 + 123) % 128;
        m92319(list, this.f97781);
        int i3 = f97770 + 119;
        f97769 = i3 % 128;
        if (i3 % 2 != 0) {
            int i4 = 28 / 0;
        }
    }

    /* JADX INFO: renamed from: ﻐ */
    private void m92302(JSONObject jSONObject) {
        int i3 = f97770 + 3;
        f97769 = i3 % 128;
        int i4 = i3 % 2;
        this.f97776 = C13263jx.m93199(jSONObject);
        if (i4 != 0) {
            throw null;
        }
    }

    /* JADX INFO: renamed from: ﻛ */
    private static String m92303(String str, int i3) {
        String str2;
        Object charArray = str;
        if (str != null) {
            charArray = str.toCharArray();
        }
        char[] cArr = (char[]) charArray;
        synchronized (C13212i.f98522) {
            try {
                char[] cArrM92874 = C13212i.m92874(f97771, cArr, i3);
                C13212i.f98521 = 4;
                while (true) {
                    int i4 = C13212i.f98521;
                    if (i4 < cArrM92874.length) {
                        C13212i.f98520 = i4 - 4;
                        int i5 = C13212i.f98521;
                        cArrM92874[i5] = (char) (((long) (cArrM92874[i5] ^ cArrM92874[i5 % 4])) ^ (((long) C13212i.f98520) * f97771));
                        C13212i.f98521++;
                    } else {
                        str2 = new String(cArrM92874, 4, cArrM92874.length - 4);
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return str2;
    }

    /* JADX INFO: renamed from: ﻛ */
    private List<String> m92304() {
        int i3 = f97770;
        List<String> list = this.f97778;
        f97769 = (i3 + 83) % 128;
        return list;
    }

    /* JADX INFO: renamed from: ﻛ */
    private void m92305(String str) {
        f97770 = (f97769 + 113) % 128;
        m92317(str, this.f97777);
        int i3 = f97769 + 27;
        f97770 = i3 % 128;
        if (i3 % 2 == 0) {
            throw null;
        }
    }

    /* JADX INFO: renamed from: ﻛ */
    private void m92306(List<String> list) {
        int i3 = f97769 + InterfaceC13347c3.d.b.f99513d;
        f97770 = i3 % 128;
        if (i3 % 2 != 0) {
            m92319(list, this.f97780);
        } else {
            m92319(list, this.f97780);
            throw null;
        }
    }

    /* JADX INFO: renamed from: ｋ */
    private static String m92307(int i3, byte b3, String str) {
        String str2;
        Object charArray = str;
        if (str != null) {
            charArray = str.toCharArray();
        }
        char[] cArr = (char[]) charArray;
        synchronized (C13185h.f98353) {
            try {
                char[] cArr2 = f97773;
                char c3 = f97772;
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

    /* JADX INFO: renamed from: ｋ */
    private List<String> m92308() {
        int i3 = f97770;
        int i4 = i3 + 13;
        f97769 = i4 % 128;
        if (i4 % 2 != 0) {
            throw null;
        }
        List<String> list = this.f97780;
        f97769 = (i3 + InterfaceC13347c3.d.b.f99518i) % 128;
        return list;
    }

    /* JADX INFO: renamed from: ｋ */
    private void m92309(EnumC13197hl enumC13197hl) {
        int i3 = f97769;
        f97770 = (i3 + 101) % 128;
        if (enumC13197hl != null) {
            f97770 = (i3 + 83) % 128;
            this.f97775 = enumC13197hl;
        }
    }

    /* JADX INFO: renamed from: ｋ */
    private void m92310(String str) {
        int i3 = f97770 + 123;
        f97769 = i3 % 128;
        if (i3 % 2 == 0) {
            m92317(str, this.f97780);
        } else {
            m92317(str, this.f97780);
            throw null;
        }
    }

    /* JADX INFO: renamed from: ｋ */
    private void m92311(List<String> list) {
        int i3 = f97769 + 83;
        f97770 = i3 % 128;
        if (i3 % 2 != 0) {
            m92319(list, this.f97779);
        } else {
            m92319(list, this.f97779);
            int i4 = 37 / 0;
        }
    }

    /* JADX INFO: renamed from: ﾇ */
    private List<String> m92312() {
        int i3 = (f97769 + 31) % 128;
        f97770 = i3;
        List<String> list = this.f97781;
        f97769 = (i3 + 53) % 128;
        return list;
    }

    /* JADX INFO: renamed from: ﾇ */
    private void m92313(String str) {
        f97769 = (f97770 + 113) % 128;
        m92317(str, this.f97778);
        int i3 = f97769 + 43;
        f97770 = i3 % 128;
        if (i3 % 2 == 0) {
            int i4 = 75 / 0;
        }
    }

    /* JADX INFO: renamed from: ﾇ */
    private void m92314(List<String> list) {
        int i3 = f97770 + 11;
        f97769 = i3 % 128;
        if (i3 % 2 != 0) {
            m92319(list, this.f97777);
            int i4 = 93 / 0;
        } else {
            m92319(list, this.f97777);
        }
        f97769 = (f97770 + 37) % 128;
    }

    /* JADX INFO: renamed from: ﾒ */
    private List<String> m92315() {
        int i3 = (f97769 + 11) % 128;
        f97770 = i3;
        List<String> list = this.f97779;
        f97769 = (i3 + 29) % 128;
        return list;
    }

    /* JADX INFO: renamed from: ﾒ */
    private void m92316(String str) {
        int i3 = f97770 + 57;
        f97769 = i3 % 128;
        if (i3 % 2 == 0) {
            m92317(str, this.f97781);
        } else {
            m92317(str, this.f97781);
            int i4 = 93 / 0;
        }
    }

    /* JADX WARN: Code duplicated, block: B:11:0x0025  */
    /* JADX WARN: Code duplicated, block: B:13:0x0031  */
    /* JADX WARN: Code duplicated, block: B:15:0x0037  */
    /* JADX WARN: Code duplicated, block: B:16:0x0043  */
    /* JADX INFO: renamed from: ﾒ */
    private static void m92317(String str, List<String> list) {
        int i3;
        int i4 = (f97770 + 101) % 128;
        f97769 = i4;
        if (list != null) {
            int i5 = i4 + BuildConfig.API_LEVEL;
            f97770 = i5 % 128;
            if (i5 % 2 == 0) {
                int i6 = 59 / 0;
                if (!TextUtils.isEmpty(str)) {
                    i3 = f97769 + 27;
                    f97770 = i3 % 128;
                    if (i3 % 2 != 0) {
                        list.contains(str);
                        throw null;
                    }
                    if (!list.contains(str)) {
                        list.add(str);
                        f97769 = (f97770 + 117) % 128;
                    }
                }
            } else if (!TextUtils.isEmpty(str)) {
                i3 = f97769 + 27;
                f97770 = i3 % 128;
                if (i3 % 2 != 0) {
                    list.contains(str);
                    throw null;
                }
                if (!list.contains(str)) {
                    list.add(str);
                    f97769 = (f97770 + 117) % 128;
                }
            }
        }
        f97769 = (f97770 + 73) % 128;
    }

    /* JADX INFO: renamed from: ﾒ */
    private void m92318(List<String> list) {
        f97770 = (f97769 + InterfaceC13347c3.d.b.f99518i) % 128;
        m92319(list, this.f97778);
        int i3 = f97770 + 19;
        f97769 = i3 % 128;
        if (i3 % 2 != 0) {
            throw null;
        }
    }

    /* JADX INFO: renamed from: ﾒ */
    private static void m92319(List<String> list, List<String> list2) {
        if (list != null) {
            f97769 = (f97770 + 7) % 128;
            Iterator<String> it = list.iterator();
            f97769 = (f97770 + 121) % 128;
            while (it.hasNext()) {
                m92317(it.next(), list2);
            }
        }
        int i3 = f97770 + 75;
        f97769 = i3 % 128;
        if (i3 % 2 != 0) {
            int i4 = 65 / 0;
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:6:0x0033  */
    @Override // com.json.adqualitysdk.sdk.p209i.InterfaceC13060cj
    /* JADX INFO: renamed from: ﻛ */
    public final Object mo91210(String str, List<Object> list, InterfaceC13058ch interfaceC13058ch) {
        byte b3;
        int i3 = f97769 + 11;
        f97770 = i3 % 128;
        if (i3 % 2 == 0) {
            str.hashCode();
            throw null;
        }
        switch (str.hashCode()) {
            case -1836320845:
                if (!str.equals(m92303("\uda4a\uda2b\ue8ab\u2073斂㪍㹔駠\uef11⩟濏\ue32c끇Ὃꔃⱷ", -TextUtils.lastIndexOf("", '0', 0, 0)).intern())) {
                    b3 = -1;
                } else {
                    b3 = 7;
                }
                break;
            case -1833890347:
                if (!str.equals(m92307(10 - (ExpandableListView.getPackedPositionForChild(0, 0) > 0L ? 1 : (ExpandableListView.getPackedPositionForChild(0, 0) == 0L ? 0 : -1)), (byte) (39 - (PointF.length(0.0f, 0.0f) > 0.0f ? 1 : (PointF.length(0.0f, 0.0f) == 0.0f ? 0 : -1))), "\u000b\u0012\u0015\u0010\r\u000e\u0001\u0002\t\u0007\u0093").intern())) {
                    b3 = -1;
                } else {
                    b3 = 9;
                }
                break;
            case -1803337567:
                if (!str.equals(m92307((Process.myPid() >> 22) + 19, (byte) (17 - View.MeasureSpec.makeMeasureSpec(0, 0)), "\u000b\u0000\u0004\f\u0010\u0011\u0012\f\u000b\u0015\t\u0007\b\u0004\u0000\t\u0007\bv").intern())) {
                    b3 = -1;
                } else {
                    b3 = Ascii.ESC;
                }
                break;
            case -1712168770:
                if (!str.equals(m92303("훙횸趉퓪 츔\\ꟲ\ue38e佧魊\udd12볃穐军", -TextUtils.indexOf((CharSequence) "", '0', 0)).intern())) {
                    b3 = -1;
                } else {
                    b3 = Ascii.f52490SO;
                }
                break;
            case -1409157227:
                if (!str.equals(m92307(((byte) KeyEvent.getModifierMetaStateMask()) + Ascii.f52490SO, (byte) ((ViewConfiguration.getScrollDefaultDelay() >> 16) + 45), "\u0001\u0002\u0003\u0004\u0000\t\u0007\b\u0003\u0006\u0007\u0005 ").intern())) {
                    b3 = -1;
                } else {
                    b3 = 0;
                }
                break;
            case -1362450249:
                if (!str.equals(m92303("顦頎\udeb0쓦厜\ude0f糸\udb5c괠᱔證ꆗ\uf267⥳䆁滾ޔ\uf23f线", -TextUtils.lastIndexOf("", '0')).intern())) {
                    b3 = -1;
                } else {
                    b3 = 33;
                }
                break;
            case -1273813711:
                if (!str.equals(m92303("캥컖蒃݇ফᶩᘻ놊ﯸ䙦䣬쭏꒘獄舩Ч兖ꠟ봃凛ᨐ", 1 - View.getDefaultSize(0, 0)).intern())) {
                    b3 = -1;
                } else {
                    int i4 = f97769 + 97;
                    f97770 = i4 % 128;
                    b3 = i4 % 2 != 0 ? Ascii.ETB : (byte) 34;
                }
                break;
            case -1249364341:
                if (!str.equals(m92303("×°缙쨚\uf231탴㡸鿛㖐뷨", (ViewConfiguration.getEdgeSlop() >> 16) + 1).intern())) {
                    b3 = -1;
                } else {
                    int i5 = f97769 + 73;
                    f97770 = i5 % 128;
                    b3 = i5 % 2 != 0 ? Ascii.f52492US : (byte) 68;
                }
                break;
            case -1245993915:
                if (!str.equals(m92307((ExpandableListView.getPackedPositionForChild(0, 0) > 0L ? 1 : (ExpandableListView.getPackedPositionForChild(0, 0) == 0L ? 0 : -1)) + 18, (byte) (98 - TextUtils.indexOf((CharSequence) "", '0', 0)), "\u0001\u0002\u0001\f\r\u000e\u0001\u0002\t\u0007\b\u0004\u0000\t\u0007\bÈ").intern())) {
                    b3 = -1;
                } else {
                    b3 = Ascii.SYN;
                }
                break;
            case -1190960472:
                if (!str.equals(m92303("ꆳꇔ䠓\ue9a8씻\uf346썵擑铵諷ꘇḚ쮲뿐泏텩㹀撏召蒕甆⩄ڱ뾭ꯙ", (SystemClock.currentThreadTimeMillis() > (-1L) ? 1 : (SystemClock.currentThreadTimeMillis() == (-1L) ? 0 : -1))).intern())) {
                    b3 = -1;
                } else {
                    b3 = Ascii.f52484GS;
                }
                break;
            case -1099149698:
                if (!str.equals(m92303("磏碨⩜\udf63ꝴ얍\ue611䆳䶕\ue8b9郮㭫ዕ\udd8d娢\uf42c\ue736۔攡ꇻ걩䠤そ髟犻뵨", -TextUtils.lastIndexOf("", '0', 0, 0)).intern())) {
                    b3 = -1;
                } else {
                    b3 = 6;
                }
                break;
            case -1091371232:
                b3 = 8;
                if (!str.equals(m92303("鼉齨寚ٴ훳ᲊ\udf36碂꩒餮䧈Ɏ\uf504갺茄촕æ", (TypedValue.complexToFraction(0, 0.0f, 0.0f) > 0.0f ? 1 : (TypedValue.complexToFraction(0, 0.0f, 0.0f) == 0.0f ? 0 : -1)) + 1).intern())) {
                    b3 = -1;
                }
                break;
            case -1016025794:
                if (!str.equals(m92307(12 - (ViewConfiguration.getScrollBarSize() >> 8), (byte) (110 - TextUtils.getOffsetAfter("", 0)), "\u000b\u0012\u0015\u0010\r\u000e\u0001\u0002\t\u0007\u0005\u000e").intern())) {
                    b3 = -1;
                } else {
                    b3 = 10;
                }
                break;
            case -924327250:
                if (!str.equals(m92307((AudioTrack.getMaxVolume() > 0.0f ? 1 : (AudioTrack.getMaxVolume() == 0.0f ? 0 : -1)) + 13, (byte) (Color.rgb(0, 0, 0) + 16777320), "\u000b\u0012\u0013\u000b\u0010\u0011\u0012\f\u000b\u0015\t\u0007\u0005\u000e").intern())) {
                    b3 = -1;
                } else {
                    b3 = Ascii.f52482FF;
                }
                break;
            case -905814529:
                if (!str.equals(m92303("刊剹₈ⴉ궠㟧繕\ud9f6杍\ue279", (ViewConfiguration.getGlobalActionKeyTimeout() > 0L ? 1 : (ViewConfiguration.getGlobalActionKeyTimeout() == 0L ? 0 : -1))).intern())) {
                    b3 = -1;
                } else {
                    b3 = 32;
                }
                break;
            case -890333697:
                if (!str.equals(m92307(Color.alpha(0) + 15, (byte) ((TypedValue.complexToFraction(0, 0.0f, 0.0f) > 0.0f ? 1 : (TypedValue.complexToFraction(0, 0.0f, 0.0f) == 0.0f ? 0 : -1)) + MetadataChangeSet.CUSTOM_PROPERTY_SIZE_LIMIT_BYTES), "\u0001\u0002\u0007\u0016\u000b\u0006\f\u0003\u0013\u000f\u0000\u0015\u0016\u0017á").intern())) {
                    b3 = -1;
                } else {
                    b3 = 5;
                }
                break;
            case -887729623:
                if (str.equals(m92307(KeyEvent.keyCodeFromString("") + 12, (byte) (100 - TextUtils.indexOf("", "")), "\u0001\u0002\u0001\f\r\u000e\u0001\u0002\t\u0007\u0005\u000e").intern())) {
                    f97770 = (f97769 + 9) % 128;
                    b3 = 1;
                } else {
                    b3 = -1;
                }
                break;
            case -869156349:
                if (!str.equals(m92303("ﰄﱰ繥읮\uf347\uddbeꛁŕ쥟벊", TextUtils.getOffsetAfter("", 0) + 1).intern())) {
                    b3 = -1;
                }
                break;
            case -747967915:
                if (!str.equals(m92303("\uea64\uea05ழ顤蚝芚裻⽕\udf33쥚ퟄ喵聾ﱭ", TextUtils.getTrimmedLength("") + 1).intern())) {
                    b3 = -1;
                } else {
                    b3 = Ascii.f52480CR;
                }
                break;
            case -333660891:
                if (!str.equals(m92307(17 - (ViewConfiguration.getWindowTouchSlop() >> 8), (byte) (Gravity.getAbsoluteGravity(0, 0) + 99), "\u0001\u0002\u0003\u0016\u0013\u0011\u0002\u0000\t\u0007\b\u0004\u0000\t\u0007\bÈ").intern())) {
                    b3 = -1;
                } else {
                    b3 = Ascii.CAN;
                }
                break;
            case -259609707:
                if (!str.equals(m92303("⩼⨛䢃⼒얫㗼㞘逺ἦ試悟\ueae2䁦뽒ꩅ▥떌搹镋灮ﻞ⫽쀝", (TypedValue.complexToFloat(0) > 0.0f ? 1 : (TypedValue.complexToFloat(0) == 0.0f ? 0 : -1)) + 1).intern())) {
                    b3 = -1;
                } else {
                    f97769 = (f97770 + 29) % 128;
                    b3 = Ascii.f52483FS;
                }
                break;
            case -140869031:
                if (!str.equals(m92307(Color.blue(0) + 18, (byte) ((ViewConfiguration.getJumpTapTimeout() >> 16) + InterfaceC13347c3.d.b.f99513d), "\u0001\u0002\u0003\u0004\u0000\t\u0007\b\u0003\u0006\u0007\u0005\u0004\u0000\u0006\u0007\u0006\u0002").intern())) {
                    b3 = -1;
                } else {
                    b3 = Ascii.DC4;
                }
                break;
            case 20418827:
                if (!str.equals(m92303("曘暫뀝둗㴵꺹壶ｒ厞狹ﯸ薙\u0cd9䟞\u3130䫭綠鲄ค", Color.blue(0) + 1).intern())) {
                    b3 = -1;
                } else {
                    b3 = 17;
                }
                break;
            case 108267695:
                if (str.equals(m92307((ExpandableListView.getPackedPositionForChild(0, 0) > 0L ? 1 : (ExpandableListView.getPackedPositionForChild(0, 0) == 0L ? 0 : -1)) + 17, (byte) ((AudioTrack.getMaxVolume() > 0.0f ? 1 : (AudioTrack.getMaxVolume() == 0.0f ? 0 : -1)) + 38), "\u000b\u0000\u0001\f\t\u0002\u0012\u0005\u0007\u0005\u0004\u0000\u0006\u0007\u0006\u0002").intern())) {
                    b3 = Ascii.f52481EM;
                } else {
                    b3 = -1;
                }
                break;
            case 177098421:
                if (!str.equals(m92307(ExpandableListView.getPackedPositionChild(0L) + 12, (byte) ((ViewConfiguration.getZoomControlsTimeout() > 0L ? 1 : (ViewConfiguration.getZoomControlsTimeout() == 0L ? 0 : -1)) + InterfaceC13347c3.d.b.f99516g), "\u000b\u0012\u0012\u0015\u0013\u0011\u0002\u0000\t\u0007Ú").intern())) {
                    b3 = -1;
                } else {
                    b3 = Ascii.f52489SI;
                }
                break;
            case 213978610:
                if (!str.equals(m92303("\uaa3fꩌ쎽\udccb井옥ⱏ语齥Ř鍆\uf135쀥㑬妊㹲㗆\uef35暉殥纙ꇅ㏵傁ꁋ咉", 1 - (AudioTrack.getMinVolume() > 0.0f ? 1 : (AudioTrack.getMinVolume() == 0.0f ? 0 : -1))).intern())) {
                    b3 = -1;
                } else {
                    b3 = Ascii.DC2;
                }
                break;
            case 779164621:
                if (!str.equals(m92307(18 - View.MeasureSpec.getMode(0), (byte) (ExpandableListView.getPackedPositionChild(0L) + 43), "\u000b\u0000\u0003\u0004\u0000\t\u0007\b\u0003\u0006\u0007\u0005\u0004\u0000\u0006\u0007\u0006\u0002").intern())) {
                    b3 = -1;
                } else {
                    b3 = 19;
                }
                break;
            case 801466981:
                if (!str.equals(m92303("胎肯劋縲\udfa2擌\ud7ff灝떔遮ㆿઅ\uead4ꕚﭥ엂Ἶ", 1 - (ViewConfiguration.getMaximumDrawingCacheSize() >> 24)).intern())) {
                    b3 = -1;
                } else {
                    b3 = Ascii.f52493VT;
                }
                break;
            case 1195083870:
                if (!str.equals(m92307(TextUtils.indexOf((CharSequence) "", '0') + 13, (byte) (21 - (KeyEvent.getMaxKeyCode() >> 16)), "\u000b\u0012\u0012\u0015\u0013\u0011\u0002\u0000\t\u0007\u0005\u000e").intern())) {
                    b3 = -1;
                } else {
                    b3 = Ascii.DLE;
                }
                break;
            case 1323380041:
                if (!str.equals(m92303("䍲䌕샘눘䷰ꣶ萕⎤瘯Ƚﶳ奡⥏㜟㝶阩", -ImageFormat.getBitsPerPixel(0)).intern())) {
                    b3 = -1;
                } else {
                    b3 = 2;
                }
                break;
            case 1340011123:
                if (!str.equals(m92303("ﺻﻜ鄾βᰖᥜ壘廤쯬叐䰒␄钡曧蛃", '1' - AndroidCharacter.getMirror('0')).intern())) {
                    b3 = -1;
                } else {
                    f97770 = (f97769 + 89) % 128;
                    b3 = 3;
                }
                break;
            case 1345250484:
                if (!str.equals(m92303("횢훑歉賹\ue661阗Иꎼ\ue3e4ꦭ썖\ud977벣鲊ঞᘄ䥑䟕㚽䏸ȗञ揠磀\udcc8", TextUtils.getCapsMode("", 0, 0) + 1).intern())) {
                    b3 = -1;
                } else {
                    b3 = Ascii.f52488RS;
                }
                break;
            case 1939710523:
                if (!str.equals(m92307((ViewConfiguration.getJumpTapTimeout() >> 16) + 16, (byte) (23 - (ViewConfiguration.getScrollDefaultDelay() >> 16)), "\u0001\u0002\u0001\f\t\u0002\u0012\u0005\u0007\u0005\u0004\u0000\u0006\u0007\u0006\u0002").intern())) {
                    b3 = -1;
                } else {
                    b3 = Ascii.SUB;
                }
                break;
            case 2108820561:
                if (!str.equals(m92307((ViewConfiguration.getKeyRepeatTimeout() >> 16) + 17, (byte) ((KeyEvent.getMaxKeyCode() >> 16) + 47), "\u000b\u0000\u0001\f\r\u000e\u0001\u0002\t\u0007\b\u0004\u0000\t\u0007\b\u0094").intern())) {
                    b3 = -1;
                } else {
                    b3 = Ascii.NAK;
                }
                break;
            case 2109208793:
                if (!str.equals(m92307(14 - (AudioTrack.getMinVolume() > 0.0f ? 1 : (AudioTrack.getMinVolume() == 0.0f ? 0 : -1)), (byte) (Color.green(0) + 84), "\u0001\u0002\u0004\f\u0010\u0011\u0012\f\u000b\u0015\t\u0007\u0005\u000e").intern())) {
                    b3 = -1;
                } else {
                    b3 = 4;
                }
                break;
            default:
                b3 = -1;
                break;
        }
        switch (b3) {
            case 0:
                return m92312();
            case 1:
                return m92315();
            case 2:
                return m92298();
            case 3:
                return m92304();
            case 4:
                return m92308();
            case 5:
                return Integer.valueOf(m92292().m92697());
            case 6:
                return Integer.valueOf(m92296().m92697());
            case 7:
                m92316((String) C13078da.m92277(list, 0, String.class));
                return null;
            case 8:
                m92301((List<String>) C13078da.m92277(list, 0, List.class));
                return null;
            case 9:
                m92300((String) C13078da.m92277(list, 0, String.class));
                return null;
            case 10:
                m92311((List<String>) C13078da.m92277(list, 0, List.class));
                return null;
            case 11:
                m92310((String) C13078da.m92277(list, 0, String.class));
                return null;
            case 12:
                m92306((List<String>) C13078da.m92277(list, 0, List.class));
                return null;
            case 13:
                m92313((String) C13078da.m92277(list, 0, String.class));
                return null;
            case 14:
                m92318((List<String>) C13078da.m92277(list, 0, List.class));
                return null;
            case 15:
                m92305((String) C13078da.m92277(list, 0, String.class));
                return null;
            case 16:
                m92314((List<String>) C13078da.m92277(list, 0, List.class));
                return null;
            case 17:
                m92309(EnumC13197hl.m92695(((Integer) C13078da.m92277(list, 0, Integer.class)).intValue()));
                return null;
            case 18:
                m92299(EnumC13197hl.m92695(((Integer) C13078da.m92277(list, 0, Integer.class)).intValue()));
                return null;
            case 19:
                m92293((String) C13078da.m92277(list, 0, String.class));
                return null;
            case 20:
                return m92294();
            case 21:
                m92295((String) C13078da.m92277(list, 0, String.class));
                return null;
            case 22:
                return m92290();
            case 23:
                m92297((String) C13078da.m92277(list, 0, String.class));
                return null;
            case 24:
                return m92288();
            case 25:
                m92289((String) C13078da.m92277(list, 0, String.class));
                return null;
            case 26:
                return m92284();
            case 27:
                m92291((String) C13078da.m92277(list, 0, String.class));
                return null;
            case Service.MONITORING_FIELD_NUMBER /* 28 */:
                return m92285();
            case 29:
                return m92282();
            case 30:
                m92302((JSONObject) C13078da.m92277(list, 0, JSONObject.class));
                return null;
            case DescriptorProtos.FileOptions.CC_ENABLE_ARENAS_FIELD_NUMBER /* 31 */:
                return m92283();
            case 32:
                m92287((String) C13078da.m92277(list, 0, String.class));
                return null;
            case 33:
                return m92286();
            case DescriptorProtos.MethodOptions.IDEMPOTENCY_LEVEL_FIELD_NUMBER /* 34 */:
                return m92281();
            default:
                return null;
        }
    }
}
