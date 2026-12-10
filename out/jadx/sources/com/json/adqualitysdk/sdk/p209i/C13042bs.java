package com.json.adqualitysdk.sdk.p209i;

import android.graphics.Color;
import android.graphics.ImageFormat;
import android.graphics.PointF;
import android.graphics.drawable.Drawable;
import android.text.AndroidCharacter;
import android.text.TextUtils;
import android.view.Gravity;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.widget.ExpandableListView;
import com.applovin.exoplayer2.common.base.Ascii;
import com.json.InterfaceC13347c3;
import com.p346my.target.ads.BaseInterstitialAd;
import com.p346my.target.ads.InterstitialAd;
import com.p346my.target.ads.MyTargetView;
import com.p346my.target.ads.Reward;
import com.p346my.target.ads.RewardedAd;
import com.p346my.target.common.BaseAd;
import com.p346my.target.common.CustomParams;
import com.p346my.target.common.MyTargetActivity;
import com.p346my.target.common.MyTargetConfig;
import com.p346my.target.common.MyTargetManager;
import com.p346my.target.common.MyTargetVersion;
import com.p346my.target.common.models.AudioData;
import com.p346my.target.common.models.ImageData;
import com.p346my.target.common.models.VideoData;
import java.io.UnsupportedEncodingException;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import okhttp3.internal.http2.Settings;
import okhttp3.internal.p420ws.WebSocketProtocol;

/* JADX INFO: renamed from: com.ironsource.adqualitysdk.sdk.i.bs */
/* JADX INFO: loaded from: classes12.dex */
public final class C13042bs extends AbstractC13025bb {

    /* JADX INFO: renamed from: ﮐ */
    private static int f97160 = 0;

    /* JADX INFO: renamed from: ﺙ */
    private static int f97162 = 1;

    /* JADX INFO: renamed from: ﻐ */
    private static boolean f97164 = true;

    /* JADX INFO: renamed from: ﻛ */
    private static int f97165 = 127;

    /* JADX INFO: renamed from: ｋ */
    private static boolean f97166 = true;

    /* JADX INFO: renamed from: ﾇ */
    private static char[] f97167 = {213, 196, 209, 210, 200, 206, 205, 204, 248, 211, 224, 241, 230, 228, 243, 237, 192, 226, 232, 245, 238, 236, 173, 227, 195, 244, 193, 242, 235, 246, 203, 194, 207, 239};

    /* JADX INFO: renamed from: ﾒ */
    private static long f97168 = 0;

    /* JADX INFO: renamed from: ﱟ */
    private static int f97161 = 0;

    /* JADX INFO: renamed from: ﻏ */
    private static char f97163 = 57353;

    public C13042bs(String str) {
        super(str);
    }

    /* JADX INFO: renamed from: ﻐ */
    private static String m91618(Reward reward) {
        int i3 = (f97160 + 27) % 128;
        f97162 = i3;
        String str = reward.type;
        int i4 = i3 + 9;
        f97160 = i4 % 128;
        if (i4 % 2 == 0) {
            return str;
        }
        throw null;
    }

