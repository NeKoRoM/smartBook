package com.json.adqualitysdk.sdk.p209i;

import android.graphics.Color;
import android.media.AudioTrack;
import android.text.TextUtils;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import jp.maio.sdk.android.AdFullscreenActivity;
import jp.maio.sdk.android.HtmlBasedAdActivity;
import jp.maio.sdk.android.MaioAds;
import jp.maio.sdk.android.MaioAdsInstance;
import jp.maio.sdk.android.MaioAdsListener;
import jp.maio.sdk.android.MaioAdsListenerInterface;

/* JADX INFO: renamed from: com.ironsource.adqualitysdk.sdk.i.bu */
/* JADX INFO: loaded from: classes11.dex */
public final class C13044bu extends AbstractC13025bb {

    /* JADX INFO: renamed from: ﺙ */
    private static int f97180 = 1;

    /* JADX INFO: renamed from: ﻐ */
    private static int f97181 = 0;

    /* JADX INFO: renamed from: ﻛ */
    private static char f97182 = 46908;

    /* JADX INFO: renamed from: ｋ */
    private static char f97183 = 201;

    /* JADX INFO: renamed from: ﾇ */
    private static char f97184 = 50900;

    /* JADX INFO: renamed from: ﾒ */
    private static char f97185 = 64213;

    public C13044bu(String str) {
        super(str);
    }

    /* JADX INFO: renamed from: ﻐ */
    static /* synthetic */ void m91630(MaioAdsListenerInterface maioAdsListenerInterface) {
        int i3 = f97180 + 117;
        f97181 = i3 % 128;
        int i4 = i3 % 2;
        m91631(maioAdsListenerInterface);
        if (i4 != 0) {
            int i5 = 7 / 0;
        }
        f97180 = (f97181 + 81) % 128;
    }

    /* JADX INFO: renamed from: ﻛ */
    private static void m91631(MaioAdsListenerInterface maioAdsListenerInterface) {
        f97180 = (f97181 + 107) % 128;
        MaioAds.setMaioAdsListener(maioAdsListenerInterface);
        int i3 = f97180 + 117;
        f97181 = i3 % 128;
        if (i3 % 2 != 0) {
            throw null;
        }
    }

