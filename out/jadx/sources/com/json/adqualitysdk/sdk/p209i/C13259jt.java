package com.json.adqualitysdk.sdk.p209i;

import android.content.Context;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.graphics.Color;
import android.graphics.drawable.Drawable;
import android.media.AudioTrack;
import android.os.Process;
import android.text.TextUtils;
import android.util.TypedValue;
import android.view.View;
import android.view.ViewConfiguration;
import android.widget.ExpandableListView;
import com.json.mediationsdk.utils.IronSourceConstants;
import com.mbridge.msdk.playercommon.exoplayer2.extractor.p307ts.TsExtractor;
import io.appmetrica.analytics.BuildConfig;
import java.io.UnsupportedEncodingException;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.ironsource.adqualitysdk.sdk.i.jt */
/* JADX INFO: loaded from: classes4.dex */
public final class C13259jt {

    /* JADX INFO: renamed from: ﻛ */
    private static int f98959 = 0;

    /* JADX INFO: renamed from: ﾇ */
    private static int f98961 = 1;

    /* JADX INFO: renamed from: ﻐ */
    private static char[] f98958 = {153, 306, ' ', 'X', 'p', 'b', 'd', 'n', 'j', 'o', 'R', 187, 212, 210, 202, 203, 172, 175, 172, 162, 196, 198, 164, 166, 205, 210, 213, 204, 200, 206, 202, 205, 171, 170, 202, 196, 201, 200, 198, 200, 164, 169, 201, 201, 203, 164, 172, 211, 169, 167, 208, 211, 208, 176, 137, 164, 205, 212, 210, 210, 184, 143, '2', 'k', 'r', 'p', 'p', 'V', '-', ' ', '&', '&', '7', 'i', 'w', 245, 250, 217, 215, 249, 252, 250, 252, 253, 254, 255, 246, 240, 213, 211, 238, 246, 255, 247, 242, 246, 250, 258, 258, 247, 243, 216, 220, 247, 243, 216, 211, 241, 249, 220, 204, 237, 251, 250, 248, 242, 230, 239, 245, 238, 240, 239, 237, 238, 243, 228, 234, 258, 248, 245, 252, 250, 248, 250, 'K', '7'};

    /* JADX INFO: renamed from: ﾒ */
    private static char f98962 = 6;

    /* JADX INFO: renamed from: ｋ */
    private static char[] f98960 = {'C', 'o', 'u', 'l', 'd', 'n', '\'', 't', ' ', 'a', 'b', 'e', 'I', 'i', 'f', 'j', 's', 'c', 'v', 'g', 'p', 'k', 'm', 'r', '.', ':', 'y', '3', 'U', 'P', 'D', 'E', 'F', 'G', 'H', 'J'};