    /* JADX INFO: renamed from: ﻛ */
    private static String m91619(String str, String str2, String str3, char c3, int i3) {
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
                        cArr6[i8] = (char) (((((long) (c5 ^ cArr2[i8])) ^ f97168) ^ ((long) f97161)) ^ ((long) f97163));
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

    /* JADX INFO: renamed from: ｋ */
    static /* synthetic */ String m91620(Reward reward) {
        f97160 = (f97162 + 3) % 128;
        String strM91618 = m91618(reward);
        int i3 = f97162 + 105;
        f97160 = i3 % 128;
        if (i3 % 2 == 0) {
            return strM91618;
        }
        throw null;
    }

    /* JADX INFO: renamed from: ﾒ */
    private static String m91621(String str, int[] iArr, int i3, String str2) throws UnsupportedEncodingException {
        Object bytes = str2;
        if (str2 != null) {
            bytes = str2.getBytes("ISO-8859-1");
        }
        byte[] bArr = (byte[]) bytes;
        Object charArray = str;
        if (str != null) {
            charArray = str.toCharArray();
        }
        char[] cArr = (char[]) charArray;
        synchronized (C13273o.f99039) {
            try {
                char[] cArr2 = f97167;
                int i4 = f97165;
                if (f97164) {
                    int length = bArr.length;
                    C13273o.f99038 = length;
                    char[] cArr3 = new char[length];
                    C13273o.f99037 = 0;
                    while (C13273o.f99037 < C13273o.f99038) {
                        int i5 = C13273o.f99037;
                        int i6 = C13273o.f99038 - 1;
                        int i7 = C13273o.f99037;
                        cArr3[i5] = (char) (cArr2[bArr[i6 - i7] + i3] - i4);
                        C13273o.f99037 = i7 + 1;
                    }
                    return new String(cArr3);
                }
                if (f97166) {
                    int length2 = cArr.length;
                    C13273o.f99038 = length2;
                    char[] cArr4 = new char[length2];
                    C13273o.f99037 = 0;
                    while (C13273o.f99037 < C13273o.f99038) {
                        int i8 = C13273o.f99037;
                        int i9 = C13273o.f99038 - 1;
                        int i10 = C13273o.f99037;
                        cArr4[i8] = (char) (cArr2[cArr[i9 - i10] - i3] - i4);
                        C13273o.f99037 = i10 + 1;
                    }
                    return new String(cArr4);
                }
                int length3 = iArr.length;
                C13273o.f99038 = length3;
                char[] cArr5 = new char[length3];
                C13273o.f99037 = 0;
                while (C13273o.f99037 < C13273o.f99038) {
                    int i11 = C13273o.f99037;
                    int i12 = C13273o.f99038 - 1;
                    int i13 = C13273o.f99037;
                    cArr5[i11] = (char) (cArr2[iArr[i12 - i13] - i3] - i4);
                    C13273o.f99037 = i13 + 1;
                }
                return new String(cArr5);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // com.json.adqualitysdk.sdk.p209i.AbstractC13025bb
    /* JADX INFO: renamed from: ﻐ */
    final Map<String, AbstractC13025bb.a> mo91186() {
        HashMap map = new HashMap();
        map.put(m91621(null, null, 127 - View.combineMeasuredStates(0, 0), "\u008e¢\u0089\u008a\u0098\u008c\u008b\u009e\u008e\u0083\u008f\u008e\u008d").intern(), new AbstractC13025bb.a() { // from class: com.ironsource.adqualitysdk.sdk.i.bs.5
            @Override // com.json.adqualitysdk.sdk.p209i.AbstractC13025bb.a
            /* JADX INFO: renamed from: ﾇ */
            public final Object mo91217(List<Object> list, InterfaceC13058ch interfaceC13058ch) {
                return C13042bs.m91620((Reward) list.get(0));
            }
        });
        f97162 = (f97160 + InterfaceC13347c3.d.b.INSTANCE_SUCCESSFUL_RECOVERY_ERROR) % 128;
        return map;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:48:0x01d4  */
    /* JADX WARN: Code duplicated, block: B:6:0x002b  */
    @Override // com.json.adqualitysdk.sdk.p209i.AbstractC13025bb
    /* JADX INFO: renamed from: ﾇ */
    final Class mo91187(String str) {
        int i3 = f97162 + 51;
        f97160 = i3 % 128;
        byte b3 = 2;
        if (i3 % 2 != 0) {
            str.hashCode();
            throw null;
        }
        switch (str.hashCode()) {
            case -2103294848:
                if (!str.equals(m91621(null, null, 127 - (ViewConfiguration.getTouchSlop() >> 8), "\u008b\u008f\u008b\u0099\u0095\u0093\u0098\u009a\u0091").intern())) {
                    b3 = -1;
                } else {
                    f97162 = (f97160 + 63) % 128;
                    b3 = 9;
                }
                break;
            case -1850459313:
                if (!str.equals(m91619("\u0000\u0000\u0000\u0000", "鼈酉น\ue7ff㾹䘕", "䢌䲖脳肜", (char) (40064 - TextUtils.indexOf((CharSequence) "", '0')), (-1) - ((byte) KeyEvent.getModifierMetaStateMask())).intern())) {
                    b3 = -1;
                } else {
                    b3 = Ascii.f52480CR;
                }
                break;
            case -1766129765:
                if (!str.equals(m91619("\u0000\u0000\u0000\u0000", "\uaa37ᐧ\ud829黺倊\udadc\ue0c5鹎צ圄혣\uf498⠡Ⴧ놾", "ࡠ젇\udf3c䏍", (char) (52702 - ImageFormat.getBitsPerPixel(0)), 1019741960 - Gravity.getAbsoluteGravity(0, 0)).intern())) {
                    b3 = -1;
                }
                break;
            case -1282477456:
                if (!str.equals(m91621(null, null, View.MeasureSpec.getMode(0) + 127, "\u008c\u008e\u008d\u008b\u0090\u008b\u0088\u008f\u008e\u008d\u008c\u008b\u008a\u0089\u0088").intern())) {
                    b3 = -1;
                } else {
                    b3 = 1;
                }
                break;
            case -958537051:
                if (!str.equals(m91621(null, null, Drawable.resolveOpacity(0, 0) + 127, "\u008b\u008f\u008b\u0099\u0095\u008e\u0098\u0093\u0081").intern())) {
                    b3 = -1;
                } else {
                    int i4 = f97160 + 89;
                    f97162 = i4 % 128;
                    b3 = i4 % 2 != 0 ? (byte) 7 : (byte) 126;
                }
                break;
            case -609786639:
                if (!str.equals(m91619("\u0000\u0000\u0000\u0000", "\ude27⪓烑ꢍ睮䕒\u2d6e燣僝䜏", "\uf1ce밞꽚嘄", (char) (ViewConfiguration.getDoubleTapTimeout() >> 16), (ExpandableListView.getPackedPositionForChild(0, 0) > 0L ? 1 : (ExpandableListView.getPackedPositionForChild(0, 0) == 0L ? 0 : -1)) + 1).intern())) {
                    b3 = -1;
                } else {
                    b3 = Ascii.f52490SO;
                }
                break;
            case -498709917:
                if (!str.equals(m91619("\u0000\u0000\u0000\u0000", "怭\ue5fb邚\ueb4a솜ଦ㪌쩌捤\udb48궞玺䒎츾\ue588ꫣ㓇卣컑聗抯Û", "\uede3샮潏ꟍ", (char) (ViewConfiguration.getFadingEdgeLength() >> 16), 1 - (ViewConfiguration.getZoomControlsTimeout() > 0L ? 1 : (ViewConfiguration.getZoomControlsTimeout() == 0L ? 0 : -1))).intern())) {
                    b3 = -1;
                } else {
                    f97162 = (f97160 + 123) % 128;
                    b3 = Ascii.f52482FF;
                }
                break;
            case -393802555:
                if (!str.equals(m91621(null, null, Color.green(0) + 127, "\u008c\u008e\u0090\u008e\u008f\u009c\u0093\u009f\u0098\u0091\u0098\u008e\u0098\u008c\u008b\u009e\u008e\u0083").intern())) {
                    b3 = -1;
                } else {
                    int i5 = f97160 + 73;
                    f97162 = i5 % 128;
                    if (i5 % 2 != 0) {
                        b3 = Ascii.f52489SI;
                    } else {
                        b3 = Ascii.f52490SO;
                    }
                }
                break;
            case 65555862:
                if (!str.equals(m91619("\u0000\u0000\u0000\u0000", "豮釜㕁틤묃\ue083鋈嫢謷\ue2be諿铴⽸奄飒䊽촰\uf284璦隒", "蛝㦗곤⣥", (char) ExpandableListView.getPackedPositionGroup(0L), (ViewConfiguration.getScrollFriction() > 0.0f ? 1 : (ViewConfiguration.getScrollFriction() == 0.0f ? 0 : -1)) - 1).intern())) {
                    b3 = -1;
                } else {
                    b3 = 19;
                }
                break;
            case 320151695:
                if (!str.equals(m91619("\u0000\u0000\u0000\u0000", "\ue1e1㯼ự鄚뮫⣶鵁師鄑ᛃ\uf812끫츄鵩", "ꥦ葤ꔧ\uea72", (char) (TextUtils.indexOf("", "") + 29349), Gravity.getAbsoluteGravity(0, 0)).intern())) {
                    b3 = -1;
                } else {
                    b3 = Ascii.f52493VT;
                }
                break;
            case 421929408:
                if (!str.equals(m91621(null, null, (ViewConfiguration.getTapTimeout() >> 16) + 127, "\u0098\u0091\u009d\u008b\u0093\u008f\u0093\u008f\u009c\u008c\u008e\u008f\u0090\u0085\u008e\u009c\u008b\u009b").intern())) {
                    b3 = -1;
                } else {
                    b3 = 10;
                }
                break;
            case 448638071:
                if (!str.equals(m91621(null, null, WebSocketProtocol.PAYLOAD_SHORT - TextUtils.indexOf((CharSequence) "", '0', 0, 0), "\u009c\u0096\u008b\u008c\u008b¡\u0096\u0095\u008f\u009c\u009a ").intern())) {
                    b3 = -1;
                } else {
                    b3 = Ascii.DLE;
                }
                break;
            case 487251537:
                if (!str.equals(m91619("\u0000\u0000\u0000\u0000", "䧸\ued53츓䌔퀓먉诱娲뙷곢쥒\ue958\uf150톇", "Ꞹ\ue695縙䚇", (char) (34734 - AndroidCharacter.getMirror('0')), KeyEvent.normalizeMetaState(0)).intern())) {
                    b3 = -1;
                } else {
                    f97160 = (f97162 + 81) % 128;
                    b3 = 5;
                }
                break;
            case 544598087:
                if (str.equals(m91621(null, null, WebSocketProtocol.PAYLOAD_SHORT - TextUtils.indexOf((CharSequence) "", '0', 0), "\u0089\u008f\u0093\u0094\u0093\u008f\u0092\u0091\u008f\u008e\u008d\u008c\u008b\u008a\u0089\u0088\u0097\u0090\u0095\u0096\u0096\u0095\u0092\u0097\u008f\u008e\u008d\u008c\u008b\u008f\u0097\u0089\u0096\u0097\u0096\u0095\u0092").intern())) {
                    b3 = 4;
                } else {
                    b3 = -1;
                }
                break;
            case 1125320581:
                if (!str.equals(m91621(null, null, 127 - (PointF.length(0.0f, 0.0f) > 0.0f ? 1 : (PointF.length(0.0f, 0.0f) == 0.0f ? 0 : -1)), "\u008b\u008f\u008b\u0099\u008e\u008d\u008b\u0096\u0085").intern())) {
                    b3 = -1;
                } else {
                    f97160 = (f97162 + 21) % 128;
                    b3 = 8;
                }
                break;
            case 1146816194:
                if (!str.equals(m91619("\u0000\u0000\u0000\u0000", "시嚶\ud916\u20f2\ue784鵗﴿\uf0b7䧖㠋Ἕ⛻", "層\ue262뼠飼", (char) (TextUtils.lastIndexOf("", '0', 0) + 1), (-1) - TextUtils.indexOf((CharSequence) "", '0')).intern())) {
                    b3 = -1;
                } else {
                    b3 = 17;
                }
                break;
            case 1413638316:
                if (!str.equals(m91621(null, null, Color.blue(0) + 127, "\u0089\u008f\u0093\u0094\u0093\u008f\u0092\u0091\u008f\u008e\u008d\u008c\u008b\u008a\u0089\u0088").intern())) {
                    b3 = -1;
                } else {
                    b3 = 3;
                }
                break;
            case 1955824356:
                if (!str.equals(m91619("\u0000\u0000\u0000\u0000", "ᶍ良㛕ߡ\uf783憍", "쁀\uf2f2ᛔ롁", (char) (16663 - (ViewConfiguration.getScrollFriction() > 0.0f ? 1 : (ViewConfiguration.getScrollFriction() == 0.0f ? 0 : -1))), (PointF.length(0.0f, 0.0f) > 0.0f ? 1 : (PointF.length(0.0f, 0.0f) == 0.0f ? 0 : -1))).intern())) {
                    b3 = -1;
                } else {
                    b3 = Ascii.DC2;
                }
                break;
            case 1982630644:
                if (!str.equals(m91619("\u0000\u0000\u0000\u0000", "\udc4d轰⢳笟Ᏻ⪟", "蒞浻\ude41㔁", (char) (478 - TextUtils.getTrimmedLength("")), Gravity.getAbsoluteGravity(0, 0)).intern())) {
                    b3 = -1;
                } else {
                    b3 = 6;
                }
                break;
            case 2040577055:
                if (!str.equals(m91619("\u0000\u0000\u0000\u0000", "린꾤\udc99\ue753ᆣ貘ꆜ몞ᆿ墮쌗㞳鋰绲", "ϗ\ud848쌗䏯", (char) (61379 - (PointF.length(0.0f, 0.0f) > 0.0f ? 1 : (PointF.length(0.0f, 0.0f) == 0.0f ? 0 : -1))), Color.blue(0)).intern())) {
                    b3 = -1;
                } else {
                    b3 = 0;
                }
                break;
            default:
                b3 = -1;
                break;
        }
        switch (b3) {
            case 0:
                return MyTargetConfig.class;
            case 1:
                return MyTargetManager.class;
            case 2:
                return MyTargetVersion.class;
            case 3:
            case 4:
                return MyTargetActivity.class;
            case 5:
                return MyTargetActivity.ActivityEngine.class;
            case 6:
                return BaseAd.class;
            case 7:
                return VideoData.class;
            case 8:
                return ImageData.class;
            case 9:
                return AudioData.class;
            case 10:
                return BaseInterstitialAd.class;
            case 11:
                return InterstitialAd.class;
            case 12:
                return InterstitialAd.InterstitialAdListener.class;
            case 13:
                return Reward.class;
            case 14:
                return RewardedAd.class;
            case 15:
                return RewardedAd.RewardedAdListener.class;
            case 16:
                return CustomParams.class;
            case 17:
                return MyTargetView.class;
            case 18:
                return MyTargetView.AdSize.class;
            case 19:
                return MyTargetView.MyTargetViewListener.class;
            default:
                f97162 = (f97160 + 107) % 128;
                return null;
        }
    }

    @Override // com.json.adqualitysdk.sdk.p209i.AbstractC13025bb
    /* JADX INFO: renamed from: ﾇ */
    public final String mo91188() {
        f97160 = (f97162 + 41) % 128;
        try {
            try {
                String str = (String) MyTargetVersion.class.getDeclaredField(m91621(null, null, 127 - Drawable.resolveOpacity(0, 0), "\u0087\u0086\u0085\u0084\u0083\u0082\u0081").intern()).get(null);
                int i3 = f97160 + 55;
                f97162 = i3 % 128;
                if (i3 % 2 != 0) {
                    return str;
                }
                throw null;
            } catch (Exception unused) {
                return null;
            }
        } catch (Exception unused2) {
            return C13203hr.m92755().m92757().m92851(MyTargetVersion.class, m91619("\u0000\u0000\u0000\u0000", "祖\uee29嘝㹯焙♟湣ꊒﰀ☝駱㙀", "癬춋볜驄", (char) (ViewConfiguration.getPressedStateDuration() >> 16), ViewConfiguration.getTapTimeout() >> 16).intern());
        }
    }
}
