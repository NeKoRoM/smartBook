package com.json.adqualitysdk.sdk.p209i;

import android.graphics.Color;
import android.graphics.ImageFormat;
import android.graphics.PointF;
import android.media.AudioTrack;
import android.os.Handler;
import android.os.Process;
import android.os.SystemClock;
import android.text.TextUtils;
import android.view.Gravity;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.widget.ExpandableListView;
import com.json.adqualitysdk.sdk.ISAdQualityAdListener;
import com.json.adqualitysdk.sdk.ISAdQualityAdType;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.ironsource.adqualitysdk.sdk.i.ay */
/* JADX INFO: loaded from: classes7.dex */
public final class C13021ay {

    /* JADX INFO: renamed from: ﭖ */
    private static int f96774 = 1;

    /* JADX INFO: renamed from: ﭸ */
    private static int f96775;

    /* JADX INFO: renamed from: ﻐ */
    private ISAdQualityAdListener f96782;

    /* JADX INFO: renamed from: ｋ */
    private Handler f96784;

    /* JADX INFO: renamed from: ﾇ */
    private C13002af f96785;

    /* JADX INFO: renamed from: ﱟ */
    private static char[] f96778 = {'a', 37966, 10286, 48344, 20695, 58515, 31083, 3418, 41244, 13808, 51622, 25792, 61679, 19599, 55417, 13414, 32820, 7630, 27112, 50621, 20817, 44295, 'a', 37966, 10286, 48344, 20678, 58500, 31101, 3406, 41221, 13808, 51622, 'a', 37966, 10286, 48344, 20676, 58496, 31099, 3400, 41229, 13809, 'a', 37966, 10286, 48344, 20679, 58517, 31073, 3403, 41240, 13808, 51622, 2880, 40768, 9005, 47072, 23505, 61335, 29294, 1622, 43522, 16118, 49894, 22175, 63848, 36114, 4375, 42453, 18854, 56726, 24668, 62579, 39141, 11459, 45247, 23393, 61256, 29505, 1979, 43931, 16268, 49780, 22054, 64025, 36483, 4797, 42718, 18771, 56625, 25078, 62937, 39423, 11384, 45145, 17428, 59630, 31947, 133, 43901, 16171, 49936};

    /* JADX INFO: renamed from: ﺙ */
    private static long f96780 = 1867551253058917421L;

    /* JADX INFO: renamed from: ﻏ */
    private static char f96781 = 37600;

    /* JADX INFO: renamed from: ﮐ */
    private static char f96777 = 47617;

    /* JADX INFO: renamed from: ﮌ */
    private static char f96776 = 26094;

    /* JADX INFO: renamed from: ﱡ */
    private static char f96779 = 40014;

    /* JADX INFO: renamed from: ﾒ */
    private Set<InterfaceC13221ii> f96786 = new HashSet();

    /* JADX INFO: renamed from: ﻛ */
    private Set<String> f96783 = new HashSet();

    public C13021ay(Handler handler, C13002af c13002af) {
        this.f96785 = c13002af;
        this.f96784 = handler;
    }

    /* JADX INFO: renamed from: ﻐ */
    private static double m91164() {
        f96774 = (f96775 + 67) % 128;
        if (AbstractC13011ao.m90959().mo90975()) {
            return 100.0d;
        }
        int i3 = f96774 + 59;
        f96775 = i3 % 128;
        if (i3 % 2 == 0) {
            return AbstractC13011ao.m90959().mo90977();
        }
        int i4 = 20 / 0;
        return AbstractC13011ao.m90959().mo90977();
    }

    /* JADX INFO: renamed from: ﻐ */
    static /* synthetic */ void m91165(C13021ay c13021ay, String str, JSONObject jSONObject) {
        int i3 = f96774 + 117;
        f96775 = i3 % 128;
        int i4 = i3 % 2;
        c13021ay.m91167(str, jSONObject);
        if (i4 != 0) {
            int i5 = 51 / 0;
        }
        f96775 = (f96774 + 55) % 128;
    }

    /* JADX INFO: renamed from: ﻐ */
    private void m91166(String str, JSONObject jSONObject) {
        Iterator it = new HashSet(this.f96786).iterator();
        while (it.hasNext()) {
            JSONObject jSONObjectMo91120 = ((InterfaceC13221ii) it.next()).mo91120(str, jSONObject);
            if (jSONObjectMo91120 != null) {
                int i3 = f96774 + 57;
                f96775 = i3 % 128;
                int i4 = i3 % 2;
                C13263jx.m93210(jSONObject, jSONObjectMo91120);
                if (i4 != 0) {
                    throw null;
                }
            }
            f96775 = (f96774 + 81) % 128;
        }
    }

    /* JADX INFO: renamed from: ｋ */
    private void m91167(String str, JSONObject jSONObject) {
        m91166(str, jSONObject);
        JSONObject jSONObject2 = new JSONObject();
        try {
            String str2 = C13223ik.f98634;
            jSONObject2.put(str2, jSONObject.remove(str2));
            String str3 = C13223ik.f98592;
            jSONObject2.put(str3, jSONObject.remove(str3));
            f96775 = (f96774 + 53) % 128;
        } catch (JSONException unused) {
        }
        this.f96785.m90861(str, jSONObject, jSONObject2);
    }

