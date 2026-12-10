package com.json.adqualitysdk.sdk.p209i;

import android.R;
import android.app.Activity;
import android.graphics.Color;
import android.os.Bundle;
import android.os.Process;
import android.text.AndroidCharacter;
import android.text.TextUtils;
import android.view.Gravity;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.webkit.WebView;
import android.widget.ExpandableListView;
import com.json.InterfaceC13347c3;
import io.appmetrica.analytics.BuildConfig;
import java.io.UnsupportedEncodingException;
import java.util.Arrays;
import java.util.List;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.ironsource.adqualitysdk.sdk.i.x */
/* JADX INFO: loaded from: classes5.dex */
public final class C13282x extends AbstractC13283y<Activity> implements InterfaceC13245jf {

    /* JADX INFO: renamed from: ﮉ */
    private static int f99161 = 1;

    /* JADX INFO: renamed from: ﱡ */
    private static int f99162;

    /* JADX INFO: renamed from: ﺙ */
    private static int[] f99163;

    /* JADX INFO: renamed from: ﻐ */
    private static String f99164;

    /* JADX INFO: renamed from: ﮐ */
    private boolean f99165;

    /* JADX INFO: renamed from: ﱟ */
    private a f99166;

    /* JADX INFO: renamed from: ﻏ */
    private boolean f99167;

    /* JADX INFO: renamed from: ﻛ */
    private InterfaceC13245jf f99168;

    /* JADX INFO: renamed from: ｋ */
    private boolean f99169;

    /* JADX INFO: renamed from: ﾇ */
    private Class f99170;

    /* JADX INFO: renamed from: ﾒ */
    private boolean f99171;

    /* JADX INFO: renamed from: com.ironsource.adqualitysdk.sdk.i.x$a */
    /* JADX INFO: loaded from: classes6.dex */
    public class a extends AbstractC13283y.a {

        /* JADX INFO: renamed from: ﮐ */
        private static int f99197 = 0;

        /* JADX INFO: renamed from: ﱡ */
        private static char[] f99198 = {'\'', 'W', 'g', 'i', 'c', 'b', 'R', 'R', 'k', 'n', 'o', 'o', 'n', 'v', 137, 280, 277, 255, 266, 281, 274, 266, 263, 270, 265, 265, 279, 287, '1', 'k', 'j', 'k', 'k', 'U', 'W', 'l', 't', 't', 'r', 'l', 'm', ':', 'q', 'i', 'g', 'j', 'W', ']', 'n', 'g', '_', '\\', 'c', '^', '^', 'l', 't', 261, 275, 277, 275, 234, 257, 274, 276, 280, 229, '2', 'l', 't', 't', 'u', 'n', 'g', '_', '\\', 'c', '^', '^', 'h', 'n', 'l', 'n', 'p', 'p', 'a', '(', '_', 'q', 's', 'n', 'k', 'n', '_', '^'};

        /* JADX INFO: renamed from: ﺙ */
        private static int f99199 = 149;

        /* JADX INFO: renamed from: ﻏ */
        private static int f99200 = 1;

        /* JADX INFO: renamed from: ﱟ */
        private boolean f99201 = false;

        /* JADX INFO: renamed from: ﻐ */
        private String f99202;

        /* JADX INFO: renamed from: ﻛ */
        private String f99203;

        /* JADX INFO: renamed from: ｋ */
        private int f99204;

        /* JADX INFO: renamed from: ﾒ */
        private boolean f99205;

