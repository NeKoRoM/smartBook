package com.json.adqualitysdk.sdk.p209i;

import android.graphics.Color;
import android.graphics.PointF;
import android.os.Process;
import android.os.SystemClock;
import android.text.TextUtils;
import android.util.TypedValue;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.widget.ExpandableListView;
import com.applovin.exoplayer2.common.base.Ascii;
import com.json.InterfaceC13347c3;
import com.qq.e.ads.ADActivity;
import com.qq.e.ads.DialogActivity;
import com.qq.e.ads.LandscapeADActivity;
import com.qq.e.ads.LiteAbstractAD;
import com.qq.e.ads.PortraitADActivity;
import com.qq.e.ads.RewardvideoLandscapeADActivity;
import com.qq.e.ads.RewardvideoPortraitADActivity;
import com.qq.e.ads.banner2.UnifiedBannerADListener;
import com.qq.e.ads.banner2.UnifiedBannerView;
import com.qq.e.ads.interstitial2.UnifiedInterstitialAD;
import com.qq.e.ads.interstitial2.UnifiedInterstitialADListener;
import com.qq.e.ads.rewardvideo.RewardVideoAD;
import com.qq.e.ads.rewardvideo.RewardVideoADListener;
import com.qq.e.comm.adevent.ADEvent;
import com.qq.e.comm.adevent.ADListener;
import com.qq.e.comm.constants.LoadAdParams;
import com.qq.e.comm.managers.GDTAdSdk;
import com.qq.e.comm.managers.IGDTAdManager;
import com.qq.e.comm.managers.status.APPStatus;
import com.qq.e.comm.managers.status.SDKStatus;
import com.qq.e.comm.pi.ACTD;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: renamed from: com.ironsource.adqualitysdk.sdk.i.bz */
/* JADX INFO: loaded from: classes.dex */
public final class C13049bz extends AbstractC13025bb {

    /* JADX INFO: renamed from: ﻐ */
    private static char f97346 = 6;

    /* JADX INFO: renamed from: ﻛ */
    private static char[] f97347 = {'G', 'D', 'T', 'A', 'd', 'S', 'k', 'c', 'o', 'm', '.', 'q', 'e', 'a', 's', 't', 'i', 'v', 'y', 'l', 'g', 'L', 'n', 'p', 'P', 'r', 'R', 'w', 'U', 'f', 'I', 'V', 'B', 'u', 'E', 'x'};

    /* JADX INFO: renamed from: ｋ */
    private static long f97348 = -3803664466256467573L;

    /* JADX INFO: renamed from: ﾇ */
    private static int f97349 = 0;

    /* JADX INFO: renamed from: ﾒ */
    private static int f97350 = 1;

    public C13049bz(String str) {
        super(str);
    }

