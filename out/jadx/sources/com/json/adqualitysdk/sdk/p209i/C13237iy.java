package com.json.adqualitysdk.sdk.p209i;

import android.graphics.Color;
import android.graphics.ImageFormat;
import android.graphics.PointF;
import android.os.Process;
import android.os.SystemClock;
import android.text.AndroidCharacter;
import android.text.TextUtils;
import android.view.Gravity;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.widget.ExpandableListView;
import java.io.UnsupportedEncodingException;
import java.util.ArrayList;
import java.util.List;
import okhttp3.internal.http2.Settings;
import okio.Utf8;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.ironsource.adqualitysdk.sdk.i.iy */
/* JADX INFO: loaded from: classes5.dex */
public final class C13237iy {

    /* JADX INFO: renamed from: ﮐ */
    private static int f98727 = 1;

    /* JADX INFO: renamed from: ﱟ */
    private static int f98728;

    /* JADX INFO: renamed from: ｋ */
    private static char[] f98729 = {'2', 'f', 'd', 'i', 'p', 'q', 'c', '\\', 'f', 'e', 'b', 'R', '5', '$', 'n'};

    /* JADX INFO: renamed from: ﻐ */
    private final String f98730;

    /* JADX INFO: renamed from: ﻛ */
    private final int f98731;

    /* JADX INFO: renamed from: ﾇ */
    private final String f98732;

    /* JADX INFO: renamed from: ﾒ */
    private final C13244je f98733;

    /* JADX INFO: renamed from: com.ironsource.adqualitysdk.sdk.i.iy$d */
    /* JADX INFO: loaded from: classes3.dex */
    public interface d {
        /* JADX INFO: renamed from: ﻐ */
        void mo90880(List<C13234iv> list);
    }

    /* JADX INFO: renamed from: com.ironsource.adqualitysdk.sdk.i.iy$e */
    /* JADX INFO: loaded from: classes3.dex */
    public interface e {
        /* JADX INFO: renamed from: ﾇ */
        void mo90881(int i3);
    }

    public C13237iy(String str, String str2, C13244je c13244je) {
        this(str, str2, c13244je, (byte) 0);
    }

    private C13237iy(String str, String str2, C13244je c13244je, byte b3) {
        this.f98732 = str2;
        this.f98731 = 10000;
        this.f98730 = str;
        this.f98733 = c13244je;
    }

    /* JADX INFO: renamed from: ﻐ */
    static /* synthetic */ String m92983(C13237iy c13237iy) {
        int i3 = f98728 + 59;
        f98727 = i3 % 128;
        if (i3 % 2 == 0) {
            c13237iy.m92992();
            throw null;
        }
        String strM92992 = c13237iy.m92992();
        int i4 = f98727 + 93;
        f98728 = i4 % 128;
        if (i4 % 2 == 0) {
            return strM92992;
        }
        throw null;
    }

    /* JADX INFO: renamed from: ﻛ */
    static /* synthetic */ String m92984(C13237iy c13237iy, C13234iv c13234iv) {
        f98727 = (f98728 + 79) % 128;
        String strM92988 = c13237iy.m92988(c13234iv);
        int i3 = f98727 + 3;
        f98728 = i3 % 128;
        if (i3 % 2 == 0) {
            return strM92988;
        }
        throw null;
    }