        public a(C13282x c13282x, JSONObject jSONObject) {
            m93448(jSONObject.optString(m93447(new int[]{0, 14, 0, 4}, false, "\u0000\u0001\u0000\u0000\u0000\u0001\u0001\u0000\u0001\u0001\u0001\u0001\u0001\u0001").intern()));
            m93444(jSONObject.optString(m93449(19 - View.resolveSize(0, 0), "\ufff1\u0004\u0000\u0012\uffde\u0007￼\u000e\u000e￩￼\b\u0000￫\r\u0000\u0001\u0004\u0013\u0012\u0000�", (ViewConfiguration.getJumpTapTimeout() >> 16) + 22, false, 250 - KeyEvent.getDeadChar(0, 0)).intern()));
            m93445(jSONObject.optInt(m93449(3 - TextUtils.indexOf("", ""), "\u0013￥\u0000\u0013\u0001\ufffe\ufff2\u0005\u0001", 9 - View.getDefaultSize(0, 0), false, 249 - (ViewConfiguration.getFadingEdgeLength() >> 16)).intern(), -1));
            m93440(jSONObject.optBoolean(m93449(16 - TextUtils.lastIndexOf("", '0'), "￼\u0007\u0010￫\u0010\u000b\u0000\r\u0000\u000b\ufffa\uffd8\u000b\ufffa\ufff8\u000f￼", ExpandableListView.getPackedPositionChild(0L) + 18, true, (-16776962) - Color.rgb(0, 0, 0)).intern()));
            m93441(jSONObject.optBoolean(m93449(18 - (ExpandableListView.getPackedPositionForChild(0, 0) > 0L ? 1 : (ExpandableListView.getPackedPositionForChild(0, 0) == 0L ? 0 : -1)), "\u0016\ufffe\t\u0002￡\f￫\u0010\b\u0000\ufffe\uffff\t\t\ufffe￠\u0011\u0000\ufffe", TextUtils.indexOf((CharSequence) "", '0', 0, 0) + 20, true, 248 - (Process.myPid() >> 22)).intern()));
            m93479(jSONObject.optString(m93449(View.MeasureSpec.getSize(0) + 10, "\u000e�\uffff\u0004\b￣\t￮\r\u0004", 9 - (ExpandableListView.getPackedPositionForChild(0, 0) > 0L ? 1 : (ExpandableListView.getPackedPositionForChild(0, 0) == 0L ? 0 : -1)), true, KeyEvent.keyCodeFromString("") + 251).intern()));
            m93474(TextUtils.isEmpty(jSONObject.optString(m93449(4 - KeyEvent.getDeadChar(0, 0), "￦\u0002\b\u000b\u000e\uffff￼\ufffb\b", AndroidCharacter.getMirror('0') + 65497, true, 254 - TextUtils.indexOf((CharSequence) "", '0', 0)).intern())) ? null : Arrays.asList(jSONObject.optString(m93449(4 - Color.argb(0, 0, 0, 0), "￦\u0002\b\u000b\u000e\uffff￼\ufffb\b", 9 - Color.red(0), true, 256 - (ViewConfiguration.getScrollFriction() > 0.0f ? 1 : (ViewConfiguration.getScrollFriction() == 0.0f ? 0 : -1))).intern()).split(m93449((ViewConfiguration.getFadingEdgeLength() >> 16) + 1, "\u0000", 1 - Color.alpha(0), true, Gravity.getAbsoluteGravity(0, 0) + 193).intern())));
            m93476(jSONObject.optBoolean(m93447(new int[]{14, 14, 171, 0}, true, "\u0001\u0001\u0000\u0001\u0001\u0000\u0000\u0001\u0000\u0001\u0000\u0000\u0000\u0000").intern()));
            m93475(jSONObject.optBoolean(m93447(new int[]{28, 13, 0, 9}, true, "\u0001\u0000\u0000\u0001\u0001\u0001\u0001\u0000\u0000\u0001\u0000\u0001\u0001").intern(), true));
            m93473(!TextUtils.isEmpty(jSONObject.optString(m93449(10 - (ViewConfiguration.getKeyRepeatDelay() >> 16), "\u000e�\uffff\u0004\b￣\t￮\r\u0004", 10 - (ViewConfiguration.getPressedStateDuration() >> 16), true, 251 - TextUtils.getTrimmedLength("")).intern())) || jSONObject.optBoolean(m93447(new int[]{41, 16, 0, 0}, true, "\u0000\u0000\u0001\u0000\u0001\u0001\u0000\u0000\u0000\u0001\u0000\u0001\u0000\u0000\u0000\u0000").intern()) || jSONObject.optBoolean(m93449(10 - (ViewConfiguration.getTouchSlop() >> 8), "\r\n\b\u0000\uffde\u0007\u0004\u0000\t\u000f\u0010\u000e\u0000\ufff2\u0000�\uffde\u0003", (ViewConfiguration.getEdgeSlop() >> 16) + 18, false, 250 - (ExpandableListView.getPackedPositionForGroup(0) > 0L ? 1 : (ExpandableListView.getPackedPositionForGroup(0) == 0L ? 0 : -1))).intern()));
            m93480(jSONObject.optBoolean(m93447(new int[]{41, 16, 0, 0}, true, "\u0000\u0000\u0001\u0000\u0001\u0001\u0000\u0000\u0000\u0001\u0000\u0001\u0000\u0000\u0000\u0000").intern()));
            m93472(jSONObject.optBoolean(m93447(new int[]{57, 10, 160, 3}, true, null).intern()));
            m93478(jSONObject.optBoolean(m93447(new int[]{67, 19, 0, 3}, true, "\u0001\u0000\u0000\u0000\u0000\u0000\u0000\u0001\u0000\u0001\u0000\u0000\u0001\u0000\u0001\u0001\u0000\u0001\u0000").intern()));
            m93470(jSONObject.optBoolean(m93449(16 - (ViewConfiguration.getFadingEdgeLength() >> 16), "\u000b\u0002\n\uffff\u0006\u0002\ufffb\uffdf\u0004\t\n\ufff7\u0004\ufff9\ufffb\t\u0003", 18 - (ViewConfiguration.getZoomControlsTimeout() > 0L ? 1 : (ViewConfiguration.getZoomControlsTimeout() == 0L ? 0 : -1)), false, (ViewConfiguration.getGlobalActionKeyTimeout() > 0L ? 1 : (ViewConfiguration.getGlobalActionKeyTimeout() == 0L ? 0 : -1)) + 254).intern()));
            m93471(jSONObject.optBoolean(m93447(new int[]{86, 9, 0, 4}, false, "\u0000\u0001\u0000\u0001\u0001\u0000\u0001\u0001\u0001").intern()));
            m93477(C13263jx.m93205(jSONObject.optJSONArray(m93449(2 - (ViewConfiguration.getScrollBarFadeDuration() >> 16), "\t￼\r\u0000￼\u000e\n￫\u0006￠\ufffe\u0005\u0006", Color.alpha(0) + 13, false, View.getDefaultSize(0, 0) + 254).intern())));
        }

        /* JADX INFO: renamed from: ﱡ */
        private a m93440(boolean z2) {
            int i3 = f99200 + 43;
            f99197 = i3 % 128;
            if (i3 % 2 == 0) {
                this.f99205 = z2;
                return this;
            }
            this.f99205 = z2;
            throw null;
        }

        /* JADX INFO: renamed from: ﻏ */
        private a m93441(boolean z2) {
            int i3 = (f99200 + 91) % 128;
            f99197 = i3;
            this.f99201 = z2;
            f99200 = (i3 + 77) % 128;
            return this;
        }

        /* JADX INFO: renamed from: ﻐ */
        static /* synthetic */ boolean m93442(a aVar) {
            int i3 = (f99200 + 97) % 128;
            f99197 = i3;
            boolean z2 = aVar.f99201;
            int i4 = i3 + 119;
            f99200 = i4 % 128;
            if (i4 % 2 != 0) {
                return z2;
            }
            throw null;
        }

        /* JADX INFO: renamed from: ﻛ */
        static /* synthetic */ int m93443(a aVar) {
            int i3 = f99197 + 9;
            f99200 = i3 % 128;
            int i4 = i3 % 2;
            int i5 = aVar.f99204;
            if (i4 == 0) {
                int i6 = 30 / 0;
            }
            return i5;
        }

        /* JADX INFO: renamed from: ﻛ */
        private a m93444(String str) {
            int i3 = f99197 + 29;
            f99200 = i3 % 128;
            if (i3 % 2 == 0) {
                this.f99202 = str;
                int i4 = 57 / 0;
            } else {
                this.f99202 = str;
            }
            return this;
        }