    /* JADX INFO: renamed from: ﻐ */
    public static void m93153(Context context, JSONObject jSONObject) {
        f98961 = (f98959 + 17) % 128;
        String strIntern = m93158("\u0001\u0001\u0000\u0001\u0001\u0001\u0001\u0001", false, new int[]{2, 8, 0, 0}).intern();
        String packageName = context.getPackageName();
        try {
            jSONObject.put(m93158("\u0001\u0000", false, new int[]{0, 2, 195, 0}).intern(), packageName);
            f98961 = (f98959 + 67) % 128;
        } catch (JSONException e3) {
            C13270l.m93303(strIntern, m93156(Drawable.resolveOpacity(0, 0) + 34, (byte) (96 - View.MeasureSpec.getMode(0)), "\u0001\u0002\u0003\u0004\u0005\u0000\u0007\b\t\nÄÄ\t\u000b\u0003\u0000\u0005\u0004\u0006\u0011\u0002\n\u0011\u0001\r\u0002\t\b\u0002\u0007\u0010\u0011\u0002\u0000").intern(), e3);
        }
        PackageManager packageManager = context.getPackageManager();
        try {
            jSONObject.put(m93156(3 - (ViewConfiguration.getScrollFriction() > 0.0f ? 1 : (ViewConfiguration.getScrollFriction() == 0.0f ? 0 : -1)), (byte) (84 - View.getDefaultSize(0, 0)), "\f\u000f").intern(), packageManager.getInstallerPackageName(packageName));
        } catch (JSONException e4) {
            StringBuilder sb = new StringBuilder();
            sb.append(m93158("\u0001\u0000\u0000\u0001\u0000\u0000\u0001\u0001\u0000\u0001\u0001\u0000\u0000\u0001\u0001\u0001\u0001\u0001\u0001\u0000\u0001\u0001\u0000\u0000\u0001\u0000\u0000\u0000\u0000\u0000\u0001\u0000\u0001\u0000\u0000\u0001\u0000\u0001\u0001\u0000\u0001\u0000\u0001\u0000\u0000\u0001\u0001\u0000\u0001\u0001\u0000\u0000", false, new int[]{10, 52, 98, 0}).intern());
            sb.append(e4.getLocalizedMessage());
            C13270l.m93292(strIntern, sb.toString());
        }
        try {
            PackageInfo packageInfo = packageManager.getPackageInfo(packageName, 0);
            jSONObject.put(m93156((AudioTrack.getMinVolume() > 0.0f ? 1 : (AudioTrack.getMinVolume() == 0.0f ? 0 : -1)) + 2, (byte) (10 - Color.blue(0)), "\u0017\f").intern(), Integer.toString(packageInfo.versionCode));
            jSONObject.put(m93156(1 - ExpandableListView.getPackedPositionChild(0L), (byte) (View.getDefaultSize(0, 0) + 27), "\u0017\u0000").intern(), packageInfo.versionName);
        } catch (PackageManager.NameNotFoundException e5) {
            StringBuilder sb2 = new StringBuilder();
            sb2.append(m93156(TextUtils.getTrimmedLength("") + 33, (byte) (Color.red(0) + 16), "\u0001\u0002\u0003\u0004\u0005\u0000\u0007\b\u0007\u0014\u0006\b\u000e\u001a\u000b\u000f\u001b\u000f\u0017\u0007\n\u0014\u000b\u0003\u0007\u0015\u0011\u001d\u000e\u0014\u0005\u00130").intern());
            sb2.append(packageName);
            sb2.append(m93158("\u0001\u0001\u0000\u0001\u0001\u0000\u0000\u0000\u0001\u0001", false, new int[]{62, 10, 0, 7}).intern());
            sb2.append(e5.getLocalizedMessage());
            C13270l.m93292(strIntern, sb2.toString());
        } catch (JSONException e6) {
            StringBuilder sb3 = new StringBuilder();
            sb3.append(m93156(Drawable.resolveOpacity(0, 0) + 46, (byte) (TextUtils.lastIndexOf("", '0', 0) + 104), "\u0001\u0002\u0003\u0004\u0005\u0000\u0007\b\t\nËË\t\n××\u0006\u0014\u0011\u001d\u0011\u000e\u0002\u0000\u0007\u000e\u0002\u0011\u0002\u0007\r\u0007\t\u000e\r\u0004\u0000\u001d\t\u0006ÙÙ\u0005\u0013\u001a\u0007").intern());
            sb3.append(e6.getLocalizedMessage());
            C13270l.m93292(strIntern, sb3.toString());
        }
        try {
            jSONObject.put(m93158("\u0000\u0000", true, new int[]{72, 2, 0, 0}).intern(), packageManager.getApplicationLabel(packageManager.getApplicationInfo(packageName, 0)).toString());
        } catch (PackageManager.NameNotFoundException e7) {
            StringBuilder sb4 = new StringBuilder();
            sb4.append(m93156(33 - (ViewConfiguration.getMinimumFlingVelocity() >> 16), (byte) (TextUtils.indexOf("", "", 0, 0) + 16), "\u0001\u0002\u0003\u0004\u0005\u0000\u0007\b\u0007\u0014\u0006\b\u000e\u001a\u000b\u000f\u001b\u000f\u0017\u0007\n\u0014\u000b\u0003\u0007\u0015\u0011\u001d\u000e\u0014\u0005\u00130").intern());
            sb4.append(packageName);
            sb4.append(m93158("\u0001\u0001\u0000\u0001\u0001\u0000\u0000\u0000\u0001\u0001", false, new int[]{62, 10, 0, 7}).intern());
            sb4.append(e7.getLocalizedMessage());
            C13270l.m93292(strIntern, sb4.toString());
        } catch (JSONException e8) {
            StringBuilder sb5 = new StringBuilder();
            sb5.append(m93156(43 - (Process.myPid() >> 22), (byte) (72 - (ViewConfiguration.getDoubleTapTimeout() >> 16)), "\u0001\u0002\u0003\u0004\u0005\u0000\u0007\b\t\n¬¬\t\n¸¸\u000b\u0002\n\u0015\u0006\t\u0011\u0001\r\u0002\t\b\u0002\u0007\u0010\u0011\u0002\u0000\u001a\u0006\u0011\u001d\u0013\u0005\u0013\u001dh").intern());
            sb5.append(e8.getLocalizedMessage());
            C13270l.m93292(strIntern, sb5.toString());
        }
    }

    /* JADX INFO: renamed from: ﻛ */
    public static boolean m93154(Context context, String str) {
        int i3 = f98961 + BuildConfig.API_LEVEL;
        f98959 = i3 % 128;
        if (i3 % 2 != 0) {
            context.checkCallingOrSelfPermission(str);
            throw null;
        }
        if (context.checkCallingOrSelfPermission(str) == 0) {
            return true;
        }
        f98961 = (f98959 + 93) % 128;
        return false;
    }

