package com.json.adqualitysdk.sdk.p209i;

import android.graphics.Color;
import android.graphics.ImageFormat;
import android.media.AudioTrack;
import android.os.Process;
import android.os.SystemClock;
import android.text.TextUtils;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.widget.ExpandableListView;
import com.applovin.exoplayer2.common.base.Ascii;
import io.appmetrica.analytics.BuildConfig;
import java.io.UnsupportedEncodingException;
import java.security.GeneralSecurityException;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import javax.crypto.BadPaddingException;
import javax.crypto.Cipher;
import javax.crypto.IllegalBlockSizeException;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.IvParameterSpec;
import javax.crypto.spec.PBEKeySpec;
import javax.crypto.spec.SecretKeySpec;

/* JADX INFO: renamed from: com.ironsource.adqualitysdk.sdk.i.hz */
/* JADX INFO: loaded from: classes14.dex */
public final class C13211hz {

    /* JADX INFO: renamed from: ﮐ */
    private static int f98512 = 0;

    /* JADX INFO: renamed from: ﱟ */
    private static int f98513 = 1;

    /* JADX INFO: renamed from: ﻏ */
    private static int f98514;

    /* JADX INFO: renamed from: ﻛ */
    private static final byte[] f98515;

    /* JADX INFO: renamed from: ﾇ */
    private static int[] f98516;

    /* JADX INFO: renamed from: ﻐ */
    private SecretKey f98517;

    /* JADX INFO: renamed from: ｋ */
    private Cipher f98518;

    /* JADX INFO: renamed from: ﾒ */
    private Cipher f98519;

    /* JADX INFO: renamed from: com.ironsource.adqualitysdk.sdk.i.hz$e */
    /* JADX INFO: loaded from: classes13.dex */
    public class e extends Exception {
        public e(String str) {
            super(str);
        }
    }

    static {
        m92870();
        f98515 = new byte[]{Ascii.DLE, 74, 71, -80, 32, 101, -47, 72, 117, -14, 0, -29, 70, 65, -12, 74};
        f98514 = (f98513 + 55) % 128;
    }

    public C13211hz(byte[] bArr, String str, String str2, String str3) {
        byte[] bArrDigest;
        try {
            SecretKeyFactory secretKeyFactory = SecretKeyFactory.getInstance(m92871(new int[]{-1241765392, -1548515945, 235970642, 1525436194, -2091861601, 747701949, -1810977020, 505543024, 1296661128, -1935892336, -1834067484, 2142209229, 1051850198, -1125532951, 1452949141, 2018644470}, View.resolveSize(0, 0) + 29).intern());
            StringBuilder sb = new StringBuilder();
            sb.append(str);
            sb.append(str2);
            sb.append(str3);
            bArrDigest = secretKeyFactory.generateSecret(new PBEKeySpec(sb.toString().toCharArray(), bArr, 1024, 256)).getEncoded();
        } catch (GeneralSecurityException unused) {
            C13215ic.m92885(m92869(false, "￪￮￼\ufff8\u000b\u000f\u001e\u001c\f\n\u001d\u0018\u001b\ufff4￮￮\uffff￪\uffc9", MotionEvent.axisFromString("") + 224, (ViewConfiguration.getTouchSlop() >> 8) + 19, ((byte) KeyEvent.getModifierMetaStateMask()) + Ascii.f52490SO).intern(), m92869(false, "\u0011\u0002\u0015\n\u0003\r\u0006\uffc1\u0005\u0006\u0017\n\u0004\u0006ￏ\uffc1\ufff5\u0013\u001a\n\u000f\b\uffc1\u0005\n\u0007\u0007\u0006\u0013\u0006\u000f\u0015\uffc1\u0002\u0011\u0011\u0013\u0010\u0002\u0004\tￏ\ufff1\u0013\u0010\u0003\u0002\u0003\r\u001a\uffc1\u0002\u000f\uffc1\n\u000f\u0004\u0010\u000e", (ViewConfiguration.getDoubleTapTimeout() >> 16) + 231, View.MeasureSpec.getMode(0) + 59, (ViewConfiguration.getWindowTouchSlop() >> 8) + 42).intern());
            try {
                MessageDigest messageDigest = MessageDigest.getInstance(m92871(new int[]{-1608358933, 871662238}, 3 - (ViewConfiguration.getScrollBarSize() >> 8)).intern());
                StringBuilder sb2 = new StringBuilder();
                sb2.append(str);
                sb2.append(str2);
                sb2.append(str3);
                for (char c3 : sb2.toString().toCharArray()) {
                    messageDigest.update((byte) c3);
                }
                bArrDigest = messageDigest.digest();
            } catch (NoSuchAlgorithmException e3) {
                throw new RuntimeException(m92869(false, "\u0010\ufffb\u0006\u0003\ufffeﾺ\uffff\b\u0010\u0003\f\t\b\u0007\uffff\b\u000e￣\b", TextUtils.getTrimmedLength("") + 238, TextUtils.indexOf("", "", 0) + 19, 17 - View.resolveSizeAndState(0, 0, 0)).intern(), e3);
            }
        }
        this.f98517 = new SecretKeySpec(bArrDigest, m92869(false, "\ufff9�\u000b", TextUtils.lastIndexOf("", '0') + 209, 3 - View.MeasureSpec.getMode(0), View.combineMeasuredStates(0, 0) + 3).intern());
        m92868();
    }