        /* JADX INFO: renamed from: ｋ */
        private a m93445(int i3) {
            int i4 = f99200;
            int i5 = i4 + 63;
            f99197 = i5 % 128;
            if (i5 % 2 != 0) {
                this.f99204 = i3;
                int i6 = 46 / 0;
            } else {
                this.f99204 = i3;
            }
            int i7 = i4 + 89;
            f99197 = i7 % 128;
            if (i7 % 2 == 0) {
                return this;
            }
            throw null;
        }

        /* JADX INFO: renamed from: ｋ */
        static /* synthetic */ String m93446(a aVar) {
            int i3 = f99197;
            int i4 = i3 + InterfaceC13347c3.d.b.INSTANCE_SUCCESSFUL_RECOVERY_ERROR;
            f99200 = i4 % 128;
            int i5 = i4 % 2;
            String str = aVar.f99203;
            if (i5 == 0) {
                int i6 = 24 / 0;
            }
            f99200 = (i3 + 123) % 128;
            return str;
        }

        /* JADX INFO: renamed from: ｋ */
        private static String m93447(int[] iArr, boolean z2, String str) throws UnsupportedEncodingException {
            String str2;
            Object bytes = str;
            if (str != null) {
                bytes = str.getBytes("ISO-8859-1");
            }
            byte[] bArr = (byte[]) bytes;
            synchronized (C13158g.f98230) {
                try {
                    int i3 = iArr[0];
                    int i4 = iArr[1];
                    int i5 = iArr[2];
                    int i6 = iArr[3];
                    char[] cArr = new char[i4];
                    System.arraycopy(f99198, i3, cArr, 0, i4);
                    if (bArr != null) {
                        char[] cArr2 = new char[i4];
                        C13158g.f98229 = 0;
                        char c3 = 0;
                        while (true) {
                            int i7 = C13158g.f98229;
                            if (i7 >= i4) {
                                break;
                            }
                            if (bArr[i7] == 1) {
                                cArr2[i7] = (char) (((cArr[i7] << 1) + 1) - c3);
                            } else {
                                cArr2[i7] = (char) ((cArr[i7] << 1) - c3);
                            }
                            c3 = cArr2[i7];
                            C13158g.f98229 = i7 + 1;
                        }
                        cArr = cArr2;
                    }
                    if (i6 > 0) {
                        char[] cArr3 = new char[i4];
                        System.arraycopy(cArr, 0, cArr3, 0, i4);
                        int i8 = i4 - i6;
                        System.arraycopy(cArr3, 0, cArr, i8, i6);
                        System.arraycopy(cArr3, i6, cArr, 0, i8);
                    }
                    if (z2) {
                        char[] cArr4 = new char[i4];
                        C13158g.f98229 = 0;
                        while (true) {
                            int i9 = C13158g.f98229;
                            if (i9 >= i4) {
                                break;
                            }
                            cArr4[i9] = cArr[(i4 - i9) - 1];
                            C13158g.f98229 = i9 + 1;
                        }
                        cArr = cArr4;
                    }
                    if (i5 > 0) {
                        C13158g.f98229 = 0;
                        while (true) {
                            int i10 = C13158g.f98229;
                            if (i10 >= i4) {
                                break;
                            }
                            cArr[i10] = (char) (cArr[i10] - iArr[2]);
                            C13158g.f98229 = i10 + 1;
                        }
                    }
                    str2 = new String(cArr);
                } catch (Throwable th) {
                    throw th;
                }
            }
            return str2;
        }

        /* JADX INFO: renamed from: ﾇ */
        private a m93448(String str) {
            int i3 = f99200 + InterfaceC13347c3.d.b.INSTANCE_AUCTION_RESPONSE_WATERFALL;
            f99197 = i3 % 128;
            if (i3 % 2 == 0) {
                this.f99203 = str;
                return this;
            }
            this.f99203 = str;
            throw null;
        }

        /* JADX INFO: renamed from: ﾇ */
        private static String m93449(int i3, String str, int i4, boolean z2, int i5) {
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
                        cArr2[C12995a.f96253] = (char) (C12995a.f96251 + i5);
                        int i7 = C12995a.f96253;
                        cArr2[i7] = (char) (cArr2[i7] - f99199);
                        C12995a.f96253 = i7 + 1;
                    }
                    if (i3 > 0) {
                        C12995a.f96252 = i3;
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

        /* JADX INFO: renamed from: ﾇ */
        static /* synthetic */ String m93450(a aVar) {
            int i3 = f99197 + 83;
            f99200 = i3 % 128;
            int i4 = i3 % 2;
            String str = aVar.f99202;
            if (i4 != 0) {
                return str;
            }
            throw null;
        }

        /* JADX INFO: renamed from: ﾒ */
        static /* synthetic */ boolean m93451(a aVar) {
            int i3 = f99197 + 35;
            f99200 = i3 % 128;
            int i4 = i3 % 2;
            boolean z2 = aVar.f99205;
            if (i4 == 0) {
                int i5 = 37 / 0;
            }
            return z2;
        }
    }

    static {
        m93412();
        f99164 = m93423(new int[]{152551555, -513543534, -341748003, -1420622175, -876966696, -2075182531, -1587950650, 1217614041, -2084352283, 1123021292, 1243706852, -1293677191, -575276635, 2038236840, -575276635, 2038236840, -840745814, -1982890737, -1994406476, -368944990}, (ViewConfiguration.getDoubleTapTimeout() >> 16) + 39).intern();
        int i3 = f99161 + 105;
        f99162 = i3 % 128;
        if (i3 % 2 != 0) {
            int i4 = 58 / 0;
        }
    }

    C13282x(JSONObject jSONObject, InterfaceC13228ip interfaceC13228ip) {
        super(interfaceC13228ip);
        this.f99169 = false;
        this.f99171 = false;
        this.f99165 = false;
        this.f99167 = false;
        m93435(jSONObject);
    }