    /* JADX INFO: renamed from: ﾇ */
    private static String m91632(String str, int i3) {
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
                            char c5 = (char) (c3 - (((c4 + i5) ^ ((c4 << 4) + f97182)) ^ ((c4 >>> 5) + f97185)));
                            cArr3[1] = c5;
                            cArr3[0] = (char) (c4 - (((c5 >>> 5) + f97184) ^ ((c5 + i5) ^ ((c5 << 4) + f97183))));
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

    @Override // com.json.adqualitysdk.sdk.p209i.AbstractC13025bb
    /* JADX INFO: renamed from: ﻐ */
    final Map<String, AbstractC13025bb.a> mo91186() {
        HashMap map = new HashMap();
        map.put(m91632("鮝⛛⡮젼ⴃ杉眅穑䰒技旁騿댘酖➳鬋蛕糑", (ViewConfiguration.getDoubleTapTimeout() >> 16) + 18).intern(), new AbstractC13025bb.a() { // from class: com.ironsource.adqualitysdk.sdk.i.bu.5
            @Override // com.json.adqualitysdk.sdk.p209i.AbstractC13025bb.a
            /* JADX INFO: renamed from: ﾇ */
            public final Object mo91217(List<Object> list, InterfaceC13058ch interfaceC13058ch) {
                C13044bu.m91630((MaioAdsListenerInterface) list.get(0));
                return null;
            }
        });
        int i3 = f97180 + 73;
        f97181 = i3 % 128;
        if (i3 % 2 != 0) {
            int i4 = 16 / 0;
        }
        return map;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:34:0x0119  */
    @Override // com.json.adqualitysdk.sdk.p209i.AbstractC13025bb
    /* JADX INFO: renamed from: ﾇ */
    final Class mo91187(String str) {
        f97181 = (f97180 + 125) % 128;
        byte b3 = 4;
        switch (str.hashCode()) {
            case -1799290762:
                if (!str.equals(m91632("퇙노ꐊ禟橪캁뼴\ue212", TextUtils.indexOf("", "") + 7).intern())) {
                    b3 = -1;
                } else {
                    b3 = 0;
                }
                break;
            case -1455130644:
                if (!str.equals(m91632("\uddcf덩큔젺ⴃ杉梍㵪䈐\ue1ab쬓톎⅋옫衖\ue81e෦펮ⲏ鱨橪캁袳煕\udf2b槜嗭〓謫⏯➳鬋콀얥鷻\uf6d9嬏耮➿\uf7d5", (AudioTrack.getMinVolume() > 0.0f ? 1 : (AudioTrack.getMinVolume() == 0.0f ? 0 : -1)) + 40).intern())) {
                    b3 = -1;
                } else {
                    f97181 = (f97180 + 75) % 128;
                    b3 = 2;
                }
                break;
            case -1303622385:
                if (!str.equals(m91632("퇙노ꐊ禟橪캁ᶩ㳑矎㺜\ue9de쿁\ue91bૅ⨑곊劈⳽蛕糑\ue463｡揄쐔", 24 - View.resolveSizeAndState(0, 0, 0)).intern())) {
                    b3 = -1;
                } else {
                    b3 = 7;
                }
                break;
            case -1069735125:
                if (!str.equals(m91632("퇙노ꐊ禟橪캁㩷ज隵蛌鈣䶘炷㓒婰ᦣ", 15 - (ViewConfiguration.getMinimumFlingVelocity() >> 16)).intern())) {
                    b3 = -1;
                } else {
                    int i3 = f97181 + 83;
                    f97180 = i3 % 128;
                    if (i3 % 2 != 0) {
                        b3 = 5;
                    }
                }
                break;
            case -278703286:
                if (!str.equals(m91632("퇙노ꐊ禟橪캁ᶩ㳑矎㺜\ue9de쿁\ue91bૅ✯ጰ", TextUtils.indexOf((CharSequence) "", '0', 0, 0) + 16).intern())) {
                    b3 = -1;
                } else {
                    f97180 = (f97181 + 55) % 128;
                    b3 = 6;
                }
                break;
            case 357386522:
                if (!str.equals(m91632("藲熫쐺\uf40e壴座鮝⛛殘ၑ殘ၑ꾻杔Ý拢凙趈걚飿", 18 - MotionEvent.axisFromString("")).intern())) {
                    b3 = -1;
                } else {
                    f97180 = (f97181 + 97) % 128;
                    b3 = 3;
                }
                break;
            case 1819361677:
                if (!str.equals(m91632("橪캁袳煕\udf2b槜嗭〓謫⏯➳鬋콀얥鷻\uf6d9嬏耮➿\uf7d5", TextUtils.indexOf((CharSequence) "", '0') + 21).intern())) {
                    b3 = -1;
                } else {
                    f97180 = (f97181 + 121) % 128;
                    b3 = 1;
                }
                break;
            case 1914325723:
                if (!str.equals(m91632("\uddcf덩큔젺ⴃ杉梍㵪䈐\ue1ab쬓톎⅋옫衖\ue81e෦펮ⲏ鱨藲熫쐺\uf40e壴座鮝⛛殘ၑ殘ၑ꾻杔Ý拢凙趈걚飿", 39 - Color.blue(0)).intern())) {
                    b3 = -1;
                } else {
                    int i4 = f97180 + 123;
                    f97181 = i4 % 128;
                    if (i4 % 2 != 0) {
                        b3 = 3;
                    }
                }
                break;
            default:
                b3 = -1;
                break;
        }
        switch (b3) {
            case 0:
                return MaioAds.class;
            case 1:
            case 2:
                return AdFullscreenActivity.class;
            case 3:
            case 4:
                int i5 = f97181 + 25;
                f97180 = i5 % 128;
                if (i5 % 2 == 0) {
                    int i6 = 50 / 0;
                }
                return HtmlBasedAdActivity.class;
            case 5:
                return MaioAdsInstance.class;
            case 6:
                return MaioAdsListener.class;
            case 7:
                int i7 = f97180 + 123;
                f97181 = i7 % 128;
                if (i7 % 2 != 0) {
                    int i8 = 7 / 0;
                }
                return MaioAdsListenerInterface.class;
            default:
                return null;
        }
    }

    @Override // com.json.adqualitysdk.sdk.p209i.AbstractC13025bb
    /* JADX INFO: renamed from: ﾇ */
    public final String mo91188() {
        String sdkVersion;
        int i3 = f97181 + 9;
        f97180 = i3 % 128;
        if (i3 % 2 == 0) {
            sdkVersion = MaioAds.getSdkVersion();
            int i4 = 43 / 0;
        } else {
            sdkVersion = MaioAds.getSdkVersion();
        }
        f97181 = (f97180 + 99) % 128;
        return sdkVersion;
    }
}