    /* JADX INFO: renamed from: ﮐ */
    private static IGDTAdManager m91877() {
        int i3 = f97349 + 83;
        f97350 = i3 % 128;
        if (i3 % 2 == 0) {
            GDTAdSdk.getGDTAdManger();
            throw null;
        }
        IGDTAdManager gDTAdManger = GDTAdSdk.getGDTAdManger();
        int i4 = f97349 + InterfaceC13347c3.d.b.f99518i;
        f97350 = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 38 / 0;
        }
        return gDTAdManger;
    }

    /* JADX INFO: renamed from: ﱡ */
    static /* synthetic */ IGDTAdManager m91878() {
        int i3 = f97349 + 83;
        f97350 = i3 % 128;
        if (i3 % 2 != 0) {
            return m91877();
        }
        m91877();
        throw null;
    }

    /* JADX INFO: renamed from: ﻐ */
    private static String m91879(int i3, byte b3, String str) {
        String str2;
        Object charArray = str;
        if (str != null) {
            charArray = str.toCharArray();
        }
        char[] cArr = (char[]) charArray;
        synchronized (C13185h.f98353) {
            try {
                char[] cArr2 = f97347;
                char c3 = f97346;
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
    static /* synthetic */ String m91880(APPStatus aPPStatus) {
        int i3 = f97349 + 31;
        f97350 = i3 % 128;
        if (i3 % 2 == 0) {
            m91884(aPPStatus);
            throw null;
        }
        String strM91884 = m91884(aPPStatus);
        int i4 = f97350 + 39;
        f97349 = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 41 / 0;
        }
        return strM91884;
    }

    /* JADX INFO: renamed from: ﻐ */
    private static Map<String, Object> m91881(LiteAbstractAD liteAbstractAD) {
        int i3 = f97349 + 27;
        f97350 = i3 % 128;
        int i4 = i3 % 2;
        Map<String, Object> extraInfo = liteAbstractAD.getExtraInfo();
        if (i4 == 0) {
            int i5 = 55 / 0;
        }
        int i6 = f97350 + 19;
        f97349 = i6 % 128;
        if (i6 % 2 == 0) {
            return extraInfo;
        }
        throw null;
    }

    /* JADX INFO: renamed from: ﻐ */
    static /* synthetic */ Map m91882(RewardVideoAD rewardVideoAD) {
        f97350 = (f97349 + 19) % 128;
        Map<String, String> mapM91890 = m91890(rewardVideoAD);
        f97350 = (f97349 + 21) % 128;
        return mapM91890;
    }

    /* JADX INFO: renamed from: ﻛ */
    private static int m91883(RewardVideoAD rewardVideoAD) {
        f97349 = (f97350 + 45) % 128;
        int rewardAdType = rewardVideoAD.getRewardAdType();
        int i3 = f97350 + 81;
        f97349 = i3 % 128;
        if (i3 % 2 != 0) {
            int i4 = 22 / 0;
        }
        return rewardAdType;
    }

    /* JADX INFO: renamed from: ﻛ */
    private static String m91884(APPStatus aPPStatus) {
        int i3 = f97350 + 49;
        f97349 = i3 % 128;
        int i4 = i3 % 2;
        String appid = aPPStatus.getAPPID();
        if (i4 != 0) {
            int i5 = 72 / 0;
        }
        f97350 = (f97349 + 119) % 128;
        return appid;
    }

    /* JADX INFO: renamed from: ｋ */
    static /* synthetic */ int m91885(RewardVideoAD rewardVideoAD) {
        f97349 = (f97350 + 61) % 128;
        int iM91883 = m91883(rewardVideoAD);
        int i3 = f97349 + 5;
        f97350 = i3 % 128;
        if (i3 % 2 == 0) {
            int i4 = 90 / 0;
        }
        return iM91883;
    }

    /* JADX INFO: renamed from: ｋ */
    static /* synthetic */ Map m91886(LiteAbstractAD liteAbstractAD) {
        int i3 = f97350 + 81;
        f97349 = i3 % 128;
        int i4 = i3 % 2;
        Map<String, Object> mapM91881 = m91881(liteAbstractAD);
        if (i4 != 0) {
            int i5 = 99 / 0;
        }
        return mapM91881;
    }

    /* JADX INFO: renamed from: ﾇ */
    private static Map m91887(UnifiedInterstitialAD unifiedInterstitialAD) {
        int i3 = f97350 + 9;
        f97349 = i3 % 128;
        int i4 = i3 % 2;
        Map ext = unifiedInterstitialAD.getExt();
        if (i4 != 0) {
            int i5 = 14 / 0;
        }
        return ext;
    }

    /* JADX INFO: renamed from: ﾒ */
    private static String m91888(String str, int i3) {
        String str2;
        Object charArray = str;
        if (str != null) {
            charArray = str.toCharArray();
        }
        char[] cArr = (char[]) charArray;
        synchronized (C13212i.f98522) {
            try {
                char[] cArrM92874 = C13212i.m92874(f97348, cArr, i3);
                C13212i.f98521 = 4;
                while (true) {
                    int i4 = C13212i.f98521;
                    if (i4 < cArrM92874.length) {
                        C13212i.f98520 = i4 - 4;
                        int i5 = C13212i.f98521;
                        cArrM92874[i5] = (char) (((long) (cArrM92874[i5] ^ cArrM92874[i5 % 4])) ^ (((long) C13212i.f98520) * f97348));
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

    /* JADX INFO: renamed from: ﾒ */
    static /* synthetic */ Map m91889(UnifiedInterstitialAD unifiedInterstitialAD) {
        f97350 = (f97349 + 37) % 128;
        Map mapM91887 = m91887(unifiedInterstitialAD);
        int i3 = f97349 + 123;
        f97350 = i3 % 128;
        if (i3 % 2 == 0) {
            int i4 = 22 / 0;
        }
        return mapM91887;
    }

    /* JADX INFO: renamed from: ﾒ */
    private static Map<String, String> m91890(RewardVideoAD rewardVideoAD) {
        f97349 = (f97350 + 95) % 128;
        Map<String, String> exts = rewardVideoAD.getExts();
        f97350 = (f97349 + 33) % 128;
        return exts;
    }

    @Override // com.json.adqualitysdk.sdk.p209i.AbstractC13025bb
    /* JADX INFO: renamed from: ﻐ */
    final Map<String, AbstractC13025bb.a> mo91186() {
        HashMap map = new HashMap();
        map.put(m91888("⣹认⢞탕扊η拴\ude12躑ч꧖벻擬븦쿕회\uda18埙", (Process.myTid() >> 22) + 1).intern(), new AbstractC13025bb.a() { // from class: com.ironsource.adqualitysdk.sdk.i.bz.4
            @Override // com.json.adqualitysdk.sdk.p209i.AbstractC13025bb.a
            /* JADX INFO: renamed from: ﾇ */
            public final Object mo91217(List<Object> list, InterfaceC13058ch interfaceC13058ch) {
                return C13049bz.m91878();
            }
        });
        map.put(m91879(8 - (ViewConfiguration.getMaximumFlingVelocity() >> 16), (byte) (77 - (SystemClock.elapsedRealtime() > 0L ? 1 : (SystemClock.elapsedRealtime() == 0L ? 0 : -1))), "\u0012\u000e\u0015\t¼¼\"\u0000").intern(), new AbstractC13025bb.a() { // from class: com.ironsource.adqualitysdk.sdk.i.bz.1
            @Override // com.json.adqualitysdk.sdk.p209i.AbstractC13025bb.a
            /* JADX INFO: renamed from: ﾇ */
            public final Object mo91217(List<Object> list, InterfaceC13058ch interfaceC13058ch) {
                return C13049bz.m91880((APPStatus) list.get(0));
            }
        });
        map.put(m91879(KeyEvent.getDeadChar(0, 0) + 12, (byte) (79 - (ViewConfiguration.getScrollFriction() > 0.0f ? 1 : (ViewConfiguration.getScrollFriction() == 0.0f ? 0 : -1))), "\u0012\u000e\u0010!!\u0011\u001f\u0013\"\u0012\u001a\u000b").intern(), new AbstractC13025bb.a() { // from class: com.ironsource.adqualitysdk.sdk.i.bz.3
            @Override // com.json.adqualitysdk.sdk.p209i.AbstractC13025bb.a
            /* JADX INFO: renamed from: ﾇ */
            public final Object mo91217(List<Object> list, InterfaceC13058ch interfaceC13058ch) {
                return C13049bz.m91886((LiteAbstractAD) list.get(0));
            }
        });
        map.put(m91879(15 - View.MeasureSpec.getSize(0), (byte) (95 - MotionEvent.axisFromString("")), "\u0012\u000e\u000e\u001b\u000f\u0018\u0013\u001f\u0005\u0004\u0005\u0003\u0013\u0012Å").intern(), new AbstractC13025bb.a() { // from class: com.ironsource.adqualitysdk.sdk.i.bz.2
            @Override // com.json.adqualitysdk.sdk.p209i.AbstractC13025bb.a
            /* JADX INFO: renamed from: ﾇ */
            public final Object mo91217(List<Object> list, InterfaceC13058ch interfaceC13058ch) {
                return Integer.valueOf(C13049bz.m91885((RewardVideoAD) list.get(0)));
            }
        });
        map.put(m91888("䎞⡬䏹䲘솂鿺ᭅꞶ\ue5d7Ɡ㖻씉ྡྷᷪ厒꼊녢\uf417襱", (ViewConfiguration.getScrollBarFadeDuration() >> 16) + 1).intern(), new AbstractC13025bb.a() { // from class: com.ironsource.adqualitysdk.sdk.i.bz.5
            @Override // com.json.adqualitysdk.sdk.p209i.AbstractC13025bb.a
            /* JADX INFO: renamed from: ﾇ */
            public final Object mo91217(List<Object> list, InterfaceC13058ch interfaceC13058ch) {
                return C13049bz.m91882((RewardVideoAD) list.get(0));
            }
        });
        map.put(m91888("\ue6e3뛻\ue684\ueb9e引㣼\udaaf晇䂡㤸銹Ӹ\uaac8荬\uf499滊ᐎ檕\u2e68줧縫㒴", View.MeasureSpec.getMode(0) + 1).intern(), new AbstractC13025bb.a() { // from class: com.ironsource.adqualitysdk.sdk.i.bz.9
            @Override // com.json.adqualitysdk.sdk.p209i.AbstractC13025bb.a
            /* JADX INFO: renamed from: ﾇ */
            public final Object mo91217(List<Object> list, InterfaceC13058ch interfaceC13058ch) {
                return C13049bz.m91889((UnifiedInterstitialAD) list.get(0));
            }
        });
        int i3 = f97349 + 123;
        f97350 = i3 % 128;
        if (i3 % 2 != 0) {
            return map;
        }
        throw null;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:83:0x036d  */
    @Override // com.json.adqualitysdk.sdk.p209i.AbstractC13025bb
    /* JADX INFO: renamed from: ﾇ */
    final Class mo91187(String str) {
        f97350 = (f97349 + InterfaceC13347c3.d.b.f99516g) % 128;
        byte b3 = 0;
        switch (str.hashCode()) {
            case -1950656211:
                if (!str.equals(m91879((Process.myPid() >> 22) + 19, (byte) ((ViewConfiguration.getEdgeSlop() >> 16) + 120), "\u0013\u000f\u001c\n\r\b\u0011\u0013\u000f\u0000\u0002\u0004\t\r\u0011\f\u0011\u0010ñ").intern())) {
                    b3 = -1;
                } else {
                    b3 = 5;
                }
                break;
            case -1537668511:
                if (!str.equals(m91879(ExpandableListView.getPackedPositionChild(0L) + 22, (byte) (TextUtils.getCapsMode("", 0, 0) + 57), "\"\u001c\u0011\u001c\u0011\r\u0000\"\u0015\u0010\r\u0018\u000f\u0010\u0011\u0010\u0011\u000e\u0015\u0001}").intern())) {
                    b3 = -1;
                } else {
                    b3 = Ascii.f52480CR;
                }
                break;
            case -1192770783:
                if (!str.equals(m91888("搡掤摳ⵅ詊︤痛줛쉿\uec77呱ꮿ⠝嘢㉄솮雄뿅\ue8bb晍ﳲ\ue1fe䛳鰯媼䮇㳶㈅腝굞锭棛\uef61ᝢ", KeyEvent.keyCodeFromString("") + 1).intern())) {
                    b3 = -1;
                } else {
                    f97350 = (f97349 + 117) % 128;
                    b3 = 9;
                }
                break;
            case -1125491209:
                if (!str.equals(m91879(TextUtils.getCapsMode("", 0, 0) + 10, (byte) (TextUtils.indexOf("", "") + 41), "\u0004\u0002\u0016\u000f\u000f\u0010\u0010\u0012\r\u0018").intern())) {
                    b3 = -1;
                } else {
                    b3 = Ascii.f52481EM;
                }
                break;
            case -1040623465:
                if (!str.equals(m91879(14 - (PointF.length(0.0f, 0.0f) > 0.0f ? 1 : (PointF.length(0.0f, 0.0f) == 0.0f ? 0 : -1)), (byte) ((ViewConfiguration.getMaximumDrawingCacheSize() >> 24) + 93), "\u0004\r\u0013\u0019\u000e\u001a\u0001\t\u0010\u0011\f\u0011\f\u0015").intern())) {
                    b3 = -1;
                } else {
                    f97350 = (f97349 + 49) % 128;
                    b3 = 3;
                }
                break;
            case -839956733:
                byte modifierMetaStateMask = (byte) KeyEvent.getModifierMetaStateMask();
                b3 = Ascii.DC2;
                if (!str.equals(m91879(modifierMetaStateMask + Ascii.DC2, (byte) (116 - TextUtils.indexOf("", "")), "\"\u001c\u0011\u001c\u0011\r\u0002\"\u0010\u0013\u0012\u0010\u001f\u0001\u0011\rë").intern())) {
                    b3 = -1;
                }
                break;
            case -570955421:
                if (!str.equals(m91888("꧇뿰ꦕ뇾嘞抟虮㪮ྙ〣죪堊\ue5fb詶껿㈖嬇掳琍闸\u3103㶮\uda56澚革", Color.blue(0) + 1).intern())) {
                    b3 = -1;
                } else {
                    b3 = Ascii.DLE;
                }
                break;
            case -427681737:
                if (!str.equals(m91888("鎬吃鏭㈗뷌\ue144빚ʍ㗥\udbda䬡", 1 - (ViewConfiguration.getMaximumFlingVelocity() >> 16)).intern())) {
                    b3 = -1;
                } else {
                    f97349 = (f97350 + 33) % 128;
                    b3 = Ascii.DC4;
                }
                break;
            case -358530385:
                if (!str.equals(m91888("㲅쥨㳉ᕢ₌옕꼨Ꮽ髨䚻汰煁炯ﳪ\u0a61᭧", 1 - View.MeasureSpec.getSize(0)).intern())) {
                    b3 = -1;
                } else {
                    b3 = 17;
                }
                break;
            case -311779863:
                if (!str.equals(m91888("槏铧榬괊紃繱鈥⺪쾒ᬡ푦䰂▹ꅥ눀☠魥䢺棵臸\uf11eᚮ욨箍坺볤벝햸貋娕ᕺ轧\ue288\ue03b\uf321椏壊蹍ꤸ샪븠善߁뫱ᐞ\uf3d0ﶽ", -TextUtils.indexOf((CharSequence) "", '0', 0)).intern())) {
                    b3 = -1;
                } else {
                    b3 = 10;
                }
                break;
            case -301299368:
                if (!str.equals(m91879(17 - View.combineMeasuredStates(0, 0), (byte) (TextUtils.indexOf((CharSequence) "", '0', 0, 0) + 80), "\u0004\u0002\u0016\u000f\u000f\u0010\u0010\u0012\r\u0018\u0004\u0005\u0011\u0013\u0010\rÁ").intern())) {
                    b3 = -1;
                } else {
                    b3 = Ascii.SYN;
                }
                break;
            case -287046183:
                if (!str.equals(m91888("㚯樽㛽㒚菓\ue7fb豈よ郱\ue5ee䶮刬窓徻⮛㠡쑄뙀\uf174鿟깾\ue86f弨斘࠷䈛┋쮁폎ꓘ賭酕뷢", -TextUtils.indexOf((CharSequence) "", '0', 0)).intern())) {
                    b3 = -1;
                } else {
                    b3 = Ascii.f52493VT;
                }
                break;
            case -207731435:
                if (!str.equals(m91888("ꤤ妟ꥇ爐끻⩉첩瀦ཹ홙聞\u128e\ue552氝\ue638碬宎藀㳇\udf71㇠\udbd6銕┞鞌熹\ue884謚䱏靸䅅퇹≹ⵔ꜁", (ViewConfiguration.getMaximumDrawingCacheSize() >> 24) + 1).intern())) {
                    b3 = -1;
                } else {
                    f97349 = (f97350 + 105) % 128;
                    b3 = 8;
                }
                break;
            case 2003474:
                if (!str.equals(m91888("ᘘ㵬ᙙ㧾풤\ueabc앦禃", (Process.getElapsedCpuTime() > 0L ? 1 : (Process.getElapsedCpuTime() == 0L ? 0 : -1))).intern())) {
                    b3 = -1;
                } else {
                    b3 = Ascii.ETB;
                }
                break;
            case 167349330:
                if (!str.equals(m91888("䬛䈱䭚\ue29b\uabfe㇌ᣴꐶ\ued43췯鮯욒ܷ瞫", KeyEvent.keyCodeFromString("") + 1).intern())) {
                    b3 = -1;
                } else {
                    b3 = 1;
                }
                break;
            case 555831221:
                if (!str.equals(m91879(24 - (ViewConfiguration.getGlobalActionKeyTimeout() > 0L ? 1 : (ViewConfiguration.getGlobalActionKeyTimeout() == 0L ? 0 : -1)), (byte) ((ViewConfiguration.getScrollFriction() > 0.0f ? 1 : (ViewConfiguration.getScrollFriction() == 0.0f ? 0 : -1)) + 15), "\"\u001c\u0011\u001c\u0011\r\u0002\"\u0010\u0013\u0012\u0010\u001b\u0001\u0003\u0013\u0011\u000f\u0010\r\u0012\u0010\u0082").intern())) {
                    b3 = -1;
                } else {
                    f97350 = (f97349 + 23) % 128;
                    b3 = 19;
                }
                break;
            case 796884557:
                if (!str.equals(m91879((Process.getElapsedCpuTime() > 0L ? 1 : (Process.getElapsedCpuTime() == 0L ? 0 : -1)) + 17, (byte) (((Process.getThreadPriority(0) + 20) >> 6) + 55), "\u001a\u0006\u001b\r\u001f\u0013\u0011\u0010\u0004\u0002\u0001\t\u0010\u0011\f\u0011\f\u0015").intern())) {
                    b3 = -1;
                } else {
                    b3 = 7;
                }
                break;
            case 814717722:
                if (!str.equals(m91879(23 - Color.red(0), (byte) (77 - ExpandableListView.getPackedPositionGroup(0L)), "\b\t\n\u000b¾¾\u0006\u0010\u0007\u0010\u0002\u0010\t\u0004\u0002\u0004\t\r\u0011\f\u0011\u0010Æ").intern())) {
                    b3 = -1;
                } else {
                    f97349 = (f97350 + 1) % 128;
                    b3 = 2;
                }
                break;
            case 937653587:
                if (!str.equals(m91879(9 - (ViewConfiguration.getKeyRepeatDelay() >> 16), (byte) ((TypedValue.complexToFloat(0) > 0.0f ? 1 : (TypedValue.complexToFloat(0) == 0.0f ? 0 : -1)) + 37), "\u0000\u001b\u001d\u0000\u0010\u000e\u0015\u0003\u0098").intern())) {
                    b3 = -1;
                } else {
                    b3 = Ascii.NAK;
                }
                break;
            case 1265986405:
                if (!str.equals(m91879((ViewConfiguration.getWindowTouchSlop() >> 8) + 32, (byte) (41 - ExpandableListView.getPackedPositionType(0L)), "\b\t\n\u000b\u009a\u009a\u0006\u0010\u0007\u0010\u0002\u0010\t\u0016\u0010\u0013\u0002\u0010\r\u0013\u0012\u0011\u0004\u0002\u0001\t\u0010\u0011\f\u0011\f\u0015").intern())) {
                    b3 = -1;
                } else {
                    b3 = 6;
                }
                break;
            case 1305853839:
                if (!str.equals(m91879(TextUtils.lastIndexOf("", '0', 0, 0) + 14, (byte) (Color.red(0) + 48), "\u0018\u000e\u0019\u000f\u001c\u0001\"\r\u0000\u0010\t\u0002t").intern())) {
                    b3 = -1;
                } else {
                    b3 = Ascii.f52489SI;
                }
                break;
            case 1336889139:
                if (!str.equals(m91888("T윎\u0018\uf452⻬✰조璴\ua639䣛赣ᘍ䱾\uf28c\ueb5f簹\uf291ᭅ", (ViewConfiguration.getScrollFriction() > 0.0f ? 1 : (ViewConfiguration.getScrollFriction() == 0.0f ? 0 : -1))).intern())) {
                    b3 = -1;
                } else {
                    b3 = Ascii.CAN;
                }
                break;
            case 1773421109:
                if (!str.equals(m91888("븼⻕빩᰻윰콄畫즬\u1879ꄇ攝ꬨ\uf20aᭂ̰섧䳋\uf2ae\ud9c8曽⛥겏瞑鲼肤۾ච㊢孀\ue023ꑋ桠㕺", 1 - ExpandableListView.getPackedPositionType(0L)).intern())) {
                    b3 = -1;
                } else {
                    b3 = Ascii.f52490SO;
                }
                break;
            case 1874129984:
                if (!str.equals(m91879(8 - (ViewConfiguration.getFadingEdgeLength() >> 16), (byte) (View.resolveSize(0, 0) + 92), "\u0001\u0002\u0003\u0004\u0005\u0000\u0000\n").intern())) {
                    b3 = -1;
                }
                break;
            case 1958130193:
                if (!str.equals(m91879(42 - View.resolveSize(0, 0), (byte) (TextUtils.lastIndexOf("", '0', 0, 0) + 24), "\b\t\n\u000b\u0088\u0088\u0006\u0010\u0007\u0010\u0002\u0010\b\u001c\u000f\u0018\u0013\u001f\u0005\u0010\u0016\n\u000e\u0006\u001a\u0006\u001b\r\u001f\u0013\u0011\u0010\u0004\u0002\u0001\t\u0010\u0011\f\u0011\f\u0015").intern())) {
                    b3 = -1;
                } else {
                    b3 = Ascii.f52482FF;
                }
                break;
            case 2111488863:
                if (!str.equals(m91888("㽅濷㼦➐蘓\uf4ebᤢꖭ餘\ue031廼윅猳婵㢚괧췯뎼\ue263૩ꞙ\ueda3䰱\uf0bdǺ䟤㘋度\uda24ꄐ鿷", (ViewConfiguration.getWindowTouchSlop() >> 8) + 1).intern())) {
                    b3 = -1;
                } else {
                    f97349 = (f97350 + 43) % 128;
                    b3 = 4;
                }
                break;
            default:
                b3 = -1;
                break;
        }
        switch (b3) {
            case 0:
                return GDTAdSdk.class;
            case 1:
            case 2:
                return ADActivity.class;
            case 3:
            case 4:
                return DialogActivity.class;
            case 5:
            case 6:
                return LandscapeADActivity.class;
            case 7:
            case 8:
                return PortraitADActivity.class;
            case 9:
            case 10:
                return RewardvideoLandscapeADActivity.class;
            case 11:
            case 12:
                return RewardvideoPortraitADActivity.class;
            case 13:
                return UnifiedInterstitialAD.class;
            case 14:
                return UnifiedInterstitialADListener.class;
            case 15:
                return RewardVideoAD.class;
            case 16:
                return RewardVideoADListener.class;
            case 17:
                return LoadAdParams.class;
            case 18:
                return UnifiedBannerView.class;
            case 19:
                return UnifiedBannerADListener.class;
            case 20:
                return ADEvent.class;
            case 21:
                return APPStatus.class;
            case 22:
                return RewardVideoAD.ADListenerAdapter.class;
            case 23:
                return ACTD.class;
            case 24:
                return LiteAbstractAD.class;
            case 25:
                return ADListener.class;
            default:
                return null;
        }
    }

    @Override // com.json.adqualitysdk.sdk.p209i.AbstractC13025bb
    /* JADX INFO: renamed from: ﾇ */
    public final String mo91188() {
        f97350 = (f97349 + 37) % 128;
        String integrationSDKVersion = SDKStatus.getIntegrationSDKVersion();
        f97349 = (f97350 + 93) % 128;
        return integrationSDKVersion;
    }
}