    /* JADX INFO: renamed from: ﮐ */
    static /* synthetic */ String m93410() {
        int i3 = f99161;
        String str = f99164;
        f99162 = (i3 + InterfaceC13347c3.d.b.INSTANCE_AUCTION_RESPONSE_WATERFALL) % 128;
        return str;
    }

    /* JADX INFO: renamed from: ﱟ */
    private InterfaceC13245jf m93411() {
        int i3 = f99161 + 21;
        int i4 = i3 % 128;
        f99162 = i4;
        if (i3 % 2 != 0) {
            throw null;
        }
        InterfaceC13245jf interfaceC13245jf = this.f99168;
        int i5 = i4 + 83;
        f99161 = i5 % 128;
        if (i5 % 2 != 0) {
            return interfaceC13245jf;
        }
        throw null;
    }

    /* JADX INFO: renamed from: ﺙ */
    static void m93412() {
        f99163 = new int[]{-977322682, 1089975210, -1197462526, -1459708829, 1363410722, -366605865, 1131890548, -192756892, 321466124, 1579972615, -1234028221, 848636948, -155546126, 35960699, 1150652134, 1579708896, -1290499347, -144182214};
    }

    /* JADX WARN: Code restructure failed: missing block: B:10:0x002b, code lost:
    
        if ((r0 % 2) != 0) goto L17;
     */
    /* JADX WARN: Code restructure failed: missing block: B:12:0x0033, code lost:
    
        if (com.json.adqualitysdk.sdk.p209i.C13282x.a.m93451(r3.f99166) == false) goto L15;
     */
    /* JADX WARN: Code restructure failed: missing block: B:13:0x0035, code lost:
    
        r4 = r3.f99170.equals(r4);
        com.json.adqualitysdk.sdk.p209i.C13282x.f99161 = (com.json.adqualitysdk.sdk.p209i.C13282x.f99162 + 13) % 128;
     */
    /* JADX WARN: Code restructure failed: missing block: B:14:0x0043, code lost:
    
        return r4;
     */
    /* JADX WARN: Code restructure failed: missing block: B:15:0x0044, code lost:
    
        r4 = r3.f99170.isAssignableFrom(r4);
        com.json.adqualitysdk.sdk.p209i.C13282x.f99161 = (com.json.adqualitysdk.sdk.p209i.C13282x.f99162 + 19) % 128;
     */
    /* JADX WARN: Code restructure failed: missing block: B:16:0x0052, code lost:
    
        return r4;
     */
    /* JADX WARN: Code restructure failed: missing block: B:17:0x0053, code lost:
    
        com.json.adqualitysdk.sdk.p209i.C13282x.a.m93451(r3.f99166);
     */
    /* JADX WARN: Code restructure failed: missing block: B:18:0x0059, code lost:
    
        throw null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x005a, code lost:
    
        r4 = com.json.adqualitysdk.sdk.p209i.C13282x.f99161 + 67;
        com.json.adqualitysdk.sdk.p209i.C13282x.f99162 = r4 % 128;
     */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x0064, code lost:
    
        if ((r4 % 2) == 0) goto L22;
     */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x0066, code lost:
    
        r4 = 11 / 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x0069, code lost:
    
        return false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:5:0x0016, code lost:
    
        if (r3.f99170 != null) goto L9;
     */
    /* JADX WARN: Code restructure failed: missing block: B:8:0x001f, code lost:
    
        if (r3.f99170 != null) goto L9;
     */
    /* JADX WARN: Code restructure failed: missing block: B:9:0x0021, code lost:
    
        r0 = com.json.adqualitysdk.sdk.p209i.C13282x.f99161 + 39;
        com.json.adqualitysdk.sdk.p209i.C13282x.f99162 = r0 % 128;
     */
    /* JADX INFO: renamed from: ﺙ */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private boolean m93413(Activity activity) {
        Class<?> cls;
        int i3 = f99162 + 71;
        f99161 = i3 % 128;
        if (i3 % 2 == 0) {
            cls = activity.getClass();
            int i4 = 59 / 0;
        } else {
            cls = activity.getClass();
        }
    }

    /* JADX INFO: renamed from: ﺙ */
    static /* synthetic */ boolean m93414(C13282x c13282x) {
        int i3 = f99162 + 1;
        f99161 = i3 % 128;
        int i4 = i3 % 2;
        boolean z2 = c13282x.f99165;
        if (i4 == 0) {
            int i5 = 79 / 0;
        }
        return z2;
    }

    /* JADX INFO: renamed from: ﻏ */
    private static String m93415(Activity activity) {
        f99161 = (f99162 + 91) % 128;
        String hexString = Integer.toHexString(activity.hashCode());
        f99161 = (f99162 + 23) % 128;
        return hexString;
    }

    /* JADX INFO: renamed from: ﻐ */
    private void m93416(AbstractRunnableC13227io abstractRunnableC13227io) {
        if (!a.m93442(this.f99166)) {
            C13278t.m93386(abstractRunnableC13227io);
            return;
        }
        f99162 = (f99161 + 55) % 128;
        C13278t.m93389(abstractRunnableC13227io);
        int i3 = f99161 + 79;
        f99162 = i3 % 128;
        if (i3 % 2 != 0) {
            throw null;
        }
    }

    /* JADX INFO: renamed from: ﻐ */
    static /* synthetic */ boolean m93417(C13282x c13282x) {
        int i3 = f99161;
        f99162 = (i3 + 81) % 128;
        boolean z2 = c13282x.f99169;
        int i4 = i3 + 71;
        f99162 = i4 % 128;
        if (i4 % 2 == 0) {
            return z2;
        }
        throw null;
    }

    /* JADX INFO: renamed from: ﻐ */
    static /* synthetic */ boolean m93418(C13282x c13282x, Activity activity) {
        f99162 = (f99161 + 47) % 128;
        boolean zM93413 = c13282x.m93413(activity);
        int i3 = f99162 + 1;
        f99161 = i3 % 128;
        if (i3 % 2 != 0) {
            return zM93413;
        }
        throw null;
    }