    /* JADX INFO: renamed from: ﻐ */
    private void m92868() {
        try {
            Cipher cipher = Cipher.getInstance(m92869(false, "\u0005\uffe7\u0002\u0013\u0016\u0016\u001b \u0019\ufff3\ufff7\u0005￡\ufff5\ufff4\ufff5￡\u0002�\ufff5", (SystemClock.uptimeMillis() > 0L ? 1 : (SystemClock.uptimeMillis() == 0L ? 0 : -1)) + 213, (ViewConfiguration.getTouchSlop() >> 8) + 20, (ViewConfiguration.getKeyRepeatTimeout() >> 16) + 9).intern());
            this.f98518 = cipher;
            SecretKey secretKey = this.f98517;
            byte[] bArr = f98515;
            cipher.init(1, secretKey, new IvParameterSpec(bArr));
            Cipher cipher2 = Cipher.getInstance(m92869(false, "\u0005\uffe7\u0002\u0013\u0016\u0016\u001b \u0019\ufff3\ufff7\u0005￡\ufff5\ufff4\ufff5￡\u0002�\ufff5", 214 - (ViewConfiguration.getFadingEdgeLength() >> 16), 20 - (ViewConfiguration.getJumpTapTimeout() >> 16), (Process.getElapsedCpuTime() > 0L ? 1 : (Process.getElapsedCpuTime() == 0L ? 0 : -1)) + 8).intern());
            this.f98519 = cipher2;
            cipher2.init(2, this.f98517, new IvParameterSpec(bArr));
            f98513 = (f98514 + 125) % 128;
        } catch (GeneralSecurityException e3) {
            throw new RuntimeException(m92869(true, "\u0016\u000e\u0005\uffc0\u0004\t\f\u0001\u0016\u000e￩ￒ\uffc0\u0014\u000e\u0005\r\u000e\u000f\u0012\t", (SystemClock.currentThreadTimeMillis() > (-1L) ? 1 : (SystemClock.currentThreadTimeMillis() == (-1L) ? 0 : -1)) + 231, 20 - ImageFormat.getBitsPerPixel(0), TextUtils.indexOf("", "", 0, 0) + 11).intern(), e3);
        }
    }