    /* JADX INFO: renamed from: ﾇ */
    public static String m93155() {
        f98959 = (f98961 + 123) % 128;
        try {
            try {
                Class.forName(m93156(30 - (TypedValue.complexToFraction(0, 0.0f, 0.0f) > 0.0f ? 1 : (TypedValue.complexToFraction(0, 0.0f, 0.0f) == 0.0f ? 0 : -1)), (byte) (TextUtils.lastIndexOf("", '0', 0, 0) + 106), "\r\u0005\u0012\u001c\u0003\u0000\u0013\r\u001b\u001c\u0000\u001c\u0015\u0002\b\u001b\u0011\u001d\u0019\u001d\u0001\u0011\b\u0019\u001b\u0005\b\u001b\u0011\u001d").intern());
                String strIntern = m93156(1 - View.combineMeasuredStates(0, 0), (byte) (35 - (ViewConfiguration.getScrollBarFadeDuration() >> 16)), "\u0098").intern();
                int i3 = f98959 + 29;
                f98961 = i3 % 128;
                if (i3 % 2 == 0) {
                    int i4 = 88 / 0;
                }
                return strIntern;
            } catch (ClassNotFoundException unused) {
                Class.forName(m93158("\u0001\u0000\u0000\u0001\u0001\u0001\u0001\u0001\u0001\u0000\u0000\u0001\u0001\u0000\u0001\u0001\u0001\u0001\u0000\u0000\u0001\u0001\u0001\u0001\u0000\u0001\u0001\u0001\u0001\u0001\u0001\u0001\u0001\u0000\u0001\u0000\u0001\u0000\u0000\u0000\u0001\u0001\u0001\u0000\u0001\u0000\u0000\u0001\u0001\u0000\u0000\u0000\u0001\u0000\u0001\u0001\u0001\u0000\u0000\u0001", false, new int[]{74, 60, IronSourceConstants.USING_CACHE_FOR_INIT_EVENT, 0}).intern());
                return m93158("\u0000", true, new int[]{TsExtractor.TS_STREAM_TYPE_SPLICE_INFO, 1, 53, 1}).intern();
            }
        } catch (ClassNotFoundException unused2) {
            return m93158("\u0000", false, new int[]{TsExtractor.TS_STREAM_TYPE_E_AC3, 1, 0, 1}).intern();
        }
    }

    /* JADX INFO: renamed from: ﾒ */
    private static String m93156(int i3, byte b3, String str) {
        String str2;
        Object charArray = str;
        if (str != null) {
            charArray = str.toCharArray();
        }
        char[] cArr = (char[]) charArray;
        synchronized (C13185h.f98353) {
            try {
                char[] cArr2 = f98960;
                char c3 = f98962;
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

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: ﾒ */
    public static String m93157(Context context) {
        int i3 = f98961 + 35;
        f98959 = i3 % 128;
        try {
            String str = (i3 % 2 != 0 ? context.getPackageManager().getPackageInfo(context.getPackageName(), 1) : context.getPackageManager().getPackageInfo(context.getPackageName(), 0)).versionName;
            f98959 = (f98961 + 87) % 128;
            return str;
        } catch (PackageManager.NameNotFoundException e3) {
            String strIntern = m93158("\u0001\u0001\u0000\u0001\u0001\u0001\u0001\u0001", false, new int[]{2, 8, 0, 0}).intern();
            StringBuilder sb = new StringBuilder();
            sb.append(m93156(33 - View.MeasureSpec.getMode(0), (byte) ((ViewConfiguration.getZoomControlsTimeout() > 0L ? 1 : (ViewConfiguration.getZoomControlsTimeout() == 0L ? 0 : -1)) + 15), "\u0001\u0002\u0003\u0004\u0005\u0000\u0007\b\u0007\u0014\u0006\b\u000e\u001a\u000b\u000f\u001b\u000f\u0017\u0007\n\u0014\u000b\u0003\u0007\u0015\u0011\u001d\u000e\u0014\u0005\u00130").intern());
            sb.append((String) context);
            sb.append(m93158("\u0001\u0001\u0000\u0001\u0001\u0000\u0000\u0000\u0001\u0001", false, new int[]{62, 10, 0, 7}).intern());
            sb.append(e3.getLocalizedMessage());
            C13270l.m93292(strIntern, sb.toString());
            return null;
        }
    }

    /* JADX INFO: renamed from: ﾒ */
    private static String m93158(String str, boolean z2, int[] iArr) throws UnsupportedEncodingException {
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
                System.arraycopy(f98958, i3, cArr, 0, i4);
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
}