    /* JADX INFO: renamed from: ﻐ */
    static /* synthetic */ boolean m93419(C13282x c13282x, boolean z2) {
        int i3 = (f99162 + 59) % 128;
        f99161 = i3;
        c13282x.f99165 = z2;
        f99162 = (i3 + 69) % 128;
        return z2;
    }

    /* JADX INFO: renamed from: ﻛ */
    static /* synthetic */ String m93420(Activity activity) {
        f99161 = (f99162 + 63) % 128;
        String strM93415 = m93415(activity);
        f99162 = (f99161 + 53) % 128;
        return strM93415;
    }

    /* JADX INFO: renamed from: ﻛ */
    static /* synthetic */ boolean m93421(C13282x c13282x) {
        int i3 = f99162;
        int i4 = i3 + 1;
        f99161 = i4 % 128;
        int i5 = i4 % 2;
        boolean z2 = c13282x.f99171;
        if (i5 == 0) {
            throw null;
        }
        int i6 = i3 + 47;
        f99161 = i6 % 128;
        if (i6 % 2 != 0) {
            return z2;
        }
        throw null;
    }

    /* JADX INFO: renamed from: ﻛ */
    static /* synthetic */ boolean m93422(C13282x c13282x, boolean z2) {
        int i3 = (f99162 + 101) % 128;
        f99161 = i3;
        c13282x.f99167 = z2;
        f99162 = (i3 + 9) % 128;
        return z2;
    }

