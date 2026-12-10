package com.json.adqualitysdk.sdk.p209i;

import android.graphics.Color;
import android.graphics.ImageFormat;
import android.graphics.PointF;
import android.media.AudioTrack;
import android.os.Process;
import android.os.SystemClock;
import android.text.TextUtils;
import android.util.TypedValue;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.widget.ExpandableListView;
import com.applovin.exoplayer2.common.base.Ascii;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.Iterator;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.ironsource.adqualitysdk.sdk.i.dj */
/* JADX INFO: loaded from: classes.dex */
public final class C13087dj {

    /* JADX INFO: renamed from: リ */
    private static int f97853 = 1;

    /* JADX INFO: renamed from: 乁 */
    private static int f97854 = 0;

    /* JADX INFO: renamed from: טּ */
    private static short[] f97857 = null;

    /* JADX INFO: renamed from: ﭖ */
    private static int f97860 = 34;

    /* JADX INFO: renamed from: ﭴ */
    private static int f97861 = 1048786904;

    /* JADX INFO: renamed from: ﮌ */
    private static int f97863 = 758297885;

    /* JADX INFO: renamed from: ﮉ */
    private Map<String, C13085dh> f97864;

    /* JADX INFO: renamed from: ﮐ */
    private C13091dn f97865;

    /* JADX INFO: renamed from: ﱟ */
    private String f97866;

    /* JADX INFO: renamed from: ﱡ */
    private String f97867;

    /* JADX INFO: renamed from: ﺙ */
    private String f97868;

    /* JADX INFO: renamed from: ﻏ */
    private C13094dq f97869;

    /* JADX INFO: renamed from: ﻐ */
    private String f97870;

    /* JADX INFO: renamed from: ﻛ */
    private String f97871;

    /* JADX INFO: renamed from: ｋ */
    private String f97872;

    /* JADX INFO: renamed from: ﾇ */
    private C13094dq f97873;

    /* JADX INFO: renamed from: ﾒ */
    private JSONObject f97874;

    /* JADX INFO: renamed from: ﭸ */
    private static byte[] f97862 = {78, -70, 69, -66, 74, 85, -109, 94, -77, -70, -69, 76, 67, 3, Ascii.NAK, -33, 19, -16, 40, -46, 19, -3, Ascii.DC2, -11, -4, -17, 0, 0, 0, 0};

    /* JADX INFO: renamed from: 爫 */
    private static char f97855 = 32647;

    /* JADX INFO: renamed from: ףּ */
    private static char f97859 = 14691;

    /* JADX INFO: renamed from: ﬤ */
    private static char f97856 = 55295;

    /* JADX INFO: renamed from: סּ */
    private static char f97858 = 61143;

    public C13087dj(String str, C13094dq c13094dq) {
        try {
            JSONObject jSONObject = new JSONObject(str);
            this.f97874 = jSONObject;
            this.f97873 = c13094dq;
            this.f97870 = jSONObject.optString(m92419((ViewConfiguration.getMaximumFlingVelocity() >> 16) - 758297775, (-1048786903) - (SystemClock.uptimeMillis() > 0L ? 1 : (SystemClock.uptimeMillis() == 0L ? 0 : -1)), TextUtils.indexOf((CharSequence) "", '0') - 29, (short) (TypedValue.complexToFraction(0, 0.0f, 0.0f) > 0.0f ? 1 : (TypedValue.complexToFraction(0, 0.0f, 0.0f) == 0.0f ? 0 : -1)), (byte) (TextUtils.indexOf("", "", 0, 0) - 74)).intern());
            this.f97871 = this.f97874.optString(m92419(TextUtils.indexOf("", "", 0) - 758297785, TextUtils.indexOf((CharSequence) "", '0', 0, 0) - 1048786900, (ViewConfiguration.getMaximumFlingVelocity() >> 16) - 23, (short) View.resolveSize(0, 0), (byte) (69 - TextUtils.lastIndexOf("", '0', 0))).intern());
            this.f97872 = this.f97874.optString(m92420("옺㠐㒚袶款춰Ⅱ듑", (ViewConfiguration.getTouchSlop() >> 8) + 7).intern());
            this.f97867 = this.f97874.optString(m92420("舞璭\ue631㡕㈾\ud9b6", 6 - (ViewConfiguration.getFadingEdgeLength() >> 16)).intern());
            this.f97866 = this.f97874.optString(m92419((Process.myTid() >> 22) - 758297776, TextUtils.indexOf((CharSequence) "", '0') - 1048786890, Color.alpha(0) - 28, (short) Color.alpha(0), (byte) (3 - MotionEvent.axisFromString(""))).intern());
            if (this.f97874.has(m92420("괡됨쟢䦠褒綛饃揻䝕艹岵\u1ae6", 12 - (AudioTrack.getMinVolume() > 0.0f ? 1 : (AudioTrack.getMinVolume() == 0.0f ? 0 : -1))).intern())) {
                m92418(this.f97874.optJSONObject(m92420("괡됨쟢䦠褒綛饃揻䝕艹岵\u1ae6", 13 - (ViewConfiguration.getZoomControlsTimeout() > 0L ? 1 : (ViewConfiguration.getZoomControlsTimeout() == 0L ? 0 : -1))).intern()));
            }
        } catch (Throwable th) {
            C13066cp.m92184(this.f97870, m92420("䉵\ue2a7鐁\uf2f7峻瞐釬㷛詀谾ⰲ雿\ud89f糫띸⨩\ud864쾑\uf366濆冃龦鷋㏉띸⨩\ud864쾑\ufdda몦价\ue1e9", 30 - TextUtils.lastIndexOf("", '0', 0, 0)).intern(), th);
        }
    }