    /* JADX INFO: renamed from: ﻛ */
    private static String m92985(String str, boolean z2, int[] iArr) throws UnsupportedEncodingException {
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
                System.arraycopy(f98729, i3, cArr, 0, i4);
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

    /* JADX INFO: renamed from: ｋ */
    static /* synthetic */ int m92986(C13237iy c13237iy) {
        int i3 = f98727 + 27;
        int i4 = i3 % 128;
        f98728 = i4;
        int i5 = i3 % 2 != 0 ? 11378 : 10000;
        f98727 = (i4 + 27) % 128;
        return i5;
    }

    /* JADX INFO: renamed from: ｋ */
    public static C13234iv m92987(JSONObject jSONObject) {
        C13234iv c13234iv = new C13234iv(jSONObject);
        int i3 = f98728 + 25;
        f98727 = i3 % 128;
        if (i3 % 2 == 0) {
            int i4 = 46 / 0;
        }
        return c13234iv;
    }

    /* JADX INFO: renamed from: ｋ */
    private String m92988(C13234iv c13234iv) {
        int i3 = f98728 + 57;
        f98727 = i3 % 128;
        int i4 = i3 % 2;
        String strM92951 = c13234iv.m92951();
        if (i4 == 0) {
            m92989(strM92951);
            throw null;
        }
        String strM92989 = m92989(strM92951);
        f98727 = (f98728 + 19) % 128;
        return strM92989;
    }

    /* JADX INFO: renamed from: ｋ */
    private String m92989(String str) {
        StringBuilder sb = new StringBuilder();
        sb.append(this.f98732);
        sb.append(str);
        String string = sb.toString();
        int i3 = f98728 + 117;
        f98727 = i3 % 128;
        if (i3 % 2 != 0) {
            return string;
        }
        throw null;
    }

    /* JADX INFO: renamed from: ﾇ */
    static /* synthetic */ C13244je m92990(C13237iy c13237iy) {
        int i3 = f98728;
        f98727 = (i3 + 45) % 128;
        C13244je c13244je = c13237iy.f98733;
        f98727 = (i3 + 25) % 128;
        return c13244je;
    }

    /* JADX INFO: renamed from: ﾇ */
    static /* synthetic */ String m92991(C13237iy c13237iy, String str) {
        f98727 = (f98728 + 117) % 128;
        String strM92989 = c13237iy.m92989(str);
        f98728 = (f98727 + 91) % 128;
        return strM92989;
    }

    /* JADX INFO: renamed from: ﾒ */
    private String m92992() {
        StringBuilder sb = new StringBuilder();
        sb.append(m92985("\u0001\u0000\u0000\u0001\u0001\u0001\u0001\u0000\u0001\u0001\u0000\u0000\u0001\u0000", true, new int[]{0, 14, 0, 12}).intern());
        sb.append(this.f98730);
        sb.append(m92985(null, true, new int[]{14, 1, 69, 1}).intern());
        String string = sb.toString();
        int i3 = f98727 + 47;
        f98728 = i3 % 128;
        if (i3 % 2 == 0) {
            return string;
        }
        throw null;
    }

    /* JADX INFO: renamed from: ﾇ */
    public final void m92993(final int i3, final d dVar) {
        C13244je.m93071().post(new AbstractRunnableC13227io() { // from class: com.ironsource.adqualitysdk.sdk.i.iy.1

            /* JADX INFO: renamed from: ﮐ */
            private static int f98734 = 1;

            /* JADX INFO: renamed from: ﻛ */
            private static int f98735 = 88;

            /* JADX INFO: renamed from: ｋ */
            private static int f98736;

            /* JADX INFO: renamed from: ﻐ */
            private static String m92997(boolean z2, String str, int i4, int i5, int i6) {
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
                            int i7 = C12995a.f96253;
                            if (i7 >= i5) {
                                break;
                            }
                            C12995a.f96251 = cArr[i7];
                            cArr2[C12995a.f96253] = (char) (C12995a.f96251 + i4);
                            int i8 = C12995a.f96253;
                            cArr2[i8] = (char) (cArr2[i8] - f98735);
                            C12995a.f96253 = i8 + 1;
                        }
                        if (i6 > 0) {
                            C12995a.f96252 = i6;
                            char[] cArr3 = new char[i5];
                            System.arraycopy(cArr2, 0, cArr3, 0, i5);
                            int i9 = C12995a.f96252;
                            System.arraycopy(cArr3, 0, cArr2, i5 - i9, i9);
                            int i10 = C12995a.f96252;
                            System.arraycopy(cArr3, i10, cArr2, 0, i5 - i10);
                        }
                        if (z2) {
                            char[] cArr4 = new char[i5];
                            C12995a.f96253 = 0;
                            while (true) {
                                int i11 = C12995a.f96253;
                                if (i11 >= i5) {
                                    break;
                                }
                                cArr4[i11] = cArr2[(i5 - i11) - 1];
                                C12995a.f96253 = i11 + 1;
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
                final ArrayList arrayList = new ArrayList();
                f98736 = (f98734 + 73) % 128;
                for (String str : C13237iy.m92990(C13237iy.this).m93073(C13237iy.m92991(C13237iy.this, m92997(false, "\u0000", 130 - TextUtils.getOffsetBefore("", 0), 1 - TextUtils.getCapsMode("", 0, 0), -ExpandableListView.getPackedPositionChild(0L)).intern()), i3).values()) {
                    try {
                        JSONObject jSONObject = new JSONObject(str);
                        arrayList.add(new C13234iv(jSONObject.getJSONObject(m92997(true, "\ufff9ￜ\f\u000b\u0007\b\ufff9\f", (ViewConfiguration.getScrollFriction() > 0.0f ? 1 : (ViewConfiguration.getScrollFriction() == 0.0f ? 0 : -1)) + 191, 8 - Color.red(0), 7 - (SystemClock.uptimeMillis() > 0L ? 1 : (SystemClock.uptimeMillis() == 0L ? 0 : -1))).intern()), jSONObject.optString(m92997(false, "￼\ufff7\b\b", View.MeasureSpec.makeMeasureSpec(0, 0) + 197, 5 - (SystemClock.elapsedRealtime() > 0L ? 1 : (SystemClock.elapsedRealtime() == 0L ? 0 : -1)), 2 - Color.red(0)).intern())));
                        f98734 = (f98736 + 25) % 128;
                    } catch (Exception unused) {
                        String strM92983 = C13237iy.m92983(C13237iy.this);
                        String strIntern = m92997(true, "\ufffe￠\u0002\u0004\ufffe\u000f\f\u0011\ufff0\u0002\u0005\u0000", 187 - (ViewConfiguration.getPressedStateDuration() >> 16), TextUtils.indexOf("", "") + 12, ((byte) KeyEvent.getModifierMetaStateMask()) + 3).intern();
                        StringBuilder sb = new StringBuilder();
                        sb.append(m92997(false, "\nￅ\b\u0006\b\r\n\tￅ\n\u001b\n\u0013\u0019ￓￅ\u0018\u0019\u0017\u000e\u0013\fￅ\u001b\u0006\u0011\u001a\n\uffdfￅ￨\u0014\u001a\u0011\t\u0013ￌ\u0019ￅ\b\u0017\n\u0006\u0019", 179 - View.MeasureSpec.getSize(0), 44 - TextUtils.getOffsetBefore("", 0), 30 - (ViewConfiguration.getMaximumFlingVelocity() >> 16)).intern());
                        sb.append(str);
                        C13270l.m93309(strM92983, strIntern, sb.toString(), true);
                    }
                }
                C13278t.m93389(new AbstractRunnableC13227io() { // from class: com.ironsource.adqualitysdk.sdk.i.iy.1.5
                    @Override // com.json.adqualitysdk.sdk.p209i.AbstractRunnableC13227io
                    /* JADX INFO: renamed from: ｋ */
                    public final void mo90808() {
                        dVar.mo90880(arrayList);
                    }
                });
            }

            @Override // com.json.adqualitysdk.sdk.p209i.AbstractRunnableC13227io
            /* JADX INFO: renamed from: ﾒ */
            public final void mo91123(Throwable th) {
                super.mo91123(th);
                C13278t.m93389(new AbstractRunnableC13227io() { // from class: com.ironsource.adqualitysdk.sdk.i.iy.1.3
                    @Override // com.json.adqualitysdk.sdk.p209i.AbstractRunnableC13227io
                    /* JADX INFO: renamed from: ｋ */
                    public final void mo90808() {
                        dVar.mo90880(new ArrayList());
                    }
                });
                int i4 = f98734 + 119;
                f98736 = i4 % 128;
                if (i4 % 2 != 0) {
                    throw null;
                }
            }
        });
        int i4 = f98727 + 95;
        f98728 = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 54 / 0;
        }
    }

    /* JADX INFO: renamed from: ﾇ */
    public final void m92994(final e eVar) {
        C13244je.m93071().post(new AbstractRunnableC13227io() { // from class: com.ironsource.adqualitysdk.sdk.i.iy.3

            /* JADX INFO: renamed from: ﮐ */
            private static int f98753 = 1;

            /* JADX INFO: renamed from: ﱡ */
            private static int f98754 = 0;

            /* JADX INFO: renamed from: ﻛ */
            private static int f98755 = 0;

            /* JADX INFO: renamed from: ﾇ */
            private static long f98756 = 0;

            /* JADX INFO: renamed from: ﾒ */
            private static char f98757 = 23262;

            /* JADX INFO: renamed from: ﻐ */
            private static String m92999(String str, String str2, String str3, char c3, int i3) {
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
                                cArr6[i8] = (char) (((((long) (c5 ^ cArr2[i8])) ^ f98756) ^ ((long) f98755)) ^ ((long) f98757));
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

            @Override // com.json.adqualitysdk.sdk.p209i.AbstractRunnableC13227io
            /* JADX INFO: renamed from: ｋ */
            public final void mo90808() {
                final int iM93079 = C13237iy.m92990(C13237iy.this).m93079(C13237iy.m92991(C13237iy.this, m92999("\u0000\u0000\u0000\u0000", "Ć", "プ㝔ﴬ\uef90", (char) (37118 - (SystemClock.elapsedRealtime() > 0L ? 1 : (SystemClock.elapsedRealtime() == 0L ? 0 : -1))), 741823535 - TextUtils.indexOf((CharSequence) "", '0', 0)).intern()));
                C13278t.m93389(new AbstractRunnableC13227io() { // from class: com.ironsource.adqualitysdk.sdk.i.iy.3.1
                    @Override // com.json.adqualitysdk.sdk.p209i.AbstractRunnableC13227io
                    /* JADX INFO: renamed from: ｋ */
                    public final void mo90808() {
                        eVar.mo90881(iM93079);
                    }
                });
                f98754 = (f98753 + 101) % 128;
            }
        });
        f98728 = (f98727 + 83) % 128;
    }

    /* JADX INFO: renamed from: ﾒ */
    public final void m92995(final C13234iv c13234iv) {
        C13244je.m93071().post(new AbstractRunnableC13227io() { // from class: com.ironsource.adqualitysdk.sdk.i.iy.5
            @Override // com.json.adqualitysdk.sdk.p209i.AbstractRunnableC13227io
            /* JADX INFO: renamed from: ｋ */
            public final void mo90808() {
                C13237iy.m92990(C13237iy.this).m93076(C13237iy.m92984(C13237iy.this, c13234iv));
            }
        });
        f98728 = (f98727 + 71) % 128;
    }

    /* JADX INFO: renamed from: ﾒ */
    public final void m92996(final C13234iv c13234iv, final AbstractRunnableC13227io abstractRunnableC13227io) {
        C13244je.m93071().post(new AbstractRunnableC13227io() { // from class: com.ironsource.adqualitysdk.sdk.i.iy.2

            /* JADX INFO: renamed from: ﮐ */
            private static int f98743 = 1027222818;

            /* JADX INFO: renamed from: ﱟ */
            private static short[] f98744 = null;

            /* JADX INFO: renamed from: ﱡ */
            private static int f98745 = 0;

            /* JADX INFO: renamed from: ﺙ */
            private static int f98746 = 1;

            /* JADX INFO: renamed from: ﻏ */
            private static byte[] f98747 = {91, -93, 74, -90, 94, -124, 75, 88, -96, -89, -69, -126, 109, 104, -101, 96, -36, 61, -112, -102, -43, 52, -121, 105, -40, 40, 109, -107, 124, -112, 104, -110, -64, Utf8.REPLACEMENT_BYTE, -100, 109, -44, Utf8.REPLACEMENT_BYTE, -34, 42, -98, -115, -80, 108, 46, -112, 108, -47, 62, -103, -38, 62, -103, -110, -121, -29, 52, -37, -34, 45, -42, 106, -100, -36, 32, 36, 32, 39, 59, 0, 0, 0, 0};

            /* JADX INFO: renamed from: ﻛ */
            private static int f98748 = -1543167825;

            /* JADX INFO: renamed from: ﾇ */
            private static int f98749 = 22;

            /* JADX INFO: renamed from: ﾇ */
            private static String m92998(int i3, int i4, int i5, short s2, byte b3) {
                String string;
                synchronized (C13271m.f99031) {
                    try {
                        StringBuilder sb = new StringBuilder();
                        int i6 = f98749;
                        int i7 = i5 + i6;
                        int i8 = i7 == -1 ? 1 : 0;
                        if (i8 != 0) {
                            byte[] bArr = f98747;
                            i7 = bArr != null ? (byte) (bArr[f98748 + i4] + i6) : (short) (f98744[f98748 + i4] + i6);
                        }
                        if (i7 > 0) {
                            C13271m.f99036 = ((i4 + i7) - 2) + f98748 + i8;
                            C13271m.f99032 = b3;
                            char c3 = (char) (i3 + f98743);
                            C13271m.f99033 = c3;
                            sb.append(c3);
                            C13271m.f99035 = C13271m.f99033;
                            C13271m.f99034 = 1;
                            while (C13271m.f99034 < i7) {
                                byte[] bArr2 = f98747;
                                if (bArr2 != null) {
                                    int i9 = C13271m.f99036;
                                    C13271m.f99036 = i9 - 1;
                                    C13271m.f99033 = (char) (C13271m.f99035 + (((byte) (bArr2[i9] + s2)) ^ C13271m.f99032));
                                } else {
                                    short[] sArr = f98744;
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

            @Override // com.json.adqualitysdk.sdk.p209i.AbstractRunnableC13227io
            /* JADX INFO: renamed from: ｋ */
            public final void mo90808() {
                if (C13237iy.m92990(C13237iy.this).m93079(C13237iy.m92991(C13237iy.this, m92998(TextUtils.getOffsetAfter("", 0) - 1027222776, 1543167825 - Color.red(0), (PointF.length(0.0f, 0.0f) > 0.0f ? 1 : (PointF.length(0.0f, 0.0f) == 0.0f ? 0 : -1)) - 21, (short) (Process.myPid() >> 22), (byte) ((-31) - Gravity.getAbsoluteGravity(0, 0))).intern())) <= C13237iy.m92986(C13237iy.this)) {
                    f98745 = (f98746 + 107) % 128;
                    String strM92984 = C13237iy.m92984(C13237iy.this, c13234iv);
                    if (TextUtils.isEmpty(strM92984)) {
                        f98746 = (f98745 + 59) % 128;
                        C13270l.m93309(C13237iy.m92983(C13237iy.this), m92998(TextUtils.indexOf((CharSequence) "", '0') - 1027222750, TextUtils.getCapsMode("", 0, 0) + 1543167825, (-10) - (KeyEvent.getMaxKeyCode() >> 16), (short) (Process.myPid() >> 22), (byte) ((-92) - TextUtils.indexOf((CharSequence) "", '0', 0, 0))).intern(), m92998((-1027222734) - KeyEvent.normalizeMetaState(0), Color.green(0) + 1543167836, (ViewConfiguration.getKeyRepeatDelay() >> 16) + 23, (short) (Process.getGidForName("") + 1), (byte) ((-109) - (PointF.length(0.0f, 0.0f) > 0.0f ? 1 : (PointF.length(0.0f, 0.0f) == 0.0f ? 0 : -1)))).intern(), true);
                        return;
                    } else {
                        try {
                            String string = c13234iv.m92950().toString();
                            C13270l.m93312(C13237iy.m92983(C13237iy.this), m92998((-1027222751) - View.combineMeasuredStates(0, 0), 1543167825 - (ViewConfiguration.getWindowTouchSlop() >> 8), (-11) - ImageFormat.getBitsPerPixel(0), (short) View.combineMeasuredStates(0, 0), (byte) ((ViewConfiguration.getTapTimeout() >> 16) - 91)).intern(), m92998((ViewConfiguration.getTouchSlop() >> 8) - 1027222751, (SystemClock.elapsedRealtime() > 0L ? 1 : (SystemClock.elapsedRealtime() == 0L ? 0 : -1)) + 1543167879, AndroidCharacter.getMirror('0') - '7', (short) ((-16777216) - Color.rgb(0, 0, 0)), (byte) (37 - (ViewConfiguration.getFadingEdgeLength() >> 16))).intern(), string, true);
                            C13237iy.m92990(C13237iy.this).m93077(strM92984, string);
                        } catch (JSONException unused) {
                            return;
                        }
                    }
                }
                AbstractRunnableC13227io abstractRunnableC13227io2 = abstractRunnableC13227io;
                if (abstractRunnableC13227io2 != null) {
                    int i3 = f98746 + 27;
                    f98745 = i3 % 128;
                    int i4 = i3 % 2;
                    C13278t.m93389(abstractRunnableC13227io2);
                    if (i4 != 0) {
                        throw null;
                    }
                }
            }
        });
        int i3 = f98727 + 119;
        f98728 = i3 % 128;
        if (i3 % 2 != 0) {
            throw null;
        }
    }
}