    /* JADX INFO: renamed from: ﻛ */
    private static String m92869(boolean z2, String str, int i3, int i4, int i5) {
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
                    cArr2[i7] = (char) (cArr2[i7] - f98512);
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

    /* JADX INFO: renamed from: ｋ */
    static void m92870() {
        f98516 = new int[]{-1351787279, 41887111, 180349504, 159267120, 1471198607, -1769599491, 202387312, 446676806, -1464034284, -965603775, 969350929, -752142583, -153569140, -1529928797, -1016601886, -1409870187, -748880605, -729246461};
        f98512 = 136;
    }

    /* JADX INFO: renamed from: ﾇ */
    private static String m92871(int[] iArr, int i3) {
        String str;
        synchronized (C13104e.f98024) {
            try {
                char[] cArr = new char[4];
                char[] cArr2 = new char[iArr.length << 1];
                int[] iArr2 = (int[]) f98516.clone();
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
    public final synchronized String m92872(String str) throws e {
        f98514 = (f98513 + 101) % 128;
        if (TextUtils.isEmpty(str)) {
            f98513 = (f98514 + 5) % 128;
            return null;
        }
        try {
            try {
                String str2 = new String(this.f98519.doFinal(C13210hy.m92860(str)), m92871(new int[]{-2138994512, -993482758, -306235558, -1533197395}, (ViewConfiguration.getKeyRepeatDelay() >> 16) + 5).intern());
                if (str2.indexOf(m92871(new int[]{-2016239179, 79776694, -1733590989, -1568063081, 737274536, 1578390170, -1502126541, 256505651, -1331759483, 867736274, 1308949227, 2147256202, -1859054795, 1706674368, -1255479495, 193295828, -1496174147, 334261703, -1342923182, -1773418210}, 40 - (ViewConfiguration.getScrollBarSize() >> 8)).intern()) != 0) {
                    StringBuilder sb = new StringBuilder();
                    sb.append(m92871(new int[]{-1200821890, 1046320566, -1321876143, 1701334313, -372769516, 1167903852, -605276443, 45017607, 1785311666, -1622444183, -2059352312, -342934937, 605448195, 1108337239, -980279549, -64632355, 1378356431, 1103571703, -266441902, -188273413}, 39 - Color.argb(0, 0, 0, 0)).intern());
                    sb.append(str);
                    throw new e(sb.toString());
                }
                String strSubstring = str2.substring(m92871(new int[]{-2016239179, 79776694, -1733590989, -1568063081, 737274536, 1578390170, -1502126541, 256505651, -1331759483, 867736274, 1308949227, 2147256202, -1859054795, 1706674368, -1255479495, 193295828, -1496174147, 334261703, -1342923182, -1773418210}, (-16777176) - Color.rgb(0, 0, 0)).intern().length(), str2.length());
                int i3 = f98513 + 11;
                f98514 = i3 % 128;
                if (i3 % 2 == 0) {
                    return strSubstring;
                }
                throw null;
            } catch (C13213ia e3) {
                m92868();
                StringBuilder sb2 = new StringBuilder();
                sb2.append(e3.getMessage());
                sb2.append(m92871(new int[]{-1764736294, 678914055}, 1 - (ViewConfiguration.getScrollDefaultDelay() >> 16)).intern());
                sb2.append(str);
                throw new e(sb2.toString());
            } catch (UnsupportedEncodingException e4) {
                throw new RuntimeException(m92869(false, "\u0010\ufffb\u0006\u0003\ufffeﾺ\uffff\b\u0010\u0003\f\t\b\u0007\uffff\b\u000e￣\b", (AudioTrack.getMaxVolume() > 0.0f ? 1 : (AudioTrack.getMaxVolume() == 0.0f ? 0 : -1)) + 237, 19 - (ViewConfiguration.getLongPressTimeout() >> 16), 18 - (ViewConfiguration.getZoomControlsTimeout() > 0L ? 1 : (ViewConfiguration.getZoomControlsTimeout() == 0L ? 0 : -1))).intern(), e4);
            }
        } catch (BadPaddingException e5) {
            m92868();
            StringBuilder sb3 = new StringBuilder();
            sb3.append(e5.getMessage());
            sb3.append(m92871(new int[]{-1764736294, 678914055}, (ViewConfiguration.getScrollBarFadeDuration() >> 16) + 1).intern());
            sb3.append(str);
            throw new e(sb3.toString());
        } catch (IllegalBlockSizeException e6) {
            m92868();
            StringBuilder sb4 = new StringBuilder();
            sb4.append(e6.getMessage());
            sb4.append(m92871(new int[]{-1764736294, 678914055}, (-16777215) - Color.rgb(0, 0, 0)).intern());
            sb4.append(str);
            throw new e(sb4.toString());
        }
    }

    /* JADX INFO: renamed from: ﾇ */
    public final synchronized String m92873(String str) {
        f98514 = (f98513 + 125) % 128;
        if (TextUtils.isEmpty(str)) {
            int i3 = f98513 + BuildConfig.API_LEVEL;
            f98514 = i3 % 128;
            if (i3 % 2 == 0) {
                return str;
            }
            throw null;
        }
        try {
            try {
                Cipher cipher = this.f98518;
                StringBuilder sb = new StringBuilder();
                sb.append(m92871(new int[]{-2016239179, 79776694, -1733590989, -1568063081, 737274536, 1578390170, -1502126541, 256505651, -1331759483, 867736274, 1308949227, 2147256202, -1859054795, 1706674368, -1255479495, 193295828, -1496174147, 334261703, -1342923182, -1773418210}, (SystemClock.uptimeMillis() > 0L ? 1 : (SystemClock.uptimeMillis() == 0L ? 0 : -1)) + 39).intern());
                sb.append(str);
                return C13210hy.m92863(cipher.doFinal(sb.toString().getBytes(m92871(new int[]{-2138994512, -993482758, -306235558, -1533197395}, (AudioTrack.getMinVolume() > 0.0f ? 1 : (AudioTrack.getMinVolume() == 0.0f ? 0 : -1)) + 5).intern())));
            } catch (GeneralSecurityException e3) {
                m92868();
                throw new RuntimeException(m92869(false, "\u0010\ufffb\u0006\u0003\ufffeﾺ\uffff\b\u0010\u0003\f\t\b\u0007\uffff\b\u000e￣\b", 239 - (AudioTrack.getMaxVolume() > 0.0f ? 1 : (AudioTrack.getMaxVolume() == 0.0f ? 0 : -1)), 18 - TextUtils.lastIndexOf("", '0'), (ViewConfiguration.getMinimumFlingVelocity() >> 16) + 17).intern(), e3);
            }
        } catch (UnsupportedEncodingException e4) {
            m92868();
            throw new RuntimeException(m92869(false, "\u0010\ufffb\u0006\u0003\ufffeﾺ\uffff\b\u0010\u0003\f\t\b\u0007\uffff\b\u000e￣\b", (ViewConfiguration.getGlobalActionKeyTimeout() > 0L ? 1 : (ViewConfiguration.getGlobalActionKeyTimeout() == 0L ? 0 : -1)) + 237, ExpandableListView.getPackedPositionGroup(0L) + 19, 18 - (SystemClock.currentThreadTimeMillis() > (-1L) ? 1 : (SystemClock.currentThreadTimeMillis() == (-1L) ? 0 : -1))).intern(), e4);
        }
        throw th;
    }
}