    /* JADX INFO: renamed from: ｋ */
    private static String m93423(int[] iArr, int i3) {
        String str;
        synchronized (C13104e.f98024) {
            try {
                char[] cArr = new char[4];
                char[] cArr2 = new char[iArr.length << 1];
                int[] iArr2 = (int[]) f99163.clone();
                C13104e.f98023 = 0;
                while (true) {
                    int i4 = C13104e.f98023;
                    if (i4 < iArr.length) {
                        int i5 = iArr[i4];
                        char c3 = (char) (i5 >> 16);
                        cArr[0] = c3;
                        char c4 = (char) i5;
                        cArr[1] = c4;
                        char c5 = (char) (iArr[i4 + 1] >> 16);
                        cArr[2] = c5;
                        char c6 = (char) iArr[i4 + 1];
                        cArr[3] = c6;
                        C13104e.f98022 = (c3 << 16) + c4;
                        C13104e.f98025 = (c5 << 16) + c6;
                        C13104e.m92554(iArr2);
                        for (int i6 = 0; i6 < 16; i6++) {
                            int i7 = C13104e.f98022 ^ iArr2[i6];
                            C13104e.f98022 = i7;
                            C13104e.f98025 = C13104e.m92553(i7) ^ C13104e.f98025;
                            int i8 = C13104e.f98022;
                            C13104e.f98022 = C13104e.f98025;
                            C13104e.f98025 = i8;
                        }
                        int i9 = C13104e.f98022;
                        C13104e.f98022 = C13104e.f98025;
                        C13104e.f98025 = i9;
                        C13104e.f98025 = i9 ^ iArr2[16];
                        C13104e.f98022 ^= iArr2[17];
                        int i10 = C13104e.f98023;
                        int i11 = C13104e.f98022;
                        cArr[0] = (char) (i11 >>> 16);
                        cArr[1] = (char) i11;
                        int i12 = C13104e.f98025;
                        cArr[2] = (char) (i12 >>> 16);
                        cArr[3] = (char) i12;
                        C13104e.m92554(iArr2);
                        int i13 = C13104e.f98023;
                        cArr2[i13 << 1] = cArr[0];
                        cArr2[(i13 << 1) + 1] = cArr[1];
                        cArr2[(i13 << 1) + 2] = cArr[2];
                        cArr2[(i13 << 1) + 3] = cArr[3];
                        C13104e.f98023 = i13 + 2;
                    } else {
                        str = new String(cArr2, 0, i3);
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return str;
    }

    /* JADX INFO: renamed from: ｋ */
    private void m93424(Activity activity, List<WebView> list) {
        f99161 = (f99162 + BuildConfig.API_LEVEL) % 128;
        C13269kd.m93288(activity, WebView.class, a.m93443(this.f99166), a.m93450(this.f99166), false, false, null, this.f99166.f99231, list);
        int i3 = f99162 + 87;
        f99161 = i3 % 128;
        if (i3 % 2 == 0) {
            throw null;
        }
    }

    /* JADX INFO: renamed from: ｋ */
    static /* synthetic */ boolean m93425(C13282x c13282x) {
        int i3 = f99161;
        f99162 = (i3 + 57) % 128;
        boolean z2 = c13282x.f99167;
        int i4 = i3 + 91;
        f99162 = i4 % 128;
        if (i4 % 2 == 0) {
            return z2;
        }
        throw null;
    }

    /* JADX INFO: renamed from: ｋ */
    static /* synthetic */ boolean m93426(C13282x c13282x, boolean z2) {
        int i3 = f99161;
        f99162 = (i3 + 21) % 128;
        c13282x.f99169 = z2;
        f99162 = (i3 + 67) % 128;
        return z2;
    }

    /* JADX INFO: renamed from: ﾇ */
    private static View m93427(Activity activity) {
        int i3 = f99162 + 121;
        f99161 = i3 % 128;
        if (i3 % 2 != 0) {
            return activity.findViewById(R.id.content);
        }
        activity.findViewById(R.id.content);
        throw null;
    }

    /* JADX INFO: renamed from: ﾇ */
    static /* synthetic */ InterfaceC13245jf m93428(C13282x c13282x) {
        f99162 = (f99161 + 47) % 128;
        InterfaceC13245jf interfaceC13245jfM93411 = c13282x.m93411();
        int i3 = f99162 + 87;
        f99161 = i3 % 128;
        if (i3 % 2 != 0) {
            return interfaceC13245jfM93411;
        }
        throw null;
    }

    /* JADX INFO: renamed from: ﾒ */
    static /* synthetic */ a m93429(C13282x c13282x) {
        int i3 = (f99161 + 57) % 128;
        f99162 = i3;
        a aVar = c13282x.f99166;
        f99161 = (i3 + 123) % 128;
        return aVar;
    }

    /* JADX INFO: renamed from: ﾒ */
    static /* synthetic */ Class m93430(C13282x c13282x, Class cls) {
        int i3 = (f99162 + 55) % 128;
        f99161 = i3;
        c13282x.f99170 = cls;
        int i4 = i3 + 97;
        f99162 = i4 % 128;
        if (i4 % 2 == 0) {
            return cls;
        }
        throw null;
    }

    /* JADX INFO: renamed from: ﾒ */
    static /* synthetic */ boolean m93431() {
        int i3 = f99161 + 51;
        f99162 = i3 % 128;
        if (i3 % 2 == 0) {
            return false;
        }
        throw null;
    }

    /* JADX INFO: renamed from: ﾒ */
    static /* synthetic */ boolean m93432(C13282x c13282x, boolean z2) {
        int i3 = f99161;
        int i4 = i3 + 17;
        f99162 = i4 % 128;
        int i5 = i4 % 2;
        c13282x.f99171 = z2;
        if (i5 != 0) {
            throw null;
        }
        int i6 = i3 + 29;
        f99162 = i6 % 128;
        if (i6 % 2 != 0) {
            int i7 = 94 / 0;
        }
        return z2;
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityCreated(final Activity activity, final Bundle bundle) {
        m93416(new AbstractRunnableC13227io() { // from class: com.ironsource.adqualitysdk.sdk.i.x.1
            @Override // com.json.adqualitysdk.sdk.p209i.AbstractRunnableC13227io
            /* JADX INFO: renamed from: ｋ */
            public final void mo90808() {
                if (C13282x.m93418(C13282x.this, activity)) {
                    C13282x.m93428(C13282x.this).onActivityCreated(activity, bundle);
                    C13282x.m93431();
                    C13282x.m93432(C13282x.this, false);
                    Bundle bundle2 = bundle;
                    if (bundle2 == null) {
                        C13282x.m93426(C13282x.this, false);
                        return;
                    }
                    C13282x.m93426(C13282x.this, bundle2.getBoolean(C13282x.m93410()));
                    if (C13282x.m93417(C13282x.this)) {
                        C13282x.m93432(C13282x.this, true);
                    }
                    C13282x.m93422(C13282x.this, true);
                }
            }
        });
        int i3 = f99161 + 13;
        f99162 = i3 % 128;
        if (i3 % 2 != 0) {
            int i4 = 51 / 0;
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityDestroyed(final Activity activity) {
        m93416(new AbstractRunnableC13227io() { // from class: com.ironsource.adqualitysdk.sdk.i.x.5
            @Override // com.json.adqualitysdk.sdk.p209i.AbstractRunnableC13227io
            /* JADX INFO: renamed from: ｋ */
            public final void mo90808() {
                if (C13282x.m93418(C13282x.this, activity)) {
                    C13282x.m93428(C13282x.this).onActivityDestroyed(activity);
                    if (C13282x.m93421(C13282x.this) && C13282x.m93417(C13282x.this) && activity.isFinishing()) {
                        C13282x.this.m168394(activity);
                    }
                }
            }
        });
        f99161 = (f99162 + InterfaceC13347c3.d.b.INSTANCE_SUCCESSFUL_RECOVERY_ERROR) % 128;
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityPaused(final Activity activity) {
        m93416(new AbstractRunnableC13227io() { // from class: com.ironsource.adqualitysdk.sdk.i.x.9
            @Override // com.json.adqualitysdk.sdk.p209i.AbstractRunnableC13227io
            /* JADX INFO: renamed from: ｋ */
            public final void mo90808() {
                if (C13282x.m93418(C13282x.this, activity)) {
                    C13282x.m93428(C13282x.this).onActivityPaused(activity);
                }
            }
        });
        int i3 = f99161 + 123;
        f99162 = i3 % 128;
        if (i3 % 2 != 0) {
            int i4 = 87 / 0;
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityResumed(final Activity activity) {
        m93416(new AbstractRunnableC13227io() { // from class: com.ironsource.adqualitysdk.sdk.i.x.6
            @Override // com.json.adqualitysdk.sdk.p209i.AbstractRunnableC13227io
            /* JADX INFO: renamed from: ｋ */
            public final void mo90808() {
                if (C13282x.m93418(C13282x.this, activity)) {
                    C13282x.m93428(C13282x.this).onActivityResumed(activity);
                    C13282x.m93419(C13282x.this, false);
                    C13282x.m93432(C13282x.this, true);
                    if ((!C13282x.m93417(C13282x.this) || C13282x.m93425(C13282x.this)) && !activity.isFinishing()) {
                        C13282x c13282x = C13282x.this;
                        Activity activity2 = activity;
                        c13282x.m168393(activity2, C13282x.m93420(activity2));
                    }
                    C13282x.m93422(C13282x.this, false);
                }
            }
        });
        int i3 = f99162 + 119;
        f99161 = i3 % 128;
        if (i3 % 2 == 0) {
            throw null;
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivitySaveInstanceState(final Activity activity, final Bundle bundle) {
        m93416(new AbstractRunnableC13227io() { // from class: com.ironsource.adqualitysdk.sdk.i.x.7
            @Override // com.json.adqualitysdk.sdk.p209i.AbstractRunnableC13227io
            /* JADX INFO: renamed from: ｋ */
            public final void mo90808() {
                if (C13282x.m93418(C13282x.this, activity)) {
                    C13282x.m93428(C13282x.this).onActivitySaveInstanceState(activity, bundle);
                    Bundle bundle2 = bundle;
                    if (bundle2 != null) {
                        bundle2.putBoolean(C13282x.m93410(), C13282x.m93417(C13282x.this));
                    }
                    C13282x.m93419(C13282x.this, true);
                }
            }
        });
        int i3 = f99161 + 51;
        f99162 = i3 % 128;
        if (i3 % 2 != 0) {
            throw null;
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityStarted(final Activity activity) {
        m93416(new AbstractRunnableC13227io() { // from class: com.ironsource.adqualitysdk.sdk.i.x.10
            @Override // com.json.adqualitysdk.sdk.p209i.AbstractRunnableC13227io
            /* JADX INFO: renamed from: ｋ */
            public final void mo90808() {
                if (C13282x.m93418(C13282x.this, activity)) {
                    C13282x.m93428(C13282x.this).onActivityStarted(activity);
                }
            }
        });
        f99161 = (f99162 + 39) % 128;
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityStopped(final Activity activity) {
        m93416(new AbstractRunnableC13227io() { // from class: com.ironsource.adqualitysdk.sdk.i.x.8
            @Override // com.json.adqualitysdk.sdk.p209i.AbstractRunnableC13227io
            /* JADX INFO: renamed from: ｋ */
            public final void mo90808() {
                if (C13282x.m93418(C13282x.this, activity)) {
                    C13282x.m93428(C13282x.this).onActivityStopped(activity);
                    if (C13282x.m93421(C13282x.this) && !C13282x.m93414(C13282x.this) && activity.isFinishing()) {
                        C13282x.this.m168394(activity);
                    }
                }
            }
        });
        int i3 = f99161 + 107;
        f99162 = i3 % 128;
        if (i3 % 2 != 0) {
            throw null;
        }
    }

    /* JADX INFO: renamed from: ﻐ */
    public final void m93433() {
        int i3 = f99161 + 37;
        f99162 = i3 % 128;
        if (i3 % 2 == 0) {
            AbstractC13240ja.m93009().m93014(this);
        } else {
            AbstractC13240ja.m93009().m93014(this);
            int i4 = 60 / 0;
        }
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.json.adqualitysdk.sdk.p209i.InterfaceC13245jf
    /* JADX INFO: renamed from: ﻐ */
    public final void mo90878(final Activity activity) {
        m93416(new AbstractRunnableC13227io() { // from class: com.ironsource.adqualitysdk.sdk.i.x.2
            @Override // com.json.adqualitysdk.sdk.p209i.AbstractRunnableC13227io
            /* JADX INFO: renamed from: ｋ */
            public final void mo90808() {
                if (C13282x.m93418(C13282x.this, activity)) {
                    C13282x.m93428(C13282x.this).mo90878(activity);
                }
            }
        });
        f99161 = (f99162 + 91) % 128;
    }

    @Override // com.json.adqualitysdk.sdk.p209i.AbstractC13283y
    /* JADX INFO: renamed from: ﻐ */
    final /* synthetic */ void mo93434(Activity activity) {
        f99162 = (f99161 + 45) % 128;
        m168394(activity);
        int i3 = f99162 + 93;
        f99161 = i3 % 128;
        if (i3 % 2 == 0) {
            throw null;
        }
    }

    @Override // com.json.adqualitysdk.sdk.p209i.AbstractC13283y
    /* JADX INFO: renamed from: ﻛ */
    final InterfaceC13275q<WebView, Activity> mo90752() {
        f99161 = (f99162 + 125) % 128;
        return this;
    }

    @Override // com.json.adqualitysdk.sdk.p209i.AbstractC13283y
    /* JADX INFO: renamed from: ﻛ */
    final /* synthetic */ void mo90754(Activity activity, List list) {
        f99161 = (f99162 + 87) % 128;
        m93424(activity, (List<WebView>) list);
        int i3 = f99162 + 37;
        f99161 = i3 % 128;
        if (i3 % 2 == 0) {
            throw null;
        }
    }

    /* JADX INFO: renamed from: ﻛ */
    final void m93435(JSONObject jSONObject) {
        a aVar = new a(this, jSONObject);
        m93458((AbstractC13283y.a) aVar);
        this.f99166 = aVar;
        C13278t.m93387(new AbstractRunnableC13227io() { // from class: com.ironsource.adqualitysdk.sdk.i.x.4

            /* JADX INFO: renamed from: ｋ */
            private static int f99181 = 191;

            /* JADX INFO: renamed from: ﾇ */
            private static int f99182 = 0;

            /* JADX INFO: renamed from: ﾒ */
            private static int f99183 = 1;

            /* JADX INFO: renamed from: ｋ */
            private static String m93439(int i3, String str, int i4, boolean z2, int i5) {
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
                            cArr2[C12995a.f96253] = (char) (C12995a.f96251 + i5);
                            int i7 = C12995a.f96253;
                            cArr2[i7] = (char) (cArr2[i7] - f99181);
                            C12995a.f96253 = i7 + 1;
                        }
                        if (i3 > 0) {
                            C12995a.f96252 = i3;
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

            @Override // com.json.adqualitysdk.sdk.p209i.AbstractRunnableC13227io
            /* JADX INFO: renamed from: ｋ */
            public final void mo90808() {
                try {
                    C13282x c13282x = C13282x.this;
                    C13282x.m93430(c13282x, Class.forName(a.m93446(C13282x.m93429(c13282x))));
                    C13278t.m93389(new AbstractRunnableC13227io() { // from class: com.ironsource.adqualitysdk.sdk.i.x.4.4
                        @Override // com.json.adqualitysdk.sdk.p209i.AbstractRunnableC13227io
                        /* JADX INFO: renamed from: ｋ */
                        public final void mo90808() {
                            C13282x.this.m93433();
                        }
                    });
                    f99182 = (f99183 + 63) % 128;
                } catch (ClassNotFoundException e3) {
                    String strIntern = m93439(KeyEvent.normalizeMetaState(0) + 4, "\u0000\b\u0001\u000e\uffdd\uffff\u0010\u0005\u0012\u0005\u0010\u0015\uffdd\u0000￤�\n", 17 - (ExpandableListView.getPackedPositionForGroup(0) > 0L ? 1 : (ExpandableListView.getPackedPositionForGroup(0) == 0L ? 0 : -1)), false, 291 - (ViewConfiguration.getKeyRepeatTimeout() >> 16)).intern();
                    StringBuilder sb = new StringBuilder();
                    sb.append(m93439((ViewConfiguration.getJumpTapTimeout() >> 16) + 16, "\uffc1\b\u000f\n\u000f\u0006\u0015\u0014\n\r\uffc1\u0013\u0010\u0013\u0013￦\uffc1\u0007\u0010\uffc1\u0014\u0015\u000f\u0006\u0017\u0006\uffc1\u0010\u0015", 28 - (ExpandableListView.getPackedPositionForChild(0, 0) > 0L ? 1 : (ExpandableListView.getPackedPositionForChild(0, 0) == 0L ? 0 : -1)), true, (ViewConfiguration.getScrollDefaultDelay() >> 16) + 286).intern());
                    sb.append(a.m93446(C13282x.m93429(C13282x.this)));
                    sb.append(m93439(2 - (ViewConfiguration.getScrollBarFadeDuration() >> 16), "\r\ufff3", MotionEvent.axisFromString("") + 3, false, 236 - View.getDefaultSize(0, 0)).intern());
                    sb.append(e3.getLocalizedMessage());
                    C13270l.m93301(strIntern, sb.toString());
                }
            }
        });
        int i3 = f99162 + 53;
        f99161 = i3 % 128;
        if (i3 % 2 == 0) {
            throw null;
        }
    }

    /* JADX INFO: renamed from: ｋ */
    public final void m93436() {
        f99162 = (f99161 + InterfaceC13347c3.d.b.INSTANCE_AUCTION_RESPONSE_SUCCESS) % 128;
        m93396((InterfaceC13275q) null);
        m93437((InterfaceC13245jf) null);
        AbstractC13240ja.m93009().m93012(this);
        int i3 = f99162 + 1;
        f99161 = i3 % 128;
        if (i3 % 2 == 0) {
            int i4 = 66 / 0;
        }
    }

    @Override // com.json.adqualitysdk.sdk.p209i.InterfaceC13245jf
    /* JADX INFO: renamed from: ｋ */
    public final void mo90879(final Activity activity) {
        m93416(new AbstractRunnableC13227io() { // from class: com.ironsource.adqualitysdk.sdk.i.x.3
            @Override // com.json.adqualitysdk.sdk.p209i.AbstractRunnableC13227io
            /* JADX INFO: renamed from: ｋ */
            public final void mo90808() {
                if (C13282x.m93418(C13282x.this, activity)) {
                    C13282x.m93428(C13282x.this).mo90879(activity);
                }
            }
        });
        f99161 = (f99162 + 17) % 128;
    }

    /* JADX INFO: renamed from: ｋ, reason: avoid collision after fix types in other method and contains not printable characters */
    final void m168393(Activity activity, String str) {
        int i3 = f99162 + 91;
        f99161 = i3 % 128;
        if (i3 % 2 == 0) {
            throw null;
        }
        if (!this.f99169) {
            this.f99169 = true;
            super.mo93438(activity, str);
            return;
        }
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put(C13223ik.f98585, true);
            f99161 = (f99162 + 59) % 128;
        } catch (JSONException e3) {
            String strIntern = m93423(new int[]{-1712265611, -1247780595, -1408466290, 1667859758, 714446499, 1462737582, -514314479, -518169078, 1305135209, -405162366}, 17 - (ViewConfiguration.getWindowTouchSlop() >> 8)).intern();
            StringBuilder sb = new StringBuilder();
            sb.append(m93423(new int[]{-747974285, -449804272, 874213333, -602678962, -293009566, -1172943252, 1317762201, 1670365097, -592796680, -1413413739, -122997228, -1195648476, -1300282594, -1635168694, -2002399443, -876067087}, (ViewConfiguration.getFadingEdgeLength() >> 16) + 32).intern());
            sb.append(e3.getLocalizedMessage());
            C13270l.m93301(strIntern, sb.toString());
        }
        super.m93456(jSONObject, activity, str);
    }

    /* JADX INFO: renamed from: ｋ */
    public final void m93437(InterfaceC13245jf interfaceC13245jf) {
        int i3 = f99161;
        int i4 = i3 + 43;
        f99162 = i4 % 128;
        int i5 = i4 % 2;
        this.f99168 = interfaceC13245jf;
        if (i5 != 0) {
            throw null;
        }
        f99162 = (i3 + InterfaceC13347c3.d.b.INSTANCE_SUCCESSFUL_RECOVERY_ERROR) % 128;
    }

    @Override // com.json.adqualitysdk.sdk.p209i.AbstractC13283y
    /* JADX INFO: renamed from: ｋ */
    final /* synthetic */ void mo93438(Activity activity, String str) {
        int i3 = f99161 + 81;
        f99162 = i3 % 128;
        int i4 = i3 % 2;
        m168393(activity, str);
        if (i4 != 0) {
            throw null;
        }
    }

    @Override // com.json.adqualitysdk.sdk.p209i.AbstractC13283y
    /* JADX INFO: renamed from: ﾇ */
    final AbstractViewOnLayoutChangeListenerC12999ac mo90756() {
        C12997aa c12997aa = new C12997aa();
        f99161 = (f99162 + 33) % 128;
        return c12997aa;
    }

    @Override // com.json.adqualitysdk.sdk.p209i.AbstractC13283y
    /* JADX INFO: renamed from: ﾒ */
    final /* synthetic */ View mo90757(Activity activity) {
        f99162 = (f99161 + 69) % 128;
        View viewM93427 = m93427(activity);
        f99162 = (f99161 + 71) % 128;
        return viewM93427;
    }

    /* JADX INFO: renamed from: ﾒ, reason: avoid collision after fix types in other method and contains not printable characters */
    final void m168394(Activity activity) {
        f99161 = (f99162 + 31) % 128;
        super.mo93434(activity);
        this.f99169 = false;
        int i3 = f99161 + 83;
        f99162 = i3 % 128;
        if (i3 % 2 != 0) {
            throw null;
        }
    }
}
