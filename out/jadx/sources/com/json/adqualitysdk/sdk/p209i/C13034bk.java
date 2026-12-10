package com.json.adqualitysdk.sdk.p209i;

import android.graphics.Color;
import android.graphics.ImageFormat;
import android.graphics.PointF;
import android.graphics.drawable.Drawable;
import android.media.AudioTrack;
import android.os.Process;
import android.text.TextUtils;
import android.util.TypedValue;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.widget.ExpandableListView;
import com.applovin.exoplayer2.common.base.Ascii;
import com.facebook.ads.AdError;
import com.facebook.ads.AdListener;
import com.facebook.ads.AdView;
import com.facebook.ads.AudienceNetworkActivity;
import com.facebook.ads.InterfaceC7041Ad;
import com.facebook.ads.InterstitialAd;
import com.facebook.ads.InterstitialAdListener;
import com.facebook.ads.NativeAd;
import com.facebook.ads.NativeAdBase;
import com.facebook.ads.NativeAdListener;
import com.facebook.ads.NativeAdView;
import com.facebook.ads.NativeBannerAd;
import com.facebook.ads.RewardedVideoAd;
import com.facebook.ads.RewardedVideoAdListener;
import com.facebook.ads.internal.DisplayAdController;
import com.facebook.ads.internal.adapters.AdAdapter;
import com.facebook.ads.internal.dynamicloading.DynamicLoader;
import com.facebook.ads.internal.dynamicloading.DynamicLoaderFactory;
import com.facebook.ads.internal.protocol.AdPlacementType;
import com.facebook.ads.internal.settings.AdSdkVersion;
import com.facebook.ads.internal.view.component.CircularProgressView;
import com.json.InterfaceC13347c3;
import com.json.mediationsdk.utils.IronSourceConstants;
import io.appmetrica.analytics.BuildConfig;
import java.io.UnsupportedEncodingException;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.WeakHashMap;
import okhttp3.internal.http2.Settings;

/* JADX INFO: renamed from: com.ironsource.adqualitysdk.sdk.i.bk */
/* JADX INFO: loaded from: classes9.dex */
public final class C13034bk extends AbstractC13025bb {

    /* JADX INFO: renamed from: ﱟ */
    private static int f97013 = 1;

    /* JADX INFO: renamed from: ﻐ */
    private static char f97014 = 0;

    /* JADX INFO: renamed from: ﻛ */
    private static long f97015 = 7354755293372219568L;

    /* JADX INFO: renamed from: ｋ */
    private static long f97016 = 126590058133420287L;

    /* JADX INFO: renamed from: ﾇ */
    private static int f97017;

    /* JADX INFO: renamed from: ﾒ */
    private static int f97018;

    /* JADX INFO: renamed from: com.ironsource.adqualitysdk.sdk.i.bk$d */
    /* JADX INFO: loaded from: classes14.dex */
    class d extends WeakHashMap<View, WeakReference<Object>> implements InterfaceC13183gy<WeakHashMap<View, WeakReference<Object>>> {

        /* JADX INFO: renamed from: ﮐ */
        private static boolean f97028 = true;

        /* JADX INFO: renamed from: ﱟ */
        private static int f97029 = 1;

        /* JADX INFO: renamed from: ﱡ */
        private static int f97030 = 0;

        /* JADX INFO: renamed from: ﻐ */
        private static char[] f97031 = {169, 188, 207, 196, 209, 192, 156, 191, 178, 198, 163, 206, 195, 168, 203, 137, 208};

        /* JADX INFO: renamed from: ﾇ */
        private static boolean f97032 = true;

        /* JADX INFO: renamed from: ﾒ */
        private static int f97033 = 91;

        /* JADX INFO: renamed from: ﻛ */
        private InterfaceC13058ch f97034;

        public d(WeakHashMap<View, WeakReference<Object>> weakHashMap, InterfaceC13058ch interfaceC13058ch) {
            super(weakHashMap);
            this.f97034 = interfaceC13058ch;
        }

        /* JADX INFO: renamed from: ﻛ */
        private WeakReference<Object> m91450(View view, WeakReference<Object> weakReference) {
            f97030 = (f97029 + 29) % 128;
            C13034bk.this.m91214(this, this.f97034, m91451(null, null, 127 - View.getDefaultSize(0, 0), "\u0083\u0091\u008f\u0090\u008f\u0082\u008e\u008d\u008c\u0082\u008b\u008a\u0082\u0086\u0089\u0088\u0087\u0086\u0085\u0084\u0083\u0082\u0081").intern(), view, weakReference);
            WeakReference<Object> weakReference2 = (WeakReference) super.put(view, weakReference);
            int i3 = f97029 + 7;
            f97030 = i3 % 128;
            if (i3 % 2 == 0) {
                return weakReference2;
            }
            throw null;
        }

