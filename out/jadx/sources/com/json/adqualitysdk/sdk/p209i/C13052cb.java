package com.json.adqualitysdk.sdk.p209i;

import android.graphics.Color;
import android.graphics.ImageFormat;
import android.media.AudioTrack;
import android.os.Process;
import android.os.SystemClock;
import android.text.AndroidCharacter;
import android.text.TextUtils;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.widget.ExpandableListView;
import com.applovin.exoplayer2.common.base.Ascii;
import com.google.api.Service;
import com.google.protobuf.DescriptorProtos;
import com.json.C13832nb;
import com.json.InterfaceC13347c3;
import com.json.mediationsdk.utils.IronSourceConstants;
import io.appmetrica.analytics.BuildConfig;
import io.appmetrica.analytics.impl.C24020c9;
import java.io.UnsupportedEncodingException;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import org.json.JSONObject;
import tv.superawesome.lib.samodelspace.saad.SAAd;
import tv.superawesome.lib.samodelspace.saad.SACreative;
import tv.superawesome.lib.samodelspace.saad.SACreativeFormat;
import tv.superawesome.lib.samodelspace.saad.SADetails;
import tv.superawesome.lib.samodelspace.saad.SAMedia;
import tv.superawesome.lib.samodelspace.saad.SAResponse;
import tv.superawesome.lib.samodelspace.vastad.SAVASTAd;
import tv.superawesome.lib.samodelspace.vastad.SAVASTMedia;
import tv.superawesome.lib.sawebplayer.SAWebPlayer;
import tv.superawesome.lib.sawebplayer.SAWebView;
import tv.superawesome.sdk.publisher.AwesomeAds;
import tv.superawesome.sdk.publisher.SABannerAd;
import tv.superawesome.sdk.publisher.SAEvent;
import tv.superawesome.sdk.publisher.SAInterface;
import tv.superawesome.sdk.publisher.SAInterstitialAd;
import tv.superawesome.sdk.publisher.SAVersion;
import tv.superawesome.sdk.publisher.SAVideoActivity;
import tv.superawesome.sdk.publisher.SAVideoAd;
import tv.superawesome.sdk.publisher.SAVideoClick;
import tv.superawesome.sdk.publisher.managed.AdViewJavaScriptBridge;
import tv.superawesome.sdk.publisher.managed.SACustomWebView;
import tv.superawesome.sdk.publisher.managed.SAManagedAdActivity;
import tv.superawesome.sdk.publisher.managed.SAManagedAdView;
import tv.superawesome.sdk.publisher.video.AdVideoPlayerControllerView;
import tv.superawesome.sdk.publisher.videoPlayer.IVideoPlayer;
import tv.superawesome.sdk.publisher.videoPlayer.IVideoPlayerController;
import tv.superawesome.sdk.publisher.videoPlayer.IVideoPlayerControllerView;
import tv.superawesome.sdk.publisher.videoPlayer.VideoPlayerActivity;
import tv.superawesome.sdk.publisher.videoPlayer.VideoPlayerController;

/* JADX INFO: renamed from: com.ironsource.adqualitysdk.sdk.i.cb */
/* JADX INFO: loaded from: classes10.dex */
public final class C13052cb extends AbstractC13025bb {

    /* JADX INFO: renamed from: ﻐ */
    private static int f97376 = 0;

    /* JADX INFO: renamed from: ﻛ */
    private static int f97377 = 168;