    /* JADX INFO: renamed from: ﾇ */
    private static String m91168(String str, int i3) {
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
                            char c5 = (char) (c3 - (((c4 + i5) ^ ((c4 << 4) + f96781)) ^ ((c4 >>> 5) + f96776)));
                            cArr3[1] = c5;
                            cArr3[0] = (char) (c4 - (((c5 >>> 5) + f96777) ^ ((c5 + i5) ^ ((c5 << 4) + f96779))));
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

    /* JADX INFO: renamed from: ﾒ */
    private static String m91169(char c3, int i3, int i4) {
        String str;
        synchronized (C13077d.f97765) {
            try {
                char[] cArr = new char[i3];
                C13077d.f97764 = 0;
                while (true) {
                    int i5 = C13077d.f97764;
                    if (i5 < i3) {
                        cArr[i5] = (char) ((((long) f96778[i4 + i5]) ^ (((long) i5) * f96780)) ^ ((long) c3));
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

    /* JADX INFO: renamed from: ﮐ */
    public final void m91170(JSONObject jSONObject) {
        f96775 = (f96774 + 71) % 128;
        m91182(m91169((char) (ViewConfiguration.getTapTimeout() >> 16), (AudioTrack.getMinVolume() > 0.0f ? 1 : (AudioTrack.getMinVolume() == 0.0f ? 0 : -1)) + 11, Gravity.getAbsoluteGravity(0, 0) + 43).intern(), jSONObject);
        f96775 = (f96774 + 7) % 128;
    }

    /* JADX INFO: renamed from: ﱟ */
    public final void m91171(JSONObject jSONObject) {
        f96775 = (f96774 + 1) % 128;
        m91182(m91168("\u2e67駃\uf08d굵侩ⰳ䡋ꁈ゙⤒ᙵ駛\uf031ᨫ噐ᢘ", 15 - View.combineMeasuredStates(0, 0)).intern(), jSONObject);
        int i3 = f96775 + 51;
        f96774 = i3 % 128;
        if (i3 % 2 == 0) {
            int i4 = 18 / 0;
        }
    }

    /* JADX INFO: renamed from: ﱡ */
    public final void m91172(JSONObject jSONObject) {
        f96774 = (f96775 + 89) % 128;
        m91182(m91169((char) ((ExpandableListView.getPackedPositionForChild(0, 0) > 0L ? 1 : (ExpandableListView.getPackedPositionForChild(0, 0) == 0L ? 0 : -1)) + 1), 11 - (SystemClock.currentThreadTimeMillis() > (-1L) ? 1 : (SystemClock.currentThreadTimeMillis() == (-1L) ? 0 : -1)), 32 - TextUtils.indexOf((CharSequence) "", '0', 0)).intern(), jSONObject);
        int i3 = f96775 + 61;
        f96774 = i3 % 128;
        if (i3 % 2 == 0) {
            throw null;
        }
    }

    /* JADX INFO: renamed from: ﺙ */
    public final void m91173(JSONObject jSONObject) {
        f96774 = (f96775 + 25) % 128;
        m91182(m91168("\u2e67駃\uf08d굵細尖ᙵ駛⸈袺\uea6a罇怂\ue980", (PointF.length(0.0f, 0.0f) > 0.0f ? 1 : (PointF.length(0.0f, 0.0f) == 0.0f ? 0 : -1)) + 13).intern(), jSONObject);
        f96774 = (f96775 + 121) % 128;
    }

    /* JADX INFO: renamed from: ﻐ */
    public final void m91174(InterfaceC13221ii interfaceC13221ii) {
        f96774 = (f96775 + 5) % 128;
        this.f96786.add(interfaceC13221ii);
        int i3 = f96775 + 119;
        f96774 = i3 % 128;
        if (i3 % 2 == 0) {
            throw null;
        }
    }

    /* JADX INFO: renamed from: ﻐ */
    public final void m91175(String str, String str2, String str3, String str4, JSONObject jSONObject, boolean z2) {
        synchronized (this.f96783) {
            try {
                StringBuilder sb = new StringBuilder();
                sb.append(str3);
                sb.append(m91168("㪑\uf3a4", (KeyEvent.getMaxKeyCode() >> 16) + 1).intern());
                sb.append(str2);
                String string = sb.toString();
                if (!this.f96783.contains(string) || z2 || AbstractC13011ao.m90959().mo90981()) {
                    this.f96783.add(string);
                    if (Math.random() * 100.0d >= m91164()) {
                        C13270l.m93292(m91168("滱\uf123蠋膵\udcb4ሷ蠋膵細尖㻀솒", 11 - View.MeasureSpec.getSize(0)).intern(), m91169((char) (2820 - Color.red(0)), 48 - TextUtils.indexOf((CharSequence) "", '0'), 55 - (ViewConfiguration.getZoomControlsTimeout() > 0L ? 1 : (ViewConfiguration.getZoomControlsTimeout() == 0L ? 0 : -1))).intern());
                        return;
                    }
                    JSONObject jSONObjectM90835 = C13002af.m90835(str, str2, str3, str4, jSONObject);
                    m91166(m91168("袹腊\uda70籘Ⓠꠋ┖髉", View.combineMeasuredStates(0, 0) + 8).intern(), jSONObjectM90835);
                    this.f96785.m90857(m91168("袹腊\uda70籘Ⓠꠋ┖髉", 9 - (ViewConfiguration.getGlobalActionKeyTimeout() > 0L ? 1 : (ViewConfiguration.getGlobalActionKeyTimeout() == 0L ? 0 : -1))).intern(), jSONObjectM90835);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: ﻐ */
    public final void m91176(JSONObject jSONObject) {
        ISAdQualityAdListener iSAdQualityAdListener = this.f96782;
        if (iSAdQualityAdListener != null) {
            f96774 = (f96775 + 33) % 128;
            iSAdQualityAdListener.adClosed(jSONObject.optString(C13223ik.f98634), ISAdQualityAdType.fromInt(jSONObject.optInt(C13223ik.f98636)));
        }
        f96774 = (f96775 + 75) % 128;
    }

    /* JADX INFO: renamed from: ﻛ */
    public final void m91177(String str, String str2, String str3, String str4) {
        f96774 = (f96775 + 25) % 128;
        m91175(str, str2, str3, str4, null, false);
        int i3 = f96775 + 35;
        f96774 = i3 % 128;
        if (i3 % 2 == 0) {
            int i4 = 11 / 0;
        }
    }

    /* JADX INFO: renamed from: ﻛ */
    public final void m91178(JSONObject jSONObject) {
        int i3 = f96775 + 3;
        f96774 = i3 % 128;
        m91182((i3 % 2 == 0 ? m91169((char) View.MeasureSpec.makeMeasureSpec(1, 0), 16777227 >>> Color.rgb(1, 0, 0), 91 >> TextUtils.lastIndexOf("", '\b', 1, 0)) : m91169((char) View.MeasureSpec.makeMeasureSpec(0, 0), Color.rgb(0, 0, 0) + 16777227, TextUtils.lastIndexOf("", '0', 0, 0) + 23)).intern(), jSONObject);
    }

    /* JADX INFO: renamed from: ｋ */
    public final void m91179(JSONObject jSONObject) {
        f96775 = (f96774 + 15) % 128;
        m91182(m91169((char) (TextUtils.indexOf((CharSequence) "", '0', 0, 0) + 25762), Process.getGidForName("") + 12, 11 - TextUtils.indexOf("", "")).intern(), jSONObject);
        int i3 = f96775 + 15;
        f96774 = i3 % 128;
        if (i3 % 2 == 0) {
            throw null;
        }
    }

    /* JADX INFO: renamed from: ﾇ */
    public final void m91180(JSONObject jSONObject) {
        int iOptInt = jSONObject.optInt(C13223ik.f98636);
        ISAdQualityAdListener iSAdQualityAdListener = this.f96782;
        if (iSAdQualityAdListener != null) {
            f96775 = (f96774 + 15) % 128;
            iSAdQualityAdListener.adDisplayed(jSONObject.optString(C13223ik.f98634), ISAdQualityAdType.fromInt(iOptInt));
            f96774 = (f96775 + 35) % 128;
        }
    }

    /* JADX INFO: renamed from: ﾒ */
    public final void m91181(ISAdQualityAdListener iSAdQualityAdListener) {
        int i3 = (f96775 + 37) % 128;
        f96774 = i3;
        this.f96782 = iSAdQualityAdListener;
        int i4 = i3 + 81;
        f96775 = i4 % 128;
        if (i4 % 2 != 0) {
            throw null;
        }
    }

    /* JADX INFO: renamed from: ﾒ */
    public final void m91182(final String str, final JSONObject jSONObject) {
        this.f96784.post(new AbstractRunnableC13227io() { // from class: com.ironsource.adqualitysdk.sdk.i.ay.5
            @Override // com.json.adqualitysdk.sdk.p209i.AbstractRunnableC13227io
            /* JADX INFO: renamed from: ｋ */
            public final void mo90808() {
                C13021ay.m91165(C13021ay.this, str, jSONObject);
            }
        });
        f96775 = (f96774 + 97) % 128;
    }

    /* JADX INFO: renamed from: ﾒ */
    public final void m91183(JSONObject jSONObject) {
        int i3 = f96775 + 61;
        f96774 = i3 % 128;
        m91182((i3 % 2 == 0 ? m91169((char) (TextUtils.lastIndexOf("", (char) 22) - 1), 22 - ImageFormat.getBitsPerPixel(1), ViewConfiguration.getPressedStateDuration() >>> 87) : m91169((char) ((-1) - TextUtils.lastIndexOf("", '0')), ImageFormat.getBitsPerPixel(0) + 12, ViewConfiguration.getPressedStateDuration() >> 16)).intern(), jSONObject);
    }
}