        /* JADX INFO: renamed from: ｋ */
        private static String m91451(String str, int[] iArr, int i3, String str2) throws UnsupportedEncodingException {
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
                    char[] cArr2 = f97031;
                    int i4 = f97033;
                    if (f97028) {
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
                    if (f97032) {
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

        /* JADX INFO: renamed from: ﾇ */
        private WeakHashMap<View, WeakReference<Object>> m91452() {
            int i3 = f97030 + 39;
            f97029 = i3 % 128;
            if (i3 % 2 != 0) {
                return this;
            }
            throw null;
        }

        @Override // java.util.WeakHashMap, java.util.AbstractMap, java.util.Map
        public /* synthetic */ Object put(Object obj, Object obj2) {
            f97029 = (f97030 + 9) % 128;
            WeakReference<Object> weakReferenceM91450 = m91450((View) obj, (WeakReference) obj2);
            int i3 = f97029 + 65;
            f97030 = i3 % 128;
            if (i3 % 2 == 0) {
                return weakReferenceM91450;
            }
            throw null;
        }

        @Override // com.json.adqualitysdk.sdk.p209i.InterfaceC13183gy
        /* JADX INFO: renamed from: ﾒ */
        public final /* synthetic */ WeakHashMap<View, WeakReference<Object>> mo91281() {
            int i3 = f97029 + 11;
            f97030 = i3 % 128;
            if (i3 % 2 == 0) {
                return m91452();
            }
            m91452();
            throw null;
        }
    }

    public C13034bk(String str) {
        super(str);
    }

    /* JADX INFO: renamed from: ﭖ */
    private static DynamicLoader m91430() {
        int i3 = f97013 + 61;
        f97017 = i3 % 128;
        if (i3 % 2 == 0) {
            return DynamicLoaderFactory.getDynamicLoader();
        }
        DynamicLoaderFactory.getDynamicLoader();
        throw null;
    }

    /* JADX INFO: renamed from: ﭴ */
    private static String m91431() {
        f97013 = (f97017 + InterfaceC13347c3.d.b.INSTANCE_AUCTION_RESPONSE_SUCCESS) % 128;
        String strIntern = m91440("磿뜣볼ǁ", "噷\uddaf\uea59祷ꘃ亪ழ䔚ﰙ匍䲙\ue80d䦍졷\ud9a0\ud8ef櫀錉⥝㦷㠿䇢⏰幫煇豩\uedbc윈䷌퍺鞷言婧ꁀ", "\ue66c⨇龮譞", (char) (TextUtils.indexOf((CharSequence) "", '0', 0, 0) + 1), Color.rgb(0, 0, 0) + 16777216).intern();
        f97017 = (f97013 + 21) % 128;
        return strIntern;
    }

    /* JADX INFO: renamed from: ﭸ */
    private static String m91432() {
        int i3 = f97017 + 57;
        f97013 = i3 % 128;
        int i4 = i3 % 2;
        long globalActionKeyTimeout = ViewConfiguration.getGlobalActionKeyTimeout();
        return m91439("\udd13죀팊쇲\udd65젙툏쎕\udf87쯉흚앇", i4 == 0 ? (globalActionKeyTimeout > 1L ? 1 : (globalActionKeyTimeout == 1L ? 0 : -1)) * (-1) : (globalActionKeyTimeout > 0L ? 1 : (globalActionKeyTimeout == 0L ? 0 : -1)) - 1).intern();
    }

    /* JADX INFO: renamed from: ﮌ */
    static /* synthetic */ DynamicLoader m91433() {
        f97013 = (f97017 + 51) % 128;
        DynamicLoader dynamicLoaderM91430 = m91430();
        int i3 = f97017 + 35;
        f97013 = i3 % 128;
        if (i3 % 2 == 0) {
            int i4 = 75 / 0;
        }
        return dynamicLoaderM91430;
    }

    /* JADX INFO: renamed from: ﮐ */
    static /* synthetic */ String m91434() {
        int i3 = f97017 + 67;
        f97013 = i3 % 128;
        if (i3 % 2 != 0) {
            return m91432();
        }
        m91432();
        throw null;
    }

    /* JADX INFO: renamed from: ﱡ */
    static /* synthetic */ String m91435() {
        f97013 = (f97017 + 75) % 128;
        String strM91431 = m91431();
        int i3 = f97017 + 77;
        f97013 = i3 % 128;
        if (i3 % 2 != 0) {
            return strM91431;
        }
        throw null;
    }

    /* JADX INFO: renamed from: ﻐ */
    static /* synthetic */ AdPlacementType m91436(AdAdapter adAdapter) {
        f97013 = (f97017 + 99) % 128;
        AdPlacementType adPlacementTypeM91446 = m91446(adAdapter);
        int i3 = f97013 + 95;
        f97017 = i3 % 128;
        if (i3 % 2 == 0) {
            return adPlacementTypeM91446;
        }
        throw null;
    }

    /* JADX INFO: renamed from: ﻐ */
    private static void m91437(InterstitialAd interstitialAd, InterstitialAdListener interstitialAdListener) {
        int i3 = f97017 + 99;
        f97013 = i3 % 128;
        int i4 = i3 % 2;
        interstitialAd.setAdListener(interstitialAdListener);
        if (i4 == 0) {
            throw null;
        }
        f97013 = (f97017 + BuildConfig.API_LEVEL) % 128;
    }

    /* JADX INFO: renamed from: ﻛ */
    static /* synthetic */ String m91438(AdView adView) {
        int i3 = f97017 + 59;
        f97013 = i3 % 128;
        if (i3 % 2 == 0) {
            m91443(adView);
            throw null;
        }
        String strM91443 = m91443(adView);
        int i4 = f97013 + 75;
        f97017 = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 3 / 0;
        }
        return strM91443;
    }

    /* JADX INFO: renamed from: ﻛ */
    private static String m91439(String str, int i3) {
        String str2;
        Object charArray = str;
        if (str != null) {
            charArray = str.toCharArray();
        }
        char[] cArr = (char[]) charArray;
        synchronized (C13212i.f98522) {
            try {
                char[] cArrM92874 = C13212i.m92874(f97015, cArr, i3);
                C13212i.f98521 = 4;
                while (true) {
                    int i4 = C13212i.f98521;
                    if (i4 < cArrM92874.length) {
                        C13212i.f98520 = i4 - 4;
                        int i5 = C13212i.f98521;
                        cArrM92874[i5] = (char) (((long) (cArrM92874[i5] ^ cArrM92874[i5 % 4])) ^ (((long) C13212i.f98520) * f97015));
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

    /* JADX INFO: renamed from: ﻛ */
    private static String m91440(String str, String str2, String str3, char c3, int i3) {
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
                        cArr6[i8] = (char) (((((long) (c5 ^ cArr2[i8])) ^ f97016) ^ ((long) f97018)) ^ ((long) f97014));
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

    /* JADX INFO: renamed from: ﻛ */
    static /* synthetic */ WeakHashMap m91441(C13034bk c13034bk, WeakHashMap weakHashMap, InterfaceC13058ch interfaceC13058ch) {
        f97013 = (f97017 + 69) % 128;
        WeakHashMap<View, WeakReference<Object>> weakHashMapM91444 = c13034bk.m91444((WeakHashMap<View, WeakReference<Object>>) weakHashMap, interfaceC13058ch);
        int i3 = f97017 + 117;
        f97013 = i3 % 128;
        if (i3 % 2 != 0) {
            return weakHashMapM91444;
        }
        throw null;
    }

    /* JADX INFO: renamed from: ﻛ */
    static /* synthetic */ void m91442(AdView adView, AdListener adListener) {
        f97017 = (f97013 + 39) % 128;
        m91448(adView, adListener);
        f97017 = (f97013 + 107) % 128;
    }

    /* JADX INFO: renamed from: ｋ */
    private static String m91443(AdView adView) {
        int i3 = f97013 + 83;
        f97017 = i3 % 128;
        if (i3 % 2 == 0) {
            return adView.getPlacementId();
        }
        adView.getPlacementId();
        throw null;
    }

    /* JADX INFO: renamed from: ｋ */
    private WeakHashMap<View, WeakReference<Object>> m91444(WeakHashMap<View, WeakReference<Object>> weakHashMap, InterfaceC13058ch interfaceC13058ch) {
        d dVar = new d(weakHashMap, interfaceC13058ch);
        f97013 = (f97017 + 43) % 128;
        return dVar;
    }

    /* JADX INFO: renamed from: ｋ */
    static /* synthetic */ void m91445(InterstitialAd interstitialAd, InterstitialAdListener interstitialAdListener) {
        f97013 = (f97017 + 53) % 128;
        m91437(interstitialAd, interstitialAdListener);
        int i3 = f97013 + 45;
        f97017 = i3 % 128;
        if (i3 % 2 != 0) {
            int i4 = 24 / 0;
        }
    }

    /* JADX INFO: renamed from: ﾇ */
    private static AdPlacementType m91446(AdAdapter adAdapter) {
        f97013 = (f97017 + BuildConfig.API_LEVEL) % 128;
        AdPlacementType placementType = adAdapter.getPlacementType();
        f97013 = (f97017 + 1) % 128;
        return placementType;
    }

    /* JADX INFO: renamed from: ﾇ */
    private static String m91447(InterfaceC7041Ad interfaceC7041Ad) {
        f97017 = (f97013 + 37) % 128;
        String placementId = interfaceC7041Ad.getPlacementId();
        f97017 = (f97013 + 89) % 128;
        return placementId;
    }

    /* JADX INFO: renamed from: ﾇ */
    private static void m91448(AdView adView, AdListener adListener) {
        f97017 = (f97013 + 59) % 128;
        adView.setAdListener(adListener);
        int i3 = f97013 + 107;
        f97017 = i3 % 128;
        if (i3 % 2 != 0) {
            throw null;
        }
    }

    /* JADX INFO: renamed from: ﾒ */
    static /* synthetic */ String m91449(InterfaceC7041Ad interfaceC7041Ad) {
        f97013 = (f97017 + 41) % 128;
        String strM91447 = m91447(interfaceC7041Ad);
        f97013 = (f97017 + InterfaceC13347c3.d.b.INSTANCE_AUCTION_RESPONSE_SUCCESS) % 128;
        return strM91447;
    }

    @Override // com.json.adqualitysdk.sdk.p209i.AbstractC13025bb
    /* JADX INFO: renamed from: ﻐ */
    final Map<String, AbstractC13025bb.a> mo91186() {
        HashMap map = new HashMap();
        map.put(m91439("寽鶂扔塙定鵗捀娙契麓昗峬帐鯗據徽叴锖殲剻傒陟湵唭噫鎛洑埾", View.MeasureSpec.getMode(0)).intern(), new AbstractC13025bb.a() { // from class: com.ironsource.adqualitysdk.sdk.i.bk.4
            @Override // com.json.adqualitysdk.sdk.p209i.AbstractC13025bb.a
            /* JADX INFO: renamed from: ﾇ */
            public final Object mo91217(List<Object> list, InterfaceC13058ch interfaceC13058ch) {
                return C13034bk.m91438((AdView) list.get(0));
            }
        });
        map.put(m91440("磿뜣볼ǁ", "℁⹕ﳧ\uf086䱦\ue921⿒ﰨ\uedfd䁐\ud8af븉㾓㛥슩盆䴾凛鬕茯", "견뛧ﱺ楢", (char) (ViewConfiguration.getPressedStateDuration() >> 16), (-1) - MotionEvent.axisFromString("")).intern(), new AbstractC13025bb.a() { // from class: com.ironsource.adqualitysdk.sdk.i.bk.2
            @Override // com.json.adqualitysdk.sdk.p209i.AbstractC13025bb.a
            /* JADX INFO: renamed from: ﾇ */
            public final Object mo91217(List<Object> list, InterfaceC13058ch interfaceC13058ch) {
                return C13034bk.m91449((InterfaceC7041Ad) list.get(0));
            }
        });
        map.put(m91440("磿뜣볼ǁ", "捼眿꿄殳ꮖ钲ꁑ擝龨蘢ҵ䉓뗐", "憛\uf452댶鮜", (char) (40114 - TextUtils.lastIndexOf("", '0')), 921981537 - (ViewConfiguration.getMinimumFlingVelocity() >> 16)).intern(), new AbstractC13025bb.a() { // from class: com.ironsource.adqualitysdk.sdk.i.bk.3
            @Override // com.json.adqualitysdk.sdk.p209i.AbstractC13025bb.a
            /* JADX INFO: renamed from: ﾇ */
            public final Object mo91217(List<Object> list, InterfaceC13058ch interfaceC13058ch) {
                C13034bk.m91442((AdView) list.get(0), (AdListener) list.get(1));
                return null;
            }
        });
        map.put(m91440("磿뜣볼ǁ", "㗢碊䭉ἥ敃尺\u0fed꿨\ue601ೢᄎ\uea1e鶁鱽▽ὀ篳鐛✽虜赴煁ᬨ昧ꄬ쾝\ued03\ue35e忬ҥ䒋퇙뉵௭蕊ꘟ\uf873", "\udfa4엎䇛罈", (char) ((-1) - ImageFormat.getBitsPerPixel(0)), (-607793441) - (ViewConfiguration.getFadingEdgeLength() >> 16)).intern(), new AbstractC13025bb.a() { // from class: com.ironsource.adqualitysdk.sdk.i.bk.5
            @Override // com.json.adqualitysdk.sdk.p209i.AbstractC13025bb.a
            /* JADX INFO: renamed from: ﾇ */
            public final Object mo91217(List<Object> list, InterfaceC13058ch interfaceC13058ch) {
                return C13034bk.m91434();
            }
        });
        map.put(m91439("ɳ떮ൗ\uea3eȔ땻ృ\ue86fÆ뚺ञ\uee8bޝ돽\u0bd2\uede0\u0a56봪Ҁ\ue001ँ빵Ŷ\ue74d࿇뮷ȁ\ue587ኇꓧᳲ\uf8c0ᅗꘝᦖ＜ᐗꍓᩖ\uf25c\u1ad8겫ᜇ\uf0a5ᦖꧧ", ExpandableListView.getPackedPositionGroup(0L)).intern(), new AbstractC13025bb.a() { // from class: com.ironsource.adqualitysdk.sdk.i.bk.1
            @Override // com.json.adqualitysdk.sdk.p209i.AbstractC13025bb.a
            /* JADX INFO: renamed from: ﾇ */
            public final Object mo91217(List<Object> list, InterfaceC13058ch interfaceC13058ch) {
                return C13034bk.m91435();
            }
        });
        map.put(m91439("遃烝\ud8c3첕逰瀈\ud9d7컌鋭珙\udc86젷閰皙\ude4a쭱顢硁턢욡鬏笄퓐쇱鷦练힆쌷", View.resolveSizeAndState(0, 0, 0)).intern(), new AbstractC13025bb.a() { // from class: com.ironsource.adqualitysdk.sdk.i.bk.7
            @Override // com.json.adqualitysdk.sdk.p209i.AbstractC13025bb.a
            /* JADX INFO: renamed from: ﾇ */
            public final Object mo91217(List<Object> list, InterfaceC13058ch interfaceC13058ch) {
                C13034bk.m91445((InterstitialAd) list.get(0), (InterstitialAdListener) list.get(1));
                return null;
            }
        });
        map.put(m91439("\uef74Ņ켭\ue8aa\uef13Ɛ츹\ueafe\uedcdɛ쭬\uec17\uea9dܖ즁\uef55\ue755\u09d1웨\ue288", Color.red(0)).intern(), new AbstractC13025bb.a() { // from class: com.ironsource.adqualitysdk.sdk.i.bk.10
            @Override // com.json.adqualitysdk.sdk.p209i.AbstractC13025bb.a
            /* JADX INFO: renamed from: ﾇ */
            public final Object mo91217(List<Object> list, InterfaceC13058ch interfaceC13058ch) {
                return C13034bk.m91433();
            }
        });
        map.put(m91439("\uf1c1哖Ⱒ멵\uf1a6吃ⴶ렵\uf36d埇⡡뻀\uf42c劃⪬붑崙屟◲끀", (-1) - ImageFormat.getBitsPerPixel(0)).intern(), new AbstractC13025bb.a() { // from class: com.ironsource.adqualitysdk.sdk.i.bk.6
            @Override // com.json.adqualitysdk.sdk.p209i.AbstractC13025bb.a
            /* JADX INFO: renamed from: ﾇ */
            public final Object mo91217(List<Object> list, InterfaceC13058ch interfaceC13058ch) {
                return C13034bk.m91436((AdAdapter) list.get(0));
            }
        });
        map.put(m91439("㴲쁇効숯㵑삅厼쁞㾆썒囍욽㣼옖吭엖㔄죒存젛㙥쮒庸코ズ칖巪춗ⷿ턖䌩", View.MeasureSpec.makeMeasureSpec(0, 0)).intern(), new AbstractC13025bb.a() { // from class: com.ironsource.adqualitysdk.sdk.i.bk.8
            @Override // com.json.adqualitysdk.sdk.p209i.AbstractC13025bb.a
            /* JADX INFO: renamed from: ﾇ */
            public final Object mo91217(List<Object> list, InterfaceC13058ch interfaceC13058ch) {
                return C13034bk.m91441(C13034bk.this, (WeakHashMap) list.get(0), interfaceC13058ch);
            }
        });
        int i3 = f97017 + 41;
        f97013 = i3 % 128;
        if (i3 % 2 == 0) {
            int i4 = 69 / 0;
        }
        return map;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:100:0x0345 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:102:0x0348 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:104:0x034b A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:106:0x034e A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:108:0x0351 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:10:0x003a  */
    /* JADX WARN: Code duplicated, block: B:110:0x0354 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:112:0x0357 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:114:0x035a A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:116:0x035d A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:118:0x0360 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:120:0x0363 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:122:0x0366 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:124:0x0369 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:126:0x036c A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:128:0x036f A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:12:0x004e  */
    /* JADX WARN: Code duplicated, block: B:130:0x0372 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:132:0x0375 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:134:0x0378 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:136:0x037b A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:138:0x037e A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:13:0x005a  */
    /* JADX WARN: Code duplicated, block: B:15:0x006f  */
    /* JADX WARN: Code duplicated, block: B:16:0x0073  */
    /* JADX WARN: Code duplicated, block: B:18:0x0088  */
    /* JADX WARN: Code duplicated, block: B:19:0x008c  */
    /* JADX WARN: Code duplicated, block: B:21:0x00a2  */
    /* JADX WARN: Code duplicated, block: B:22:0x00ad  */
    /* JADX WARN: Code duplicated, block: B:24:0x00cc  */
    /* JADX WARN: Code duplicated, block: B:25:0x00cf  */
    /* JADX WARN: Code duplicated, block: B:27:0x00e4  */
    /* JADX WARN: Code duplicated, block: B:28:0x00e8  */
    /* JADX WARN: Code duplicated, block: B:30:0x00fc  */
    /* JADX WARN: Code duplicated, block: B:31:0x00ff  */
    /* JADX WARN: Code duplicated, block: B:33:0x0120  */
    /* JADX WARN: Code duplicated, block: B:34:0x0124  */
    /* JADX WARN: Code duplicated, block: B:36:0x0138  */
    /* JADX WARN: Code duplicated, block: B:37:0x0143  */
    /* JADX WARN: Code duplicated, block: B:39:0x0158  */
    /* JADX WARN: Code duplicated, block: B:41:0x0162  */
    /* JADX WARN: Code duplicated, block: B:42:0x0166  */
    /* JADX WARN: Code duplicated, block: B:43:0x0169  */
    /* JADX WARN: Code duplicated, block: B:45:0x018a  */
    /* JADX WARN: Code duplicated, block: B:46:0x018e  */
    /* JADX WARN: Code duplicated, block: B:49:0x01b1  */
    /* JADX WARN: Code duplicated, block: B:52:0x01c9  */
    /* JADX WARN: Code duplicated, block: B:54:0x01d4  */
    /* JADX WARN: Code duplicated, block: B:55:0x01d8  */
    /* JADX WARN: Code duplicated, block: B:56:0x01dc  */
    /* JADX WARN: Code duplicated, block: B:58:0x01f1  */
    /* JADX WARN: Code duplicated, block: B:59:0x01f5  */
    /* JADX WARN: Code duplicated, block: B:61:0x021a  */
    /* JADX WARN: Code duplicated, block: B:63:0x0225  */
    /* JADX WARN: Code duplicated, block: B:64:0x0229  */
    /* JADX WARN: Code duplicated, block: B:65:0x022c  */
    /* JADX WARN: Code duplicated, block: B:67:0x024d  */
    /* JADX WARN: Code duplicated, block: B:68:0x0258  */
    /* JADX WARN: Code duplicated, block: B:70:0x026d  */
    /* JADX WARN: Code duplicated, block: B:71:0x0271  */
    /* JADX WARN: Code duplicated, block: B:73:0x028e  */
    /* JADX WARN: Code duplicated, block: B:74:0x0292  */
    /* JADX WARN: Code duplicated, block: B:76:0x02af  */
    /* JADX WARN: Code duplicated, block: B:78:0x02ba  */
    /* JADX WARN: Code duplicated, block: B:79:0x02be  */
    /* JADX WARN: Code duplicated, block: B:80:0x02c2  */
    /* JADX WARN: Code duplicated, block: B:82:0x02d6  */
    /* JADX WARN: Code duplicated, block: B:85:0x02e2  */
    /* JADX WARN: Code duplicated, block: B:86:0x02e5  */
    /* JADX WARN: Code duplicated, block: B:88:0x0308  */
    /* JADX WARN: Code duplicated, block: B:89:0x030b  */
    /* JADX WARN: Code duplicated, block: B:91:0x0320  */
    /* JADX WARN: Code duplicated, block: B:92:0x0323  */
    /* JADX WARN: Code duplicated, block: B:94:0x0339  */
    /* JADX WARN: Code duplicated, block: B:96:0x033e A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:98:0x0340  */
    @Override // com.json.adqualitysdk.sdk.p209i.AbstractC13025bb
    /* JADX INFO: renamed from: ﾇ */
    final Class mo91187(String str) {
        int i3;
        int i4;
        int i5;
        int i6;
        int i7;
        int i8 = f97013 + 55;
        f97017 = i8 % 128;
        byte b3 = 2;
        if (i8 % 2 == 0) {
            switch (str.hashCode()) {
                case -2107186802:
                    if (str.equals(m91439("\ud854䖞쿹\ud9bc\ud81a䕏컭\udbc5\udae2䚋쮘\udd08\udd98䏇쥪\ude58큱䴀옼펞", (ExpandableListView.getPackedPositionForGroup(0) > 0L ? 1 : (ExpandableListView.getPackedPositionForGroup(0) == 0L ? 0 : -1))).intern())) {
                        b3 = 19;
                    }
                    break;
                case -1585374524:
                    if (str.equals(m91439("뮦縺뀚ᶜ믴绯넍῭뤔紮둟ᤨ빰硣뚞ᩩ뎉皋맞ក냏痹밎ჩ똈瀯뽈", ViewConfiguration.getScrollBarSize() >> 8).intern())) {
                        b3 = 10;
                    }
                    break;
                case -1513928064:
                    if (str.equals(m91440("磿뜣볼ǁ", "꿞쑃뇙\ue1e5罥蟑옅ꇘᘙ퇑֙砙䪔\uf149솠纇ꇉ낵\ue124᪰갪춅郪努폺躎䡩⡔輼☘⽏䩦馾\ufb0aⷖ튲\udf5dᙞ⌑칹", "\uebc5煯ᗤ埢", (char) (57877 - View.MeasureSpec.makeMeasureSpec(0, 0)), (AudioTrack.getMaxVolume() > 0.0f ? 1 : (AudioTrack.getMaxVolume() == 0.0f ? 0 : -1)) - 1).intern())) {
                        b3 = Ascii.f52480CR;
                    }
                    break;
                case -1256969519:
                    if (str.equals(m91439("樄㵵ዖ韬橇㶬Ꮔ閟梱㹩ᚗ鍎濔㬷ᑙ逛戶㗠ᬅ鷏慒㚬ồ骋", View.getDefaultSize(0, 0)).intern())) {
                        i3 = f97017 + 1;
                        f97013 = i3 % 128;
                        if (i3 % 2 == 0) {
                            b3 = Ascii.DC4;
                        } else {
                            b3 = Ascii.DC2;
                        }
                    }
                    break;
                case -501313640:
                    if (str.equals(m91440("磿뜣볼ǁ", "\uf0fb뢶\uf0fd郹遲鮞靇䐭\uf55e\ueba2쀤瓕\ude81甀Ⴆ㡖ꙗ卭ܳ擔", "㼠臷⒫썣", (char) View.getDefaultSize(0, 0), (ExpandableListView.getPackedPositionForGroup(0) > 0L ? 1 : (ExpandableListView.getPackedPositionForGroup(0) == 0L ? 0 : -1))).intern())) {
                        i4 = f97013 + 97;
                        f97017 = i4 % 128;
                        if (i4 % 2 != 0) {
                            b3 = Ascii.f52490SO;
                        } else {
                            b3 = 47;
                        }
                    }
                    break;
                case -498709917:
                    if (str.equals(m91440("磿뜣볼ǁ", "ퟺ⥄횫ｦ歴풾ꔍ苒肜䳲褾赦⌬뮦玪뭂䋖\uf0d4פֿ얆\ufbd1\ue707", "\uee2c\udaf5췀僜", (char) TextUtils.indexOf("", "", 0, 0), (Process.getThreadPriority(0) + 20) >> 6).intern())) {
                        b3 = 8;
                    }
                    break;
                case -105717264:
                    if (str.equals(m91439("ꛚᩇ\uecfb\uf4a1Ꚉ᪒\uedec\uf6d0ꑨᥓ\ue8be\uf015ꌌᰞ\uea7f\uf354껵ዶ\ue53f", ViewConfiguration.getMinimumFlingVelocity() >> 16).intern())) {
                        b3 = Ascii.f52493VT;
                    }
                    break;
                case IronSourceConstants.IS_CALLBACK_AD_INFO_CHANGED /* 2115 */:
                    if (str.equals(m91440("磿뜣볼ǁ", "ᗎ籝", "丧ᮢ쒛릃", (char) ((TypedValue.complexToFraction(0, 0.0f, 0.0f) > 0.0f ? 1 : (TypedValue.complexToFraction(0, 0.0f, 0.0f) == 0.0f ? 0 : -1)) + 33732), ExpandableListView.getPackedPositionType(0L)).intern())) {
                        f97013 = (f97017 + 81) % 128;
                        b3 = 0;
                    }
                    break;
                case 289409084:
                    if (str.equals(m91440("磿뜣볼ǁ", "첥⢆輸绵⨷芛鏞蝏刽폡ﯭ캊⇲푷\ue68b", "쿐돈ꃦ⛧", (char) ((ViewConfiguration.getFadingEdgeLength() >> 16) + 59296), (ViewConfiguration.getKeyRepeatDelay() >> 16) - 424425265).intern())) {
                        i5 = f97017 + InterfaceC13347c3.d.b.INSTANCE_SUCCESSFUL_RECOVERY_ERROR;
                        f97013 = i5 % 128;
                        if (i5 % 2 == 0) {
                            b3 = 6;
                        } else {
                            b3 = 78;
                        }
                    }
                    break;
                case 320151695:
                    if (str.equals(m91439("ꝛ残痊㜵꜒歕瓞㕀ꗩ梈熞㎌ꊯ淒獋ド꽚挟", TextUtils.indexOf((CharSequence) "", '0') + 1).intern())) {
                        b3 = 9;
                    }
                    break;
                case 435867927:
                    if (!str.equals(m91439("㈷ﵩ栢좒㉻ﶶ椡쫣゛﹛汰찭㟖\ufb3d溡콣㨄\uf5ed懏슣㥙\uf6b8搥엧㾅", (PointF.length(0.0f, 0.0f) > 0.0f ? 1 : (PointF.length(0.0f, 0.0f) == 0.0f ? 0 : -1))).intern())) {
                        i6 = f97017 + 79;
                        f97013 = i6 % 128;
                        if (i6 % 2 == 0) {
                            b3 = Ascii.SYN;
                        } else {
                            b3 = 99;
                        }
                        break;
                    }
                    break;
                case 488344453:
                    if (!str.equals(m91440("磿뜣볼ǁ", "갹㉌隇ꈨ㥓ꆰ⛆", "ⱛ\ue62b甫飢", (char) TextUtils.indexOf("", "", 0, 0), (AudioTrack.getMaxVolume() > 0.0f ? 1 : (AudioTrack.getMaxVolume() == 0.0f ? 0 : -1)) + 736504619).intern())) {
                    }
                    break;
                case 535330969:
                    if (str.equals(m91440("磿뜣볼ǁ", "\ueff2ꝿ㸃낐⯥\udd87뫣څཊ畡\u17df핲牼춟ᮖ扎⬡飶屯\uf8db嶍שׁ\ud899", "衉ኴ䌮ﯰ", (char) ((-1) - TextUtils.indexOf((CharSequence) "", '0', 0, 0)), 772977800 - TextUtils.getOffsetAfter("", 0)).intern())) {
                        b3 = Ascii.f52482FF;
                    }
                    break;
                case 553704929:
                    if (str.equals(m91439("듗銘馒䡍뒓鉁颁䨭뙻醉鷋䳜넳铫鼝侳볣騚遝䉱뾻饍門", ViewConfiguration.getScrollBarSize() >> 8).intern())) {
                        i7 = f97013 + 17;
                        f97017 = i7 % 128;
                        if (i7 % 2 != 0) {
                            b3 = 7;
                        } else {
                            b3 = 118;
                        }
                    }
                    break;
                case 1165508119:
                    if (str.equals(m91439("䔵龋㠿哂䕴齟㤓嚻䞆鲏㱺偼䃐駉", KeyEvent.keyCodeFromString("")).intern())) {
                        f97017 = (f97013 + 79) % 128;
                        b3 = 3;
                    }
                    break;
                case 1237162638:
                    if (str.equals(m91440("磿뜣볼ǁ", "嵵陚\uebb8虊⑼尛䦟뜉镐전គ湔롞肀韤誧毘\ue1e8崔숧㉍", "鿟ꋒᶬ햖", (char) (ViewConfiguration.getDoubleTapTimeout() >> 16), (ViewConfiguration.getKeyRepeatDelay() >> 16) - 1398615393).intern())) {
                        b3 = Ascii.NAK;
                    }
                    break;
                case 1476063628:
                    if (str.equals(m91439("\uf341Ɋ陼\ueb57\uf300ʞ靝\ue923\uf1e0Ŋ鈨\uefe2\uf6b3", Color.green(0)).intern())) {
                        b3 = 1;
                    }
                    break;
                case 1838933446:
                    if (str.equals(m91439("ꥳګ祽\udd09ꤽٺ硩\udf70ꯅ־紟\ud9b8겝õ翸\udaebꅲ฿", TextUtils.indexOf((CharSequence) "", '0', 0, 0) + 1).intern())) {
                        b3 = Ascii.DLE;
                    }
                    break;
                case 1908493505:
                    if (str.equals(m91440("磿뜣볼ǁ", "춧\u0ec7竸닰粚驤\udd17숄炙ܐ⌰㗇촃\uf186뒐紌\udc8aể䲫暏짩䈡♄", "\uf8fbꪜ차\ue79e", (char) Color.green(0), 682269943 - TextUtils.lastIndexOf("", '0', 0, 0)).intern())) {
                        b3 = 5;
                    }
                    break;
                case 1955913096:
                    if (str.equals(m91439("敻撇珄턉攺摓狲퍰柞枀", (Process.getThreadPriority(0) + 20) >> 6).intern())) {
                        f97017 = (f97013 + 43) % 128;
                        b3 = 4;
                    }
                    break;
                case 2035065003:
                    if (str.equals(m91439("\uf82c㩓맙䷗\uf862㪂룍侮漢㥆붸䥣\ufdee㰂뽊䨢", ViewConfiguration.getTouchSlop() >> 8).intern())) {
                        b3 = Ascii.f52489SI;
                    }
                    break;
                case 2035668095:
                    if (str.equals(m91439("鶢횁袥垌鷬홐覱嗵鼔햔賄匸顴탘踠偫", ViewConfiguration.getScrollDefaultDelay() >> 16).intern())) {
                        b3 = Ascii.DC2;
                    }
                    break;
                case 2110329530:
                    if (str.equals(m91439("ᒇ\uebaa\ue52b頺ᓉ\ueb7b\ue43f驃ᘱ\ue8bf\ue14a鲎", Drawable.resolveOpacity(0, 0)).intern())) {
                        f97013 = (f97017 + 77) % 128;
                        b3 = 17;
                    }
                    break;
            }
            switch (b3) {
                case 0:
                    return InterfaceC7041Ad.class;
                case 1:
                    return AdAdapter.class;
                case 2:
                    return AdError.class;
                case 3:
                    return AdListener.class;
                case 4:
                case 5:
                    return AdView.class;
                case 6:
                    return AdPlacementType.class;
                case 7:
                    return DisplayAdController.class;
                case 8:
                    return InterstitialAdListener.class;
                case 9:
                    return InterstitialAd.class;
                case 10:
                    return RewardedVideoAdListener.class;
                case 11:
                    return RewardedVideoAd.class;
                case 12:
                case 13:
                    return AudienceNetworkActivity.class;
                case 14:
                    return DynamicLoaderFactory.class;
                case 15:
                    return NativeAdBase.class;
                case 16:
                    return NativeBannerAd.class;
                case 17:
                    return NativeAd.class;
                case 18:
                    return NativeAdView.class;
                case 19:
                    return NativeAdListener.class;
                case 20:
                    return CircularProgressView.class;
                case 21:
                    return d.class;
                case 22:
                    return C13010an.m90954();
                default:
                    return null;
            }
        }
        int i9 = 42 / 0;
        switch (str.hashCode()) {
            case -2107186802:
                if (str.equals(m91439("\ud854䖞쿹\ud9bc\ud81a䕏컭\udbc5\udae2䚋쮘\udd08\udd98䏇쥪\ude58큱䴀옼펞", (ExpandableListView.getPackedPositionForGroup(0) > 0L ? 1 : (ExpandableListView.getPackedPositionForGroup(0) == 0L ? 0 : -1))).intern())) {
                    b3 = 19;
                }
                break;
            case -1585374524:
                if (str.equals(m91439("뮦縺뀚ᶜ믴绯넍῭뤔紮둟ᤨ빰硣뚞ᩩ뎉皋맞ក냏痹밎ჩ똈瀯뽈", ViewConfiguration.getScrollBarSize() >> 8).intern())) {
                    b3 = 10;
                }
                break;
            case -1513928064:
                if (str.equals(m91440("磿뜣볼ǁ", "꿞쑃뇙\ue1e5罥蟑옅ꇘᘙ퇑֙砙䪔\uf149솠纇ꇉ낵\ue124᪰갪춅郪努폺躎䡩⡔輼☘⽏䩦馾\ufb0aⷖ튲\udf5dᙞ⌑칹", "\uebc5煯ᗤ埢", (char) (57877 - View.MeasureSpec.makeMeasureSpec(0, 0)), (AudioTrack.getMaxVolume() > 0.0f ? 1 : (AudioTrack.getMaxVolume() == 0.0f ? 0 : -1)) - 1).intern())) {
                    b3 = Ascii.f52480CR;
                }
                break;
            case -1256969519:
                if (str.equals(m91439("樄㵵ዖ韬橇㶬Ꮔ閟梱㹩ᚗ鍎濔㬷ᑙ逛戶㗠ᬅ鷏慒㚬ồ骋", View.getDefaultSize(0, 0)).intern())) {
                    i3 = f97017 + 1;
                    f97013 = i3 % 128;
                    if (i3 % 2 == 0) {
                        b3 = Ascii.DC4;
                    } else {
                        b3 = Ascii.DC2;
                    }
                }
                break;
            case -501313640:
                if (str.equals(m91440("磿뜣볼ǁ", "\uf0fb뢶\uf0fd郹遲鮞靇䐭\uf55e\ueba2쀤瓕\ude81甀Ⴆ㡖ꙗ卭ܳ擔", "㼠臷⒫썣", (char) View.getDefaultSize(0, 0), (ExpandableListView.getPackedPositionForGroup(0) > 0L ? 1 : (ExpandableListView.getPackedPositionForGroup(0) == 0L ? 0 : -1))).intern())) {
                    i4 = f97013 + 97;
                    f97017 = i4 % 128;
                    if (i4 % 2 != 0) {
                        b3 = Ascii.f52490SO;
                    } else {
                        b3 = 47;
                    }
                }
                break;
            case -498709917:
                if (str.equals(m91440("磿뜣볼ǁ", "ퟺ⥄횫ｦ歴풾ꔍ苒肜䳲褾赦⌬뮦玪뭂䋖\uf0d4פֿ얆\ufbd1\ue707", "\uee2c\udaf5췀僜", (char) TextUtils.indexOf("", "", 0, 0), (Process.getThreadPriority(0) + 20) >> 6).intern())) {
                    b3 = 8;
                }
                break;
            case -105717264:
                if (str.equals(m91439("ꛚᩇ\uecfb\uf4a1Ꚉ᪒\uedec\uf6d0ꑨᥓ\ue8be\uf015ꌌᰞ\uea7f\uf354껵ዶ\ue53f", ViewConfiguration.getMinimumFlingVelocity() >> 16).intern())) {
                    b3 = Ascii.f52493VT;
                }
                break;
            case IronSourceConstants.IS_CALLBACK_AD_INFO_CHANGED /* 2115 */:
                if (str.equals(m91440("磿뜣볼ǁ", "ᗎ籝", "丧ᮢ쒛릃", (char) ((TypedValue.complexToFraction(0, 0.0f, 0.0f) > 0.0f ? 1 : (TypedValue.complexToFraction(0, 0.0f, 0.0f) == 0.0f ? 0 : -1)) + 33732), ExpandableListView.getPackedPositionType(0L)).intern())) {
                    f97013 = (f97017 + 81) % 128;
                    b3 = 0;
                }
                break;
            case 289409084:
                if (str.equals(m91440("磿뜣볼ǁ", "첥⢆輸绵⨷芛鏞蝏刽폡ﯭ캊⇲푷\ue68b", "쿐돈ꃦ⛧", (char) ((ViewConfiguration.getFadingEdgeLength() >> 16) + 59296), (ViewConfiguration.getKeyRepeatDelay() >> 16) - 424425265).intern())) {
                    i5 = f97017 + InterfaceC13347c3.d.b.INSTANCE_SUCCESSFUL_RECOVERY_ERROR;
                    f97013 = i5 % 128;
                    if (i5 % 2 == 0) {
                        b3 = 6;
                    } else {
                        b3 = 78;
                    }
                }
                break;
            case 320151695:
                if (str.equals(m91439("ꝛ残痊㜵꜒歕瓞㕀ꗩ梈熞㎌ꊯ淒獋ド꽚挟", TextUtils.indexOf((CharSequence) "", '0') + 1).intern())) {
                    b3 = 9;
                }
                break;
            case 435867927:
                if (!str.equals(m91439("㈷ﵩ栢좒㉻ﶶ椡쫣゛﹛汰찭㟖\ufb3d溡콣㨄\uf5ed懏슣㥙\uf6b8搥엧㾅", (PointF.length(0.0f, 0.0f) > 0.0f ? 1 : (PointF.length(0.0f, 0.0f) == 0.0f ? 0 : -1))).intern())) {
                    i6 = f97017 + 79;
                    f97013 = i6 % 128;
                    if (i6 % 2 == 0) {
                        b3 = Ascii.SYN;
                    } else {
                        b3 = 99;
                    }
                    break;
                }
                break;
            case 488344453:
                if (!str.equals(m91440("磿뜣볼ǁ", "갹㉌隇ꈨ㥓ꆰ⛆", "ⱛ\ue62b甫飢", (char) TextUtils.indexOf("", "", 0, 0), (AudioTrack.getMaxVolume() > 0.0f ? 1 : (AudioTrack.getMaxVolume() == 0.0f ? 0 : -1)) + 736504619).intern())) {
                }
                break;
            case 535330969:
                if (str.equals(m91440("磿뜣볼ǁ", "\ueff2ꝿ㸃낐⯥\udd87뫣څཊ畡\u17df핲牼춟ᮖ扎⬡飶屯\uf8db嶍שׁ\ud899", "衉ኴ䌮ﯰ", (char) ((-1) - TextUtils.indexOf((CharSequence) "", '0', 0, 0)), 772977800 - TextUtils.getOffsetAfter("", 0)).intern())) {
                    b3 = Ascii.f52482FF;
                }
                break;
            case 553704929:
                if (str.equals(m91439("듗銘馒䡍뒓鉁颁䨭뙻醉鷋䳜넳铫鼝侳볣騚遝䉱뾻饍門", ViewConfiguration.getScrollBarSize() >> 8).intern())) {
                    i7 = f97013 + 17;
                    f97017 = i7 % 128;
                    if (i7 % 2 != 0) {
                        b3 = 7;
                    } else {
                        b3 = 118;
                    }
                }
                break;
            case 1165508119:
                if (str.equals(m91439("䔵龋㠿哂䕴齟㤓嚻䞆鲏㱺偼䃐駉", KeyEvent.keyCodeFromString("")).intern())) {
                    f97017 = (f97013 + 79) % 128;
                    b3 = 3;
                }
                break;
            case 1237162638:
                if (str.equals(m91440("磿뜣볼ǁ", "嵵陚\uebb8虊⑼尛䦟뜉镐전គ湔롞肀韤誧毘\ue1e8崔숧㉍", "鿟ꋒᶬ햖", (char) (ViewConfiguration.getDoubleTapTimeout() >> 16), (ViewConfiguration.getKeyRepeatDelay() >> 16) - 1398615393).intern())) {
                    b3 = Ascii.NAK;
                }
                break;
            case 1476063628:
                if (str.equals(m91439("\uf341Ɋ陼\ueb57\uf300ʞ靝\ue923\uf1e0Ŋ鈨\uefe2\uf6b3", Color.green(0)).intern())) {
                    b3 = 1;
                }
                break;
            case 1838933446:
                if (str.equals(m91439("ꥳګ祽\udd09ꤽٺ硩\udf70ꯅ־紟\ud9b8겝õ翸\udaebꅲ฿", TextUtils.indexOf((CharSequence) "", '0', 0, 0) + 1).intern())) {
                    b3 = Ascii.DLE;
                }
                break;
            case 1908493505:
                if (str.equals(m91440("磿뜣볼ǁ", "춧\u0ec7竸닰粚驤\udd17숄炙ܐ⌰㗇촃\uf186뒐紌\udc8aể䲫暏짩䈡♄", "\uf8fbꪜ차\ue79e", (char) Color.green(0), 682269943 - TextUtils.lastIndexOf("", '0', 0, 0)).intern())) {
                    b3 = 5;
                }
                break;
            case 1955913096:
                if (str.equals(m91439("敻撇珄턉攺摓狲퍰柞枀", (Process.getThreadPriority(0) + 20) >> 6).intern())) {
                    f97017 = (f97013 + 43) % 128;
                    b3 = 4;
                }
                break;
            case 2035065003:
                if (str.equals(m91439("\uf82c㩓맙䷗\uf862㪂룍侮漢㥆붸䥣\ufdee㰂뽊䨢", ViewConfiguration.getTouchSlop() >> 8).intern())) {
                    b3 = Ascii.f52489SI;
                }
                break;
            case 2035668095:
                if (str.equals(m91439("鶢횁袥垌鷬홐覱嗵鼔햔賄匸顴탘踠偫", ViewConfiguration.getScrollDefaultDelay() >> 16).intern())) {
                    b3 = Ascii.DC2;
                }
                break;
            case 2110329530:
                if (str.equals(m91439("ᒇ\uebaa\ue52b頺ᓉ\ueb7b\ue43f驃ᘱ\ue8bf\ue14a鲎", Drawable.resolveOpacity(0, 0)).intern())) {
                    f97013 = (f97017 + 77) % 128;
                    b3 = 17;
                }
                break;
        }
        switch (b3) {
            case 0:
                return InterfaceC7041Ad.class;
            case 1:
                return AdAdapter.class;
            case 2:
                return AdError.class;
            case 3:
                return AdListener.class;
            case 4:
            case 5:
                return AdView.class;
            case 6:
                return AdPlacementType.class;
            case 7:
                return DisplayAdController.class;
            case 8:
                return InterstitialAdListener.class;
            case 9:
                return InterstitialAd.class;
            case 10:
                return RewardedVideoAdListener.class;
            case 11:
                return RewardedVideoAd.class;
            case 12:
            case 13:
                return AudienceNetworkActivity.class;
            case 14:
                return DynamicLoaderFactory.class;
            case 15:
                return NativeAdBase.class;
            case 16:
                return NativeBannerAd.class;
            case 17:
                return NativeAd.class;
            case 18:
                return NativeAdView.class;
            case 19:
                return NativeAdListener.class;
            case 20:
                return CircularProgressView.class;
            case 21:
                return d.class;
            case 22:
                return C13010an.m90954();
            default:
                return null;
        }
        b3 = -1;
        switch (b3) {
            case 0:
                return InterfaceC7041Ad.class;
            case 1:
                return AdAdapter.class;
            case 2:
                return AdError.class;
            case 3:
                return AdListener.class;
            case 4:
            case 5:
                return AdView.class;
            case 6:
                return AdPlacementType.class;
            case 7:
                return DisplayAdController.class;
            case 8:
                return InterstitialAdListener.class;
            case 9:
                return InterstitialAd.class;
            case 10:
                return RewardedVideoAdListener.class;
            case 11:
                return RewardedVideoAd.class;
            case 12:
            case 13:
                return AudienceNetworkActivity.class;
            case 14:
                return DynamicLoaderFactory.class;
            case 15:
                return NativeAdBase.class;
            case 16:
                return NativeBannerAd.class;
            case 17:
                return NativeAd.class;
            case 18:
                return NativeAdView.class;
            case 19:
                return NativeAdListener.class;
            case 20:
                return CircularProgressView.class;
            case 21:
                return d.class;
            case 22:
                return C13010an.m90954();
            default:
                return null;
        }
    }

    @Override // com.json.adqualitysdk.sdk.p209i.AbstractC13025bb
    /* JADX INFO: renamed from: ﾇ */
    public final String mo91188() {
        String str;
        int i3 = f97017 + 15;
        f97013 = i3 % 128;
        try {
            try {
                try {
                    if (i3 % 2 == 0) {
                        str = (String) C13203hr.m92755().m92758().m92742(AdSdkVersion.class, String.class).get(null);
                        int i4 = 29 / 0;
                    } else {
                        str = (String) C13203hr.m92755().m92758().m92742(AdSdkVersion.class, String.class).get(null);
                    }
                    return str;
                } catch (Throwable unused) {
                    return null;
                }
            } catch (Throwable unused2) {
                return C13203hr.m92755().m92757().m92851(com.facebook.ads.BuildConfig.class, m91439("卑딱叔\uef77恵뗝勐\ued3c\uf8a9똥埚\uebfaﾞ댯唞", ViewConfiguration.getEdgeSlop() >> 16).intern());
            }
        } catch (Throwable unused3) {
            return (String) C13203hr.m92755().m92758().m92742(AdSdkVersion.class, String.class).get(null);
        }
    }
}