    /* JADX INFO: renamed from: ｋ */
    private static char[] f97378 = {'2', 'i', 'n', 'q', 'l', 'n', '\\', 'Z', 'k', 'R', 'F', 136, 135, 139, 'x', 'z', 139, 133, 135, 128, 'l', 'k', 171, 175, 161, 179, 157, 174, 161, 172, 177, 175, 'j', 178, 176, 160, '}', 168, 157, 165, 176, 165, 176, 175, 174, 161, 176, 170, 133, '}', 143, 'j', 174, 161, 164, 175, 165, 168, 158, 177, 172, 'j', 167, 160, 175, 'j', 161, 169, ')', 'J', 'K', '_', 'f', 'd', 'j', 'X', 'R', 'k', 'n', 'o', 'o', 'n', 'v', 'W', 179, 168, 167, 175, 182, 184, 180, 166, 152, 168, 175, '9', 'k', 'h', 'l', 'm', 'p', 's', 'q', 'n', 'Y', 'Z', 'k', 'o', 'm', 'f', '^', '_', 'j', 'd', 'f', '_', 'O', '`', 'n', 'g', '_', '$', 'O', '_', 'f', 'd', 'j', '_', '^', 'f', 'm', 'o', 'k', 'Z', 'Y', 'n', 'q', 's', 'p', 'm', 'l', 'h', 'k', 'd', '_', 'g', 'n', 'a', 'Z', 'n', 's', 'l', 'i', 'i', 'k', 292, 312, 288, 299, 271, 302, 292, 291, 296, 277, 264, 305, 292, 299, 299, 302, 305, 307, 301, 302, 258, 305, C13832nb.f102278T, 'v', 'z', 129, '^', '[', 'v', 'z', '_', 'X', 'x', '}', 128, '{', '}', '{', 'x', 'z', 'y', 129, 131, '_', 'a', 132, 133, 133, '}', '~', '~', '}', 'z', 'a', 'h', 'z', '~', '|', 'u', 'm', 'n', 'y', 's', 'u', 'n', 'Q', '_', 'z', '~', '|', 'u', 'm', 'n', 'y', 's', 'u', '~', 'a', '_', 'z', 'u', '|', '}', '^', 192, 196, 197, 200, 203, 201, 198, 177, 178, 195, 199, 197, 190, 182, 183, 194, 188, 190, 183, 188, 137, 266, 241, 241, 241, 241, 259, 261, 259, 262, 262, 246, 230, 233, 261, 277, 269, 270, 270, 190, 176, 198, 200, 205, 204, 206, 156, 154, 172, 208, 190, 194, 175, 187, 141, 275, 273, 273, 276, 283, 278, 258, 256, 270, 269, 270, 277, 258, 259, 282, 276, 277, 274, 259, 258, 275, 275, 253, 264, 278, 271, 263, 261, 250, 'f', 195, 188, 180, 177, 184, 179, 161, 159, ')', 'J', 'L', '^', 'c', 'Y', '^', 'f', 'm', 'o', 'k', '-', 'O', 'N', '^', 'i', 'j', 'h', ']', 'T', 'W', 'N', 224, 241, 206, 206, 'd', 199, 206, 210, 211, 209, 192, 174, 166, 190, 133, 256, 249, 257, 240, 216, 224, 249, 256, 253, 261, 262, 240, 235, 259, 261, 'u', 233, 235, 234, 223, 207, 204, '%', 'T', 'e', '\\', 'c', 'u', 's', 'x', 'q', '[', ':', 'q', 'i', 'm', ']', 'C', 'J', '9', 'k', 'i', 'i', 'l', 's', 'n', 'Z', '_', 'k', 'i', 'n', 'g', 'Q', '[', 'l', 'l'};

    /* JADX INFO: renamed from: ﾒ */
    private static int f97379 = 1;

    public C13052cb(String str) {
        super(str);
    }

    /* JADX INFO: renamed from: ﮐ */
    private static SAInterface m91910() {
        f97376 = (f97379 + 51) % 128;
        SAInterface listener = SAVideoAd.getListener();
        int i3 = f97376 + BuildConfig.API_LEVEL;
        f97379 = i3 % 128;
        if (i3 % 2 != 0) {
            return listener;
        }
        throw null;
    }

    /* JADX INFO: renamed from: ﱡ */
    static /* synthetic */ SAInterface m91911() {
        f97379 = (f97376 + 71) % 128;
        SAInterface sAInterfaceM91910 = m91910();
        f97376 = (f97379 + 61) % 128;
        return sAInterfaceM91910;
    }