    /* JADX INFO: renamed from: ﻐ */
    static /* synthetic */ String m92417(C13087dj c13087dj) {
        int i3 = f97853 + 17;
        f97854 = i3 % 128;
        int i4 = i3 % 2;
        String str = c13087dj.f97870;
        if (i4 != 0) {
            int i5 = 72 / 0;
        }
        return str;
    }

    /* JADX INFO: renamed from: ﾇ */
    private void m92418(JSONObject jSONObject) {
        int i3 = f97853 + 107;
        f97854 = i3 % 128;
        if (i3 % 2 != 0) {
            jSONObject.keys();
            throw null;
        }
        Iterator<String> itKeys = jSONObject.keys();
        while (itKeys.hasNext()) {
            f97853 = (f97854 + 43) % 128;
            String next = itKeys.next();
            this.f97873.m92509(next, jSONObject.opt(next));
        }
    }

    /* JADX INFO: renamed from: ﾒ */
    private static String m92419(int i3, int i4, int i5, short s2, byte b3) {
        String string;
        synchronized (C13271m.f99031) {
            try {
                StringBuilder sb = new StringBuilder();
                int i6 = f97860;
                int i7 = i5 + i6;
                int i8 = i7 == -1 ? 1 : 0;
                if (i8 != 0) {
                    byte[] bArr = f97862;
                    i7 = bArr != null ? (byte) (bArr[f97861 + i4] + i6) : (short) (f97857[f97861 + i4] + i6);
                }
                if (i7 > 0) {
                    C13271m.f99036 = ((i4 + i7) - 2) + f97861 + i8;
                    C13271m.f99032 = b3;
                    char c3 = (char) (i3 + f97863);
                    C13271m.f99033 = c3;
                    sb.append(c3);
                    C13271m.f99035 = C13271m.f99033;
                    C13271m.f99034 = 1;
                    while (C13271m.f99034 < i7) {
                        byte[] bArr2 = f97862;
                        if (bArr2 != null) {
                            int i9 = C13271m.f99036;
                            C13271m.f99036 = i9 - 1;
                            C13271m.f99033 = (char) (C13271m.f99035 + (((byte) (bArr2[i9] + s2)) ^ C13271m.f99032));
                        } else {
                            short[] sArr = f97857;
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

    /* JADX INFO: renamed from: ﾒ */
    private static String m92420(String str, int i3) {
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
                            char c5 = (char) (c3 - (((c4 + i5) ^ ((c4 << 4) + f97855)) ^ ((c4 >>> 5) + f97856)));
                            cArr3[1] = c5;
                            cArr3[0] = (char) (c4 - (((c5 >>> 5) + f97859) ^ ((c5 + i5) ^ ((c5 << 4) + f97858))));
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

    /* JADX INFO: renamed from: ﱟ */
    public final C13094dq m92421() {
        f97854 = (f97853 + 41) % 128;
        if (this.f97869 == null) {
            C13094dq c13094dq = new C13094dq(C13263jx.m93197(this.f97874.optJSONObject(m92420("ĸꈢ䝕艹岵\u1ae6", 6 - (PointF.length(0.0f, 0.0f) > 0.0f ? 1 : (PointF.length(0.0f, 0.0f) == 0.0f ? 0 : -1))).intern()), new C13263jx.e<Object>() { // from class: com.ironsource.adqualitysdk.sdk.i.dj.4

                /* JADX INFO: renamed from: ﻐ */
                private static int f97876 = 1;

                /* JADX INFO: renamed from: ﾇ */
                private static int f97877 = 0;

                /* JADX INFO: renamed from: ﾒ */
                private static int f97878 = 60;

                /* JADX INFO: renamed from: ﻛ */
                private static String m92430(boolean z2, String str, int i3, int i4, int i5) {
                    String str2;
                    Object charArray = str;
                    if (str != null) {
                        charArray = str.toCharArray();
                    }
                    char[] cArr = (char[]) charArray;
                    synchronized (C12995a.f96254) {
                        try {
                            char[] cArr2 = new char[i4];
                            C12995a.f96253 = 0;
                            while (true) {
                                int i6 = C12995a.f96253;
                                if (i6 >= i4) {
                                    break;
                                }
                                C12995a.f96251 = cArr[i6];
                                cArr2[C12995a.f96253] = (char) (C12995a.f96251 + i3);
                                int i7 = C12995a.f96253;
                                cArr2[i7] = (char) (cArr2[i7] - f97878);
                                C12995a.f96253 = i7 + 1;
                            }
                            if (i5 > 0) {
                                C12995a.f96252 = i5;
                                char[] cArr3 = new char[i4];
                                System.arraycopy(cArr2, 0, cArr3, 0, i4);
                                int i8 = C12995a.f96252;
                                System.arraycopy(cArr3, 0, cArr2, i4 - i8, i8);
                                int i9 = C12995a.f96252;
                                System.arraycopy(cArr3, i9, cArr2, 0, i4 - i9);
                            }
                            if (z2) {
                                char[] cArr4 = new char[i4];
                                C12995a.f96253 = 0;
                                while (true) {
                                    int i10 = C12995a.f96253;
                                    if (i10 >= i4) {
                                        break;
                                    }
                                    cArr4[i10] = cArr2[(i4 - i10) - 1];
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

                @Override // com.json.adqualitysdk.sdk.p209i.C13263jx.e
                /* JADX INFO: renamed from: ｋ */
                public final Object mo91014(JSONObject jSONObject, String str) {
                    f97877 = (f97876 + 27) % 128;
                    try {
                        String strOptString = jSONObject.optString(str);
                        if (jSONObject.opt(str) instanceof String) {
                            StringBuilder sb = new StringBuilder();
                            sb.append(m92430(false, "\u0000", (ViewConfiguration.getMinimumFlingVelocity() >> 16) + 94, 1 - (ViewConfiguration.getLongPressTimeout() >> 16), 1 - View.MeasureSpec.getSize(0)).intern());
                            sb.append(strOptString);
                            sb.append(m92430(false, "\u0000", (ViewConfiguration.getMaximumDrawingCacheSize() >> 24) + 94, 1 - Color.blue(0), 1 - (ViewConfiguration.getMaximumFlingVelocity() >> 16)).intern());
                            strOptString = sb.toString();
                        }
                        String strM92417 = C13087dj.m92417(C13087dj.this);
                        AbstractC13103dz abstractC13103dzM92478 = new C13089dl(strM92417, strOptString).m92478(C13092do.m92498(strM92417, strOptString, strOptString));
                        int i3 = f97877 + 81;
                        f97876 = i3 % 128;
                        if (i3 % 2 == 0) {
                            int i4 = 67 / 0;
                        }
                        return abstractC13103dzM92478;
                    } catch (Throwable th) {
                        String strM92418 = C13087dj.m92417(C13087dj.this);
                        StringBuilder sb2 = new StringBuilder();
                        sb2.append(m92430(true, "\u0011\uffc1\u0013\u0010\u0013\u0013￦\uffc1\b\u000f\n\u0014\u0013\u0002", 156 - (ViewConfiguration.getScrollFriction() > 0.0f ? 1 : (ViewConfiguration.getScrollFriction() == 0.0f ? 0 : -1)), (ViewConfiguration.getKeyRepeatTimeout() >> 16) + 14, 7 - TextUtils.getOffsetBefore("", 0)).intern());
                        sb2.append(str);
                        sb2.append(m92430(false, "\u001b\u001a\u001f ￦ￌￌ\u000f", 143 - ImageFormat.getBitsPerPixel(0), 7 - (ExpandableListView.getPackedPositionForChild(0, 0) > 0L ? 1 : (ExpandableListView.getPackedPositionForChild(0, 0) == 0L ? 0 : -1)), 7 - (SystemClock.elapsedRealtime() > 0L ? 1 : (SystemClock.elapsedRealtime() == 0L ? 0 : -1))).intern());
                        sb2.append(jSONObject.optString(str));
                        C13066cp.m92184(strM92418, sb2.toString(), th);
                        return null;
                    }
                }
            }), this.f97873, true);
            this.f97869 = c13094dq;
            c13094dq.m92505(C13263jx.m93211(this.f97874.optJSONArray(m92420("챉鰳秘芈惔詓儂ꤡ", (ViewConfiguration.getZoomControlsTimeout() > 0L ? 1 : (ViewConfiguration.getZoomControlsTimeout() == 0L ? 0 : -1)) + 6).intern()), new C13263jx.d<String>() { // from class: com.ironsource.adqualitysdk.sdk.i.dj.5
                @Override // com.json.adqualitysdk.sdk.p209i.C13263jx.d
                /* JADX INFO: renamed from: ﾇ */
                public final /* synthetic */ String mo91018(JSONArray jSONArray, int i3) {
                    return C13096ds.m92512(jSONArray.optString(i3));
                }
            }));
        }
        C13094dq c13094dq2 = this.f97869;
        int i3 = f97854 + 5;
        f97853 = i3 % 128;
        if (i3 % 2 == 0) {
            int i4 = 9 / 0;
        }
        return c13094dq2;
    }

    /* JADX WARN: Code duplicated, block: B:9:0x0019  */
    /* JADX INFO: renamed from: ﱡ */
    public final Map<String, C13085dh> m92422() {
        int i3 = f97853 + 77;
        f97854 = i3 % 128;
        if (i3 % 2 != 0) {
            int i4 = 27 / 0;
            if (this.f97864 == null) {
                this.f97864 = C13263jx.m93197(this.f97874.optJSONObject(m92420("猎\uedbf莀\ue314\uf3df꽊惔詓儂ꤡ", View.resolveSizeAndState(0, 0, 0) + 9).intern()), new C13263jx.e<C13085dh>() { // from class: com.ironsource.adqualitysdk.sdk.i.dj.2
                    @Override // com.json.adqualitysdk.sdk.p209i.C13263jx.e
                    /* JADX INFO: renamed from: ｋ */
                    public final /* synthetic */ C13085dh mo91014(JSONObject jSONObject, String str) {
                        return new C13085dh(C13087dj.m92417(C13087dj.this), str, jSONObject.optJSONObject(str));
                    }
                });
            }
        } else if (this.f97864 == null) {
            this.f97864 = C13263jx.m93197(this.f97874.optJSONObject(m92420("猎\uedbf莀\ue314\uf3df꽊惔詓儂ꤡ", View.resolveSizeAndState(0, 0, 0) + 9).intern()), new C13263jx.e<C13085dh>() { // from class: com.ironsource.adqualitysdk.sdk.i.dj.2
                @Override // com.json.adqualitysdk.sdk.p209i.C13263jx.e
                /* JADX INFO: renamed from: ｋ */
                public final /* synthetic */ C13085dh mo91014(JSONObject jSONObject, String str) {
                    return new C13085dh(C13087dj.m92417(C13087dj.this), str, jSONObject.optJSONObject(str));
                }
            });
        }
        Map<String, C13085dh> map = this.f97864;
        int i5 = f97853 + 35;
        f97854 = i5 % 128;
        if (i5 % 2 == 0) {
            return map;
        }
        throw null;
    }

    /* JADX INFO: renamed from: ﺙ */
    public final C13091dn m92423() {
        f97854 = (f97853 + 65) % 128;
        if (this.f97865 == null) {
            this.f97865 = new C13091dn(this.f97874.optJSONObject(m92419((-758297766) - View.resolveSize(0, 0), (TypedValue.complexToFraction(0, 0.0f, 0.0f) > 0.0f ? 1 : (TypedValue.complexToFraction(0, 0.0f, 0.0f) == 0.0f ? 0 : -1)) - 1048786886, (-25) - (ViewConfiguration.getMinimumFlingVelocity() >> 16), (short) TextUtils.indexOf("", "", 0), (byte) ((TypedValue.complexToFloat(0) > 0.0f ? 1 : (TypedValue.complexToFloat(0) == 0.0f ? 0 : -1)) + 1)).intern()));
            f97854 = (f97853 + 33) % 128;
        }
        return this.f97865;
    }

    /* JADX INFO: renamed from: ﻐ */
    public final String m92424() {
        int i3 = f97854 + 125;
        f97853 = i3 % 128;
        if (i3 % 2 != 0) {
            return this.f97866;
        }
        throw null;
    }

    /* JADX INFO: renamed from: ﻛ */
    public final String m92425() {
        int i3 = f97853;
        String str = this.f97871;
        f97854 = (i3 + 11) % 128;
        return str;
    }

    /* JADX INFO: renamed from: ｋ */
    public final String m92426() {
        int i3 = f97853;
        String str = this.f97872;
        f97854 = (i3 + 59) % 128;
        return str;
    }

    /* JADX INFO: renamed from: ﾇ */
    public final String m92427() {
        int i3 = (f97854 + 93) % 128;
        f97853 = i3;
        String str = this.f97867;
        int i4 = i3 + 71;
        f97854 = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 23 / 0;
        }
        return str;
    }

    /* JADX INFO: renamed from: ﾒ */
    public final String m92428() {
        int i3 = f97854 + 41;
        f97853 = i3 % 128;
        if (i3 % 2 != 0) {
            return this.f97870;
        }
        throw null;
    }

    /* JADX WARN: Code duplicated, block: B:11:0x0038  */
    /* JADX WARN: Code duplicated, block: B:15:0x0058  */
    /* JADX WARN: Code duplicated, block: B:17:0x0064  */
    /* JADX WARN: Code duplicated, block: B:19:0x0070  */
    /* JADX WARN: Code duplicated, block: B:25:0x007f A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:28:0x0076 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:9:0x0018  */
    /* JADX INFO: renamed from: ﾒ */
    public final String m92429(String str) {
        Map<String, String> mapM93212;
        Iterator it;
        String str2;
        int i3;
        String str3;
        int i4 = f97854 + 119;
        f97853 = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 4 / 0;
            if (this.f97868 == null) {
                mapM93212 = C13263jx.m93212(this.f97874.optJSONObject(m92420("븑魼ａ䎲귲섶\ue82c娠궗艑\u058b䊏㒚袶款춰䝕艹", (SystemClock.uptimeMillis() > 0L ? 1 : (SystemClock.uptimeMillis() == 0L ? 0 : -1)) + 17).intern()));
                if (mapM93212 != null) {
                    ArrayList arrayList = new ArrayList(mapM93212.keySet());
                    Collections.sort(arrayList, new Comparator<String>() { // from class: com.ironsource.adqualitysdk.sdk.i.dj.3
                        @Override // java.util.Comparator
                        public final /* synthetic */ int compare(String str4, String str5) {
                            return C13267kb.m93248(str4, str5);
                        }
                    });
                    it = arrayList.iterator();
                    str2 = null;
                    while (it.hasNext()) {
                        i3 = f97853 + 23;
                        f97854 = i3 % 128;
                        if (i3 % 2 == 0) {
                            C13267kb.m93248(str, (String) it.next());
                            throw null;
                        }
                        str3 = (String) it.next();
                        if (C13267kb.m93248(str, str3) >= 0) {
                            str2 = mapM93212.get(str3);
                        }
                        f97854 = (f97853 + 77) % 128;
                    }
                    this.f97868 = str2;
                }
            }
        } else if (this.f97868 == null) {
            mapM93212 = C13263jx.m93212(this.f97874.optJSONObject(m92420("븑魼ａ䎲귲섶\ue82c娠궗艑\u058b䊏㒚袶款춰䝕艹", (SystemClock.uptimeMillis() > 0L ? 1 : (SystemClock.uptimeMillis() == 0L ? 0 : -1)) + 17).intern()));
            if (mapM93212 != null) {
                ArrayList arrayList2 = new ArrayList(mapM93212.keySet());
                Collections.sort(arrayList2, new Comparator<String>() { // from class: com.ironsource.adqualitysdk.sdk.i.dj.3
                    @Override // java.util.Comparator
                    public final /* synthetic */ int compare(String str4, String str5) {
                        return C13267kb.m93248(str4, str5);
                    }
                });
                it = arrayList2.iterator();
                str2 = null;
                while (it.hasNext()) {
                    i3 = f97853 + 23;
                    f97854 = i3 % 128;
                    if (i3 % 2 == 0) {
                        C13267kb.m93248(str, (String) it.next());
                        throw null;
                    }
                    str3 = (String) it.next();
                    if (C13267kb.m93248(str, str3) >= 0) {
                        str2 = mapM93212.get(str3);
                    }
                    f97854 = (f97853 + 77) % 128;
                }
                this.f97868 = str2;
            }
        }
        return this.f97868;
    }
}