    /* JADX INFO: renamed from: ﻛ */
    private static String m91912(boolean z2, String str, int i3, int i4, int i5) {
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
                    cArr2[i7] = (char) (cArr2[i7] - f97377);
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

    /* JADX INFO: renamed from: ﻛ */
    private static JSONObject m91913(SAAd sAAd) {
        int i3 = f97376 + 57;
        f97379 = i3 % 128;
        if (i3 % 2 == 0) {
            sAAd.writeToJson();
            throw null;
        }
        JSONObject jSONObjectWriteToJson = sAAd.writeToJson();
        f97379 = (f97376 + 65) % 128;
        return jSONObjectWriteToJson;
    }

    /* JADX INFO: renamed from: ﻛ */
    private static void m91914(SABannerAd sABannerAd, SAInterface sAInterface) {
        int i3 = f97379 + 63;
        f97376 = i3 % 128;
        int i4 = i3 % 2;
        sABannerAd.setListener(sAInterface);
        if (i4 != 0) {
            int i5 = 33 / 0;
        }
    }

    /* JADX INFO: renamed from: ｋ */
    static /* synthetic */ void m91915(SABannerAd sABannerAd, SAInterface sAInterface) {
        f97379 = (f97376 + 85) % 128;
        m91914(sABannerAd, sAInterface);
        int i3 = f97376 + 13;
        f97379 = i3 % 128;
        if (i3 % 2 == 0) {
            throw null;
        }
    }

    /* JADX INFO: renamed from: ﾇ */
    static /* synthetic */ JSONObject m91916(SAAd sAAd) {
        f97379 = (f97376 + 17) % 128;
        JSONObject jSONObjectM91913 = m91913(sAAd);
        int i3 = f97376 + 3;
        f97379 = i3 % 128;
        if (i3 % 2 != 0) {
            return jSONObjectM91913;
        }
        throw null;
    }

    /* JADX INFO: renamed from: ﾒ */
    private static String m91917(String str, boolean z2, int[] iArr) throws UnsupportedEncodingException {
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
                System.arraycopy(f97378, i3, cArr, 0, i4);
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

    @Override // com.json.adqualitysdk.sdk.p209i.AbstractC13025bb
    /* JADX INFO: renamed from: ﻐ */
    final Map<String, AbstractC13025bb.a> mo91186() {
        HashMap map = new HashMap();
        map.put(m91912(true, "\u0000\u000f\u0004\r\ufff2\uffff￼\t\n\u000e￥\n\uffef", TextUtils.indexOf("", "") + 269, (Process.getElapsedCpuTime() > 0L ? 1 : (Process.getElapsedCpuTime() == 0L ? 0 : -1)) + 12, 7 - (ExpandableListView.getPackedPositionForGroup(0) > 0L ? 1 : (ExpandableListView.getPackedPositionForGroup(0) == 0L ? 0 : -1))).intern(), new AbstractC13025bb.a() { // from class: com.ironsource.adqualitysdk.sdk.i.cb.2
            @Override // com.json.adqualitysdk.sdk.p209i.AbstractC13025bb.a
            /* JADX INFO: renamed from: ﾇ */
            public final Object mo91217(List<Object> list, InterfaceC13058ch interfaceC13058ch) {
                return C13052cb.m91916((SAAd) list.get(0));
            }
        });
        map.put(m91912(true, "\u0004\uffe7\uffffￜ\n\u0000\uffff\u0004\ufff1\u000f\u0000\u0002\r\u0000\t\u0000\u000f\u000e", 269 - TextUtils.indexOf("", "", 0), 18 - (ViewConfiguration.getScrollBarSize() >> 8), (Process.getElapsedCpuTime() > 0L ? 1 : (Process.getElapsedCpuTime() == 0L ? 0 : -1)) + 11).intern(), new AbstractC13025bb.a() { // from class: com.ironsource.adqualitysdk.sdk.i.cb.4
            @Override // com.json.adqualitysdk.sdk.p209i.AbstractC13025bb.a
            /* JADX INFO: renamed from: ﾇ */
            public final Object mo91217(List<Object> list, InterfaceC13058ch interfaceC13058ch) {
                return C13052cb.m91911();
            }
        });
        map.put(m91917("\u0000\u0001\u0001\u0001\u0001\u0001\u0000\u0001\u0000\u0001\u0001\u0000\u0001\u0001\u0000\u0001\u0000", true, new int[]{408, 17, 0, 0}).intern(), new AbstractC13025bb.a() { // from class: com.ironsource.adqualitysdk.sdk.i.cb.3
            @Override // com.json.adqualitysdk.sdk.p209i.AbstractC13025bb.a
            /* JADX INFO: renamed from: ﾇ */
            public final Object mo91217(List<Object> list, InterfaceC13058ch interfaceC13058ch) {
                C13052cb.m91915((SABannerAd) list.get(0), (SAInterface) list.get(1));
                return null;
            }
        });
        int i3 = f97376 + 97;
        f97379 = i3 % 128;
        if (i3 % 2 != 0) {
            return map;
        }
        throw null;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:121:0x050f  */
    @Override // com.json.adqualitysdk.sdk.p209i.AbstractC13025bb
    /* JADX INFO: renamed from: ﾇ */
    final Class mo91187(String str) {
        int iHashCode = str.hashCode();
        byte b3 = Ascii.f52482FF;
        switch (iHashCode) {
            case -1959951430:
                if (!str.equals(m91912(false, "\uffff\t￪\u0006\ufffb\u0013\uffff\f\uffdd\t\b\u000e\f\t\u0006\u0006\uffff\f\ufff0\u0003\uffff\u0011ￛ\ufffe\ufff0\u0003\ufffe", 270 - View.MeasureSpec.getMode(0), Color.rgb(0, 0, 0) + 16777243, TextUtils.getCapsMode("", 0, 0) + 22).intern())) {
                    b3 = -1;
                } else {
                    b3 = Ascii.DLE;
                }
                break;
            case -1855458488:
                if (!str.equals(m91917("\u0001\u0001\u0001\u0001\u0001\u0000\u0001\u0000\u0001\u0000\u0000\u0001\u0001\u0000\u0001\u0000\u0000\u0001\u0001\u0000\u0001\u0001\u0000\u0001\u0000\u0000\u0001\u0001\u0000\u0001\u0001\u0001\u0001\u0001", false, new int[]{121, 34, 0, 0}).intern())) {
                    b3 = -1;
                } else {
                    b3 = 10;
                }
                break;
            case -1788589794:
                if (!str.equals(m91912(true, "\r\u0006\u000f\u0000\ufff0\ufffe\u0013\ufffe\uffe7\u0014\u0002\u0006\ufff3\u0001\uffde\u0002\u0004\u0001\u0006\u000f\uffdf\u0011", 268 - (ViewConfiguration.getGlobalActionKeyTimeout() > 0L ? 1 : (ViewConfiguration.getGlobalActionKeyTimeout() == 0L ? 0 : -1)), 22 - (ViewConfiguration.getMinimumFlingVelocity() >> 16), ExpandableListView.getPackedPositionType(0L) + 15).intern())) {
                    b3 = -1;
                } else {
                    f97376 = (f97379 + 89) % 128;
                }
                break;
            case -1718372116:
                if (!str.equals(m91917("\u0000\u0000\u0001\u0001\u0001\u0000\u0000", true, new int[]{401, 7, 0, 0}).intern())) {
                    b3 = -1;
                } else {
                    b3 = 35;
                }
                break;
            case -1711491530:
                if (!str.equals(m91917("\u0000\u0001\u0001\u0000\u0000\u0000\u0000", false, new int[]{384, 7, 133, 4}).intern())) {
                    b3 = -1;
                } else {
                    f97379 = (f97376 + 113) % 128;
                    b3 = Ascii.f52492US;
                }
                break;
            case -1305374924:
                if (!str.equals(m91912(false, "\u0001\u0012\u0007\u0014\u0007\u0012\u0017\u0012\u0014ￌ\u0011\u0013\u000e\u0003\u0010\uffff\u0015\u0003\u0011\r\u000b\u0003ￌ\u0011\u0002\tￌ\u000e\u0013\u0000\n\u0007\u0011\u0006\u0003\u0010ￌ\u000b\uffff\f\uffff\u0005\u0003\u0002ￌ\ufff1\uffdf￫\uffff\f\uffff\u0005\u0003\u0002\uffdf\u0002\uffdf", KeyEvent.getDeadChar(0, 0) + 266, 57 - (ViewConfiguration.getMaximumFlingVelocity() >> 16), ExpandableListView.getPackedPositionChild(0L) + 8).intern())) {
                    b3 = -1;
                } else {
                    b3 = 19;
                }
                break;
            case -1292741795:
                if (!str.equals(m91912(false, "\u0016\u0005\ufff3\b\ufff3\u0005\u0006\ufff3", View.resolveSize(0, 0) + 246, View.combineMeasuredStates(0, 0) + 8, (ViewConfiguration.getGlobalActionKeyTimeout() > 0L ? 1 : (ViewConfiguration.getGlobalActionKeyTimeout() == 0L ? 0 : -1))).intern())) {
                    b3 = -1;
                } else {
                    b3 = Ascii.f52481EM;
                }
                break;
            case -1246480821:
                if (!str.equals(m91912(true, "\u0002\r￼ￚ\u000b\ufffe\u0012\ufffa\u0005￩\b\ufffe�\u0002\uffef\u0012\r\u0002\u000f", (ViewConfiguration.getZoomControlsTimeout() > 0L ? 1 : (ViewConfiguration.getZoomControlsTimeout() == 0L ? 0 : -1)) + 270, View.MeasureSpec.getMode(0) + 19, AndroidCharacter.getMirror('0') - '!').intern())) {
                    b3 = -1;
                } else {
                    b3 = Ascii.f52480CR;
                }
                break;
            case -983382056:
                if (!str.equals(m91917("\u0001\u0001\u0000\u0001\u0001\u0000\u0000\u0001\u0000\u0001\u0001\u0000\u0000\u0001\u0000\u0001\u0000\u0001\u0001\u0001\u0000", true, new int[]{238, 21, 88, 20}).intern())) {
                    b3 = -1;
                } else {
                    f97379 = (f97376 + 31) % 128;
                    b3 = Ascii.f52489SI;
                }
                break;
            case -926853969:
                if (!str.equals(m91912(true, "\uffef\uffde\ufff0\u0002\u0010\u000b\f\r\u0010\u0002", (ViewConfiguration.getKeyRepeatTimeout() >> 16) + 267, 10 - TextUtils.indexOf("", "", 0), 3 - View.MeasureSpec.getMode(0)).intern())) {
                    b3 = -1;
                } else {
                    b3 = 32;
                }
                break;
            case -877887884:
                if (!str.equals(m91917("\u0000\u0001\u0001\u0000\u0001\u0001\u0000\u0000\u0001\u0000\u0001\u0001\u0000\u0000\u0001\u0000\u0001\u0000\u0001\u0001\u0001\u0001\u0000\u0000\u0000\u0001", true, new int[]{95, 26, 0, 22}).intern())) {
                    b3 = -1;
                } else {
                    b3 = 9;
                }
                break;
            case -844831949:
                if (!str.equals(m91917("\u0000\u0000\u0001\u0000\u0001\u0000\u0000\u0001\u0001\u0001\u0001\u0001", false, new int[]{83, 12, 73, 8}).intern())) {
                    b3 = -1;
                } else {
                    b3 = 8;
                }
                break;
            case -499959157:
                if (!str.equals(m91912(true, "\u0001\u0006\u0012\u0005\u0014\u000e￩￡\ufff3\u0005\u0003", 264 - Color.alpha(0), View.resolveSizeAndState(0, 0, 0) + 11, 9 - (ViewConfiguration.getScrollDefaultDelay() >> 16)).intern())) {
                    b3 = -1;
                } else {
                    b3 = 33;
                }
                break;
            case -279114759:
                if (!str.equals(m91917("\u0001\u0000\u0001\u0001\u0000\u0001\u0001\u0001\u0001\u0001\u0000\u0000\u0000\u0000\u0000\u0000\u0001\u0001\u0001\u0001\u0000\u0001\u0000\u0000\u0001\u0001\u0001\u0001\u0001\u0001\u0001\u0000\u0001\u0001\u0000\u0000\u0001\u0000\u0001\u0000\u0001\u0001\u0001\u0000\u0000\u0001\u0000\u0000\u0001\u0000\u0001\u0000\u0001\u0001\u0001\u0000\u0000\u0001\u0001\u0001\u0000", true, new int[]{177, 61, 15, 24}).intern())) {
                    b3 = -1;
                } else {
                    b3 = Ascii.f52490SO;
                }
                break;
            case -258874416:
                if (!str.equals(m91912(true, "\u000f￼\uffe7\ufff9\n\uffe7\u0015\u000b\n", 258 - TextUtils.indexOf("", "", 0), View.resolveSizeAndState(0, 0, 0) + 9, (ViewConfiguration.getDoubleTapTimeout() >> 16) + 4).intern())) {
                    b3 = -1;
                } else {
                    f97376 = (f97379 + 21) % 128;
                    b3 = 3;
                }
                break;
            case 2537233:
                if (!str.equals(m91917((String) null, true, new int[]{354, 4, 141, 1}).intern())) {
                    b3 = -1;
                } else {
                    b3 = Ascii.ESC;
                }
                break;
            case 102107741:
                if (!str.equals(m91912(false, "\u0006\ufffe\t\uffde\u0001\ufff0\uffde￦\u000b\u0011\u0002\u000f\u0010\u0011\u0006\u0011", 267 - (ViewConfiguration.getScrollBarFadeDuration() >> 16), 15 - TextUtils.lastIndexOf("", '0', 0), 4 - TextUtils.indexOf((CharSequence) "", '0', 0, 0)).intern())) {
                    b3 = -1;
                } else {
                    f97379 = (f97376 + InterfaceC13347c3.d.b.f99516g) % 128;
                }
                break;
            case 347965699:
                if (!str.equals(m91912(true, "\u0005\u0005\b\u000b\r\u0007\bￜ\u000b\ufffe\u0012\ufffa\u0005￩\b\ufffe�\u0002\uffef￢\u000b\ufffe\u0007\ufffe\r\f\u0002￥\u000b\ufffe", AndroidCharacter.getMirror('0') + 223, 30 - TextUtils.indexOf("", "", 0), 20 - (ViewConfiguration.getDoubleTapTimeout() >> 16)).intern())) {
                    b3 = -1;
                }
                break;
            case 511814123:
                if (!str.equals(m91917("\u0000\u0000\u0000\u0001\u0000\u0001\u0000\u0000\u0000", true, new int[]{323, 9, 85, 0}).intern())) {
                    b3 = -1;
                } else {
                    b3 = Ascii.ETB;
                }
                break;
            case 562364207:
                if (!str.equals(m91917((String) null, true, new int[]{155, 22, 191, 11}).intern())) {
                    b3 = -1;
                } else {
                    b3 = Ascii.f52493VT;
                }
                break;
            case 690451442:
                if (!str.equals(m91917("\u0000\u0001\u0001\u0001\u0001\u0001\u0000\u0001\u0001\u0000\u0001\u0001\u0001\u0000\u0000\u0000\u0001\u0001\u0001\u0000\u0000\u0001\u0001\u0001\u0001\u0000\u0000\u0001\u0000\u0001", true, new int[]{293, 30, 168, 0}).intern())) {
                    b3 = -1;
                } else {
                    b3 = Ascii.SYN;
                }
                break;
            case 816054202:
                if (!str.equals(m91917((String) null, true, new int[]{278, 15, 89, 10}).intern())) {
                    b3 = -1;
                } else {
                    int i3 = f97376 + 13;
                    f97379 = i3 % 128;
                    b3 = i3 % 2 != 0 ? Ascii.DC4 : (byte) 4;
                }
                break;
            case 846064660:
                if (!str.equals(m91912(true, "\u0002\u0015\u0006￥￢\ufff4\u0014\r\n", 264 - (ViewConfiguration.getGlobalActionKeyTimeout() > 0L ? 1 : (ViewConfiguration.getGlobalActionKeyTimeout() == 0L ? 0 : -1)), 9 - (ViewConfiguration.getWindowTouchSlop() >> 8), (Process.myTid() >> 22) + 6).intern())) {
                    b3 = -1;
                } else {
                    f97379 = (f97376 + InterfaceC13347c3.d.b.f99516g) % 128;
                    b3 = Ascii.f52488RS;
                }
                break;
            case 912139882:
                if (!str.equals(m91917("\u0000\u0001\u0000\u0000\u0000\u0001\u0001\u0000\u0001\u0001\u0000", true, new int[]{343, 11, 4, 3}).intern())) {
                    b3 = -1;
                } else {
                    b3 = Ascii.SUB;
                }
                break;
            case 947295484:
                if (!str.equals(m91917("\u0001\u0000\u0001\u0001\u0001\u0001\u0000\u0000\u0000\u0001\u0001\u0001\u0001\u0001\u0001", false, new int[]{68, 15, 0, 0}).intern())) {
                    b3 = -1;
                } else {
                    b3 = 6;
                }
                break;
            case 1067523235:
                if (!str.equals(m91917("\u0001\u0001\u0000\u0001\u0001\u0001\u0001\u0000\u0000\u0001\u0001\u0000\u0000\u0000\u0000\u0001\u0001\u0001\u0001", true, new int[]{259, 19, 159, 14}).intern())) {
                    b3 = -1;
                } else {
                    b3 = Ascii.DC2;
                }
                break;
            case 1179812605:
                if (!str.equals(m91917((String) null, true, new int[]{22, 46, 60, 13}).intern())) {
                    b3 = -1;
                } else {
                    b3 = 5;
                }
                break;
            case 1233891357:
                if (!str.equals(m91917("\u0001\u0000\u0001\u0001\u0001\u0001\u0000\u0000\u0000\u0001", false, new int[]{358, 10, 100, 6}).intern())) {
                    b3 = -1;
                } else {
                    b3 = Ascii.f52483FS;
                }
                break;
            case 1635726011:
                if (!str.equals(m91917("\u0000\u0000\u0000\u0001\u0001\u0000\u0000\u0001\u0001\u0001\u0001\u0000", true, new int[]{10, 12, 33, 0}).intern())) {
                    b3 = -1;
                } else {
                    b3 = 2;
                }
                break;
            case 1852615901:
                if (!str.equals(m91917("\u0001\u0000\u0001\u0001\u0001\u0001\u0001\u0000\u0001\u0001", true, new int[]{391, 10, 10, 2}).intern())) {
                    b3 = -1;
                } else {
                    b3 = 34;
                }
                break;
            case 1864912441:
                if (!str.equals(m91912(true, "\n\u0004\u0011\u0004\ufff0￤\ufff6\u001a\b\f\ufff9\u0007￤\u0007\b", TextUtils.getTrimmedLength("") + 261, (KeyEvent.getMaxKeyCode() >> 16) + 15, ExpandableListView.getPackedPositionGroup(0L) + 7).intern())) {
                    b3 = -1;
                } else {
                    f97376 = (f97379 + 99) % 128;
                    b3 = 17;
                }
                break;
            case 1888267954:
                if (!str.equals(m91912(false, "\u0012ￊ\u000f\u0011\f\u0001\u000e�\u0013\u0001\u000f\u000b\t\u0001ￊ\u000f\u0000\u0007ￊ\f\u0011\ufffe\b\u0005\u000f\u0004\u0001ￊ\uffef\uffdd\ufff2\u0005\u0000\u0001\u000b\uffdd\uffff\u0010\u0005\u0012\u0005\u0010\u0015\u0010", (ViewConfiguration.getMaximumFlingVelocity() >> 16) + 268, 45 - (ViewConfiguration.getGlobalActionKeyTimeout() > 0L ? 1 : (ViewConfiguration.getGlobalActionKeyTimeout() == 0L ? 0 : -1)), 44 - (SystemClock.uptimeMillis() > 0L ? 1 : (SystemClock.uptimeMillis() == 0L ? 0 : -1))).intern())) {
                    b3 = -1;
                } else {
                    int i4 = f97376 + 5;
                    f97379 = i4 % 128;
                    b3 = i4 % 2 != 0 ? (byte) 7 : Ascii.NAK;
                }
                break;
            case 1968274797:
                if (!str.equals(m91917("\u0001\u0000\u0000\u0000\u0000\u0000\u0000\u0000\u0001\u0001", true, new int[]{0, 10, 0, 7}).intern())) {
                    b3 = -1;
                } else {
                    b3 = 0;
                }
                break;
            case 1976248583:
                if (!str.equals(m91912(false, "\u000e\u000f\u0000\t\u0000\r￤\ufff1\u0004\uffff\u0000\n￫\u0007￼\u0014\u0000\r\uffe7\u0004", (Process.myTid() >> 22) + 269, TextUtils.getCapsMode("", 0, 0) + 20, 5 - TextUtils.lastIndexOf("", '0', 0, 0)).intern())) {
                    b3 = -1;
                } else {
                    b3 = 1;
                }
                break;
            case 2044807796:
                if (!str.equals(m91917("\u0000\u0001\u0000\u0001\u0001\u0000\u0000\u0001\u0001\u0000\u0001\u0001\u0001\u0001\u0001\u0001", true, new int[]{368, 16, IronSourceConstants.REWARDED_VIDEO_DAILY_CAPPED, 7}).intern())) {
                    b3 = -1;
                } else {
                    f97379 = (f97376 + 85) % 128;
                    b3 = Ascii.f52484GS;
                }
                break;
            case 2057982119:
                if (!str.equals(m91917("\u0001\u0000\u0000\u0000\u0001\u0000\u0000\u0001\u0000\u0000\u0001", false, new int[]{332, 11, 0, 0}).intern())) {
                    b3 = -1;
                } else {
                    b3 = Ascii.CAN;
                }
                break;
            default:
                b3 = -1;
                break;
        }
        switch (b3) {
            case 0:
                return AwesomeAds.class;
            case 1:
                return IVideoPlayer.Listener.class;
            case 2:
                return SAVideoClick.class;
            case 3:
                return SAVideoAd.class;
            case 4:
            case 5:
                return SAInterstitialAd.class;
            case 6:
            case 7:
                return SAVideoActivity.class;
            case 8:
                return IVideoPlayer.class;
            case 9:
                return IVideoPlayerControllerView.class;
            case 10:
                return IVideoPlayerControllerView.Listener.class;
            case 11:
                return IVideoPlayerController.class;
            case 12:
                return IVideoPlayerController.Listener.class;
            case 13:
            case 14:
                return VideoPlayerActivity.class;
            case 15:
                return VideoPlayerController.class;
            case 16:
                return AdVideoPlayerControllerView.class;
            case 17:
                return SAManagedAdView.class;
            case 18:
            case 19:
                return SAManagedAdActivity.class;
            case 20:
                return SACustomWebView.class;
            case 21:
                return AdViewJavaScriptBridge.class;
            case 22:
                return AdViewJavaScriptBridge.Listener.class;
            case 23:
                return SAWebView.class;
            case 24:
                return SAWebPlayer.class;
            case 25:
                return SAVASTAd.class;
            case 26:
                return SAVASTMedia.class;
            case 27:
                return SAAd.class;
            case Service.MONITORING_FIELD_NUMBER /* 28 */:
                return SACreative.class;
            case 29:
                return SACreativeFormat.class;
            case 30:
                return SADetails.class;
            case DescriptorProtos.FileOptions.CC_ENABLE_ARENAS_FIELD_NUMBER /* 31 */:
                return SAMedia.class;
            case 32:
                return SAResponse.class;
            case 33:
                return SAInterface.class;
            case DescriptorProtos.MethodOptions.IDEMPOTENCY_LEVEL_FIELD_NUMBER /* 34 */:
                return SABannerAd.class;
            case C24020c9.f164483J /* 35 */:
                return SAEvent.class;
            default:
                return null;
        }
    }

    @Override // com.json.adqualitysdk.sdk.p209i.AbstractC13025bb
    /* JADX INFO: renamed from: ﾇ */
    public final String mo91188() {
        int i3 = f97379 + 89;
        f97376 = i3 % 128;
        try {
            if (i3 % 2 == 0) {
                return SAVersion.getSDKVersionNumber();
            }
            SAVersion.getSDKVersionNumber();
            throw null;
        } catch (Throwable unused) {
            return C13203hr.m92755().m92757().m92851(SAVersion.class, m91912(false, "\n\u000b\u0013\uffdd\fￚ\u000b\u0013ￓ\r\u000b\u0013", (AudioTrack.getMinVolume() > 0.0f ? 1 : (AudioTrack.getMinVolume() == 0.0f ? 0 : -1)) + 249, 11 - ImageFormat.getBitsPerPixel(0), (ViewConfiguration.getScrollBarFadeDuration() >> 16) + 9).intern());
        }
    }
}
