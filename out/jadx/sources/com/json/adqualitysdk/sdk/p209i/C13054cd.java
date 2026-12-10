package com.json.adqualitysdk.sdk.p209i;

import android.graphics.Color;
import android.graphics.PointF;
import android.graphics.drawable.Drawable;
import android.media.AudioTrack;
import android.os.Process;
import android.os.SystemClock;
import android.text.AndroidCharacter;
import android.text.TextUtils;
import android.view.Gravity;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.widget.ExpandableListView;
import com.applovin.exoplayer2.common.base.Ascii;
import com.google.api.Service;
import com.google.protobuf.DescriptorProtos;
import com.json.mediationsdk.logger.IronSourceError;
import com.vungle.warren.AdActivity;
import com.vungle.warren.AdvertisementPresentationFactory;
import com.vungle.warren.PlayAdCallback;
import com.vungle.warren.Vungle;
import com.vungle.warren.VungleApiClient;
import com.vungle.warren.VungleBanner;
import com.vungle.warren.model.Advertisement;
import com.vungle.warren.model.Placement;
import com.vungle.warren.model.Report;
import com.vungle.warren.persistence.Repository;
import com.vungle.warren.ui.VungleActivity;
import com.vungle.warren.ui.VungleWebViewActivity;
import com.vungle.warren.ui.contract.AdContract;
import com.vungle.warren.ui.contract.LocalAdContract;
import com.vungle.warren.ui.contract.WebAdContract;
import com.vungle.warren.ui.presenter.LocalAdPresenter;
import com.vungle.warren.ui.presenter.MRAIDAdPresenter;
import com.vungle.warren.ui.view.LocalAdView;
import com.vungle.warren.ui.view.MRAIDAdView;
import com.vungle.warren.ui.view.VungleBannerView;
import com.vungle.warren.ui.view.VungleNativeView;
import com.vungle.warren.ui.view.VungleWebClient;
import com.vungle.warren.ui.view.WebViewAPI;
import io.appmetrica.analytics.BuildConfig;
import java.lang.reflect.Field;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import okhttp3.internal.http2.Settings;

/* JADX INFO: renamed from: com.ironsource.adqualitysdk.sdk.i.cd */
/* JADX INFO: loaded from: classes10.dex */
public final class C13054cd extends AbstractC13025bb {

    /* JADX INFO: renamed from: ﮐ */
    private static int f97412 = 0;

    /* JADX INFO: renamed from: ﺙ */
    private static int f97413 = 1;

    /* JADX INFO: renamed from: ﻐ */
    private static int f97414 = 0;

    /* JADX INFO: renamed from: ﻛ */
    private static long f97415 = -3485986758628193988L;

    /* JADX INFO: renamed from: ﾇ */
    private static char f97416 = 0;

    /* JADX INFO: renamed from: ﾒ */
    private static long f97417 = 3689524512343898053L;

    /* JADX INFO: renamed from: ｋ */
    private String f97418;

    public C13054cd(String str) {
        super(str);
    }

    /* JADX INFO: renamed from: ﮐ */
    private static Class m91944() {
        int i3 = (f97412 + 83) % 128;
        f97413 = i3;
        int i4 = i3 + 97;
        f97412 = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 12 / 0;
        }
        return VungleApiClient.class;
    }

    /* JADX INFO: renamed from: ﱡ */
    private static String m91945() {
        f97412 = (f97413 + 9) % 128;
        Class clsM91944 = m91944();
        C13203hr.m92755().m92758();
        try {
            Iterator<Field> it = C13203hr.m92755().m92758().m92743(clsM91944, C13200ho.m92737().m92683(String.class).m92685(8).m92686(16).m92684()).iterator();
            while (it.hasNext()) {
                f97412 = (f97413 + 31) % 128;
                String str = (String) it.next().get(null);
                if (!str.startsWith(m91957("䤼㡀䦃쾟", "⢟쒸쫫\udae9㟮燐ﺨ\uf6bc鉮稵㚓〒", "藸ॎ\ue23e땖", (char) (1 - (ViewConfiguration.getScrollFriction() > 0.0f ? 1 : (ViewConfiguration.getScrollFriction() == 0.0f ? 0 : -1))), Color.rgb(0, 0, 0) + 16777216).intern())) {
                    f97412 = (f97413 + 3) % 128;
                    if (str.startsWith(m91957("䤼㡀䦃쾟", "髭紅\uddcd䳭롖旦똑\ue614銱\udc00朖", "튮\ud946ᮑ漩", (char) ((-16777216) - Color.rgb(0, 0, 0)), TextUtils.indexOf((CharSequence) "", '0', 0, 0) - 1848031533).intern())) {
                    }
                }
                return str.split(m91956("럾", 51720 - (ViewConfiguration.getGlobalActionKeyTimeout() > 0L ? 1 : (ViewConfiguration.getGlobalActionKeyTimeout() == 0L ? 0 : -1))).intern())[0];
            }
        } catch (Exception unused) {
        }
        f97412 = (f97413 + 75) % 128;
        return null;
    }

    /* JADX INFO: renamed from: ﱡ */
    private static Map<String, String> m91946(Advertisement advertisement) {
        f97412 = (f97413 + 65) % 128;
        Map<String, String> downloadableUrls = advertisement.getDownloadableUrls();
        int i3 = f97413 + 11;
        f97412 = i3 % 128;
        if (i3 % 2 == 0) {
            return downloadableUrls;
        }
        throw null;
    }

    /* JADX INFO: renamed from: ﻐ */
    private static String m91947(Advertisement advertisement) {
        f97412 = (f97413 + 75) % 128;
        String campaign = advertisement.getCampaign();
        f97412 = (f97413 + 101) % 128;
        return campaign;
    }

    /* JADX INFO: renamed from: ﻐ */
    private static boolean m91948(Placement placement) {
        int i3 = f97412 + 13;
        f97413 = i3 % 128;
        if (i3 % 2 == 0) {
            placement.isIncentivized();
            throw null;
        }
        boolean zIsIncentivized = placement.isIncentivized();
        int i4 = f97413 + 63;
        f97412 = i4 % 128;
        if (i4 % 2 == 0) {
            return zIsIncentivized;
        }
        throw null;
    }

    /* JADX INFO: renamed from: ﻛ */
    private static String m91949(Advertisement advertisement) {
        int i3 = f97413 + 89;
        f97412 = i3 % 128;
        int i4 = i3 % 2;
        String adMarketId = advertisement.getAdMarketId();
        if (i4 != 0) {
            int i5 = 21 / 0;
        }
        int i6 = f97412 + 55;
        f97413 = i6 % 128;
        if (i6 % 2 != 0) {
            return adMarketId;
        }
        throw null;
    }

    /* JADX INFO: renamed from: ﻛ */
    static /* synthetic */ boolean m91950(Placement placement) {
        f97413 = (f97412 + 85) % 128;
        boolean zM91948 = m91948(placement);
        f97413 = (f97412 + 77) % 128;
        return zM91948;
    }

    /* JADX INFO: renamed from: ｋ */
    static /* synthetic */ Map m91951(Advertisement advertisement) {
        f97413 = (f97412 + 119) % 128;
        Map<String, String> mapM91946 = m91946(advertisement);
        f97413 = (f97412 + 87) % 128;
        return mapM91946;
    }

    /* JADX INFO: renamed from: ﾇ */
    static /* synthetic */ Placement m91952(Repository repository, String str) {
        f97412 = (f97413 + 85) % 128;
        Placement placementM91954 = m91954(repository, str);
        int i3 = f97413 + 21;
        f97412 = i3 % 128;
        if (i3 % 2 == 0) {
            return placementM91954;
        }
        throw null;
    }

    /* JADX INFO: renamed from: ﾇ */
    static /* synthetic */ String m91953(Advertisement advertisement) {
        int i3 = f97413 + 49;
        f97412 = i3 % 128;
        if (i3 % 2 == 0) {
            return m91949(advertisement);
        }
        m91949(advertisement);
        throw null;
    }

    /* JADX INFO: renamed from: ﾒ */
    private static Placement m91954(Repository repository, String str) {
        f97413 = (f97412 + 61) % 128;
        Placement placement = (Placement) repository.load(str, Placement.class).get();
        int i3 = f97412 + 63;
        f97413 = i3 % 128;
        if (i3 % 2 != 0) {
            return placement;
        }
        throw null;
    }

    /* JADX INFO: renamed from: ﾒ */
    static /* synthetic */ String m91955(Advertisement advertisement) {
        int i3 = f97413 + 113;
        f97412 = i3 % 128;
        int i4 = i3 % 2;
        String strM91947 = m91947(advertisement);
        if (i4 != 0) {
            int i5 = 80 / 0;
        }
        return strM91947;
    }

    /* JADX INFO: renamed from: ﾒ */
    private static String m91956(String str, int i3) {
        String str2;
        Object charArray = str;
        if (str != null) {
            charArray = str.toCharArray();
        }
        char[] cArr = (char[]) charArray;
        synchronized (C13131f.f98117) {
            try {
                C13131f.f98116 = i3;
                char[] cArr2 = new char[cArr.length];
                C13131f.f98118 = 0;
                while (true) {
                    int i4 = C13131f.f98118;
                    if (i4 < cArr.length) {
                        cArr2[i4] = (char) (((long) (cArr[i4] ^ (C13131f.f98116 * i4))) ^ f97417);
                        C13131f.f98118++;
                    } else {
                        str2 = new String(cArr2);
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return str2;
    }

    /* JADX INFO: renamed from: ﾒ */
    private static String m91957(String str, String str2, String str3, char c3, int i3) {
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
                        cArr6[i8] = (char) (((((long) (c5 ^ cArr2[i8])) ^ f97415) ^ ((long) f97414)) ^ ((long) f97416));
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

    @Override // com.json.adqualitysdk.sdk.p209i.AbstractC13025bb
    /* JADX INFO: renamed from: ﻐ */
    final Map<String, AbstractC13025bb.a> mo91186() {
        HashMap map = new HashMap();
        map.put(m91956("랢뗿댏낈뻕뱿릜ꜹꕐꋷꀝ궤", (ViewConfiguration.getMaximumDrawingCacheSize() >> 24) + IronSourceError.ERROR_BN_INSTANCE_INIT_TIMEOUT).intern(), new AbstractC13025bb.a() { // from class: com.ironsource.adqualitysdk.sdk.i.cd.3
            @Override // com.json.adqualitysdk.sdk.p209i.AbstractC13025bb.a
            /* JADX INFO: renamed from: ﾇ */
            public final Object mo91217(List<Object> list, InterfaceC13058ch interfaceC13058ch) {
                return C13054cd.m91952((Repository) list.get(0), (String) list.get(1));
            }
        });
        map.put(m91957("䤼㡀䦃쾟", "䚙缍\uee5c张잳簍赔茶\uf23e⥁ꘞ\uedceཟ턺", "\u0893䣬\u197fꀢ", (char) ((ViewConfiguration.getKeyRepeatDelay() >> 16) + 8729), Color.blue(0)).intern(), new AbstractC13025bb.a() { // from class: com.ironsource.adqualitysdk.sdk.i.cd.4
            @Override // com.json.adqualitysdk.sdk.p209i.AbstractC13025bb.a
            /* JADX INFO: renamed from: ﾇ */
            public final Object mo91217(List<Object> list, InterfaceC13058ch interfaceC13058ch) {
                return Boolean.valueOf(C13054cd.m91950((Placement) list.get(0)));
            }
        });
        map.put(m91957("䤼㡀䦃쾟", "髮㨇\ueb02\ue790躷䄲꿾慦眉ɹऔ⪞쐕", "腎㵄\u2d78顛", (char) (23341 - View.getDefaultSize(0, 0)), 2017281153 - Color.alpha(0)).intern(), new AbstractC13025bb.a() { // from class: com.ironsource.adqualitysdk.sdk.i.cd.5
            @Override // com.json.adqualitysdk.sdk.p209i.AbstractC13025bb.a
            /* JADX INFO: renamed from: ﾇ */
            public final Object mo91217(List<Object> list, InterfaceC13058ch interfaceC13058ch) {
                return C13054cd.m91953((Advertisement) list.get(0));
            }
        });
        map.put(m91956("랢\ud943橷אָన鷇⻧뾑살剙\ue375", 28386 - ((byte) KeyEvent.getModifierMetaStateMask())).intern(), new AbstractC13025bb.a() { // from class: com.ironsource.adqualitysdk.sdk.i.cd.1
            @Override // com.json.adqualitysdk.sdk.p209i.AbstractC13025bb.a
            /* JADX INFO: renamed from: ﾇ */
            public final Object mo91217(List<Object> list, InterfaceC13058ch interfaceC13058ch) {
                return C13054cd.m91955((Advertisement) list.get(0));
            }
        });
        map.put(m91957("䤼㡀䦃쾟", "\ue1b1襹ﯪゆ珷肕聤䬽紀米◬輀\uf198屬瘳㊱\u0ea4偤共", "빼䛘숾\ue63d", (char) (15810 - TextUtils.getCapsMode("", 0, 0)), 1044830399 - (SystemClock.currentThreadTimeMillis() > (-1L) ? 1 : (SystemClock.currentThreadTimeMillis() == (-1L) ? 0 : -1))).intern(), new AbstractC13025bb.a() { // from class: com.ironsource.adqualitysdk.sdk.i.cd.2
            @Override // com.json.adqualitysdk.sdk.p209i.AbstractC13025bb.a
            /* JADX INFO: renamed from: ﾇ */
            public final Object mo91217(List<Object> list, InterfaceC13058ch interfaceC13058ch) {
                return C13054cd.m91951((Advertisement) list.get(0));
            }
        });
        f97413 = (f97412 + 101) % 128;
        return map;
    }

    @Override // com.json.adqualitysdk.sdk.p209i.AbstractC13025bb
    /* JADX INFO: renamed from: ｋ */
    public final String mo91213() {
        int i3 = f97412 + BuildConfig.API_LEVEL;
        f97413 = i3 % 128;
        if (i3 % 2 == 0) {
            throw null;
        }
        if (this.f97418 == null) {
            String strM91945 = m91945();
            this.f97418 = strM91945;
            m91212(strM91945);
        }
        String str = this.f97418;
        f97413 = (f97412 + 77) % 128;
        return str;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:116:0x048b  */
    /* JADX WARN: Code duplicated, block: B:41:0x01a9  */
    @Override // com.json.adqualitysdk.sdk.p209i.AbstractC13025bb
    /* JADX INFO: renamed from: ﾇ */
    final Class mo91187(String str) {
        byte b3 = 0;
        switch (str.hashCode()) {
            case -2075872274:
                if (!str.equals(m91957("䤼㡀䦃쾟", "퍞〇腯\uf488㽽퐥䥕墸뭹\uf131镄\ue36d⧴◩㮸\uf4e1", "桺ᱯ\ue02c\uf229", (char) (TextUtils.indexOf((CharSequence) "", '0') + 10721), TextUtils.getCapsMode("", 0, 0)).intern())) {
                    b3 = -1;
                } else {
                    int i3 = f97413 + 11;
                    f97412 = i3 % 128;
                    b3 = i3 % 2 == 0 ? (byte) 17 : (byte) 36;
                }
                break;
            case -2012803321:
                if (!str.equals(m91957("䤼㡀䦃쾟", "\ud8b9鸔应댶䮦祳䐆㉠惱⓭贀ザ乿扩椏䦖ⶆ\u0fe5Ⓧ\ud85d躄䱱儐홝谵筚\u0a5d镐\udf3fꨲ䍊숄붚ṍ랹\ue0aa⚠\ue720藭鈧儁拖", "湪悙䚻\u09e4", (char) ((Process.myTid() >> 22) + 58438), KeyEvent.normalizeMetaState(0)).intern())) {
                    b3 = -1;
                } else {
                    b3 = 32;
                }
                break;
            case -1853707364:
                if (!str.equals(m91957("䤼㡀䦃쾟", "ﺬ⡼媻묌\uf471쭛ᛛ뮸ᬜⰰ胎\u0cbbᐼ榫\ue5e5鼪࿎ɾ偏\ue7a9鲍טڞ睏쁙㗄涇\uef89닗\ue9c8䥃륟迍낸꾀崔\uec85蠥\ud85f⡇檐\uf7ba", "쀣ށ࿒ꦆ", (char) (34319 - View.MeasureSpec.getSize(0)), ExpandableListView.getPackedPositionGroup(0L)).intern())) {
                    b3 = -1;
                } else {
                    b3 = Ascii.f52488RS;
                }
                break;
            case -1850654380:
                if (!str.equals(m91956("랗㆟믋┗꽋⢊", 34415 - AndroidCharacter.getMirror('0')).intern())) {
                    b3 = -1;
                } else {
                    b3 = 8;
                }
                break;
            case -1836618638:
                if (!str.equals(m91956("랄朠ᚆ옥\uf5b5ꔩ咵Ы㎹\ue335", 53377 - Drawable.resolveOpacity(0, 0)).intern())) {
                    b3 = -1;
                } else {
                    b3 = Ascii.SUB;
                }
                break;
            case -1740904301:
                if (!str.equals(m91956("랉䃓奔减橍拙筷珜\u0c64ӡᴈ", KeyEvent.keyCodeFromString("") + 63353).intern())) {
                    b3 = -1;
                } else {
                    b3 = Ascii.f52480CR;
                }
                break;
            case -1721428911:
                if (!str.equals(m91956("랓\uf06d㠑怵\ua8dd탱", 18398 - (AudioTrack.getMaxVolume() > 0.0f ? 1 : (AudioTrack.getMaxVolume() == 0.0f ? 0 : -1))).intern())) {
                    b3 = -1;
                }
                break;
            case -1057659822:
                if (!str.equals(m91956("랄䊶嶝棥揫绂दЗἘ⩧╆ざ쪥얾탵\uebf9\ue6c6\uf127谵蜄鉬굔론늑䶛墟叽滜礍琷༄᩸ᕀ⁜㪮㖒", 62742 - ExpandableListView.getPackedPositionChild(0L)).intern())) {
                    b3 = -1;
                } else {
                    b3 = Ascii.f52481EM;
                }
                break;
            case -965507231:
                if (!str.equals(m91956("랒窿\u2d99탎菐똻礈ⱝ\udf6d膛", View.MeasureSpec.getSize(0) + 52511).intern())) {
                    b3 = -1;
                } else {
                    b3 = Ascii.SYN;
                }
                break;
            case -899612152:
                if (!str.equals(m91956("랦\ueebdֆ벮폯ૃꄡ\ud803缑陯촍摏骰㆜棵迹⛛嵬\uf42e⬙䈧殺၊뚺\ued8aҖ믶틿तꀼ육繥镀책把馃ろ埿軙┭尩\uf313", 22807 - View.combineMeasuredStates(0, 0)).intern())) {
                    b3 = -1;
                } else {
                    b3 = 4;
                }
                break;
            case -828205665:
                if (!str.equals(m91957("䤼㡀䦃쾟", "錅敚棓北션ꂞ땀\uf7efᫌ챹咣", "\uec1e뀸⡽纅", (char) (1 - (ViewConfiguration.getZoomControlsTimeout() > 0L ? 1 : (ViewConfiguration.getZoomControlsTimeout() == 0L ? 0 : -1))), 2108700908 - Color.red(0)).intern())) {
                    b3 = -1;
                } else {
                    f97413 = (f97412 + 23) % 128;
                    b3 = Ascii.ETB;
                }
                break;
            case -747599243:
                if (!str.equals(m91956("랄\u05fa팰ꂻ织챶馕埙╾\uf282", View.resolveSize(0, 0) + 45659).intern())) {
                    b3 = -1;
                } else {
                    b3 = Ascii.f52493VT;
                }
                break;
            case -498060603:
                if (!str.equals(m91957("䤼㡀䦃쾟", "鯼Ἴ᪨ေ⃥\ue47eꤗﺩ暥", "㌝⃫㽷柯", (char) ((SystemClock.uptimeMillis() > 0L ? 1 : (SystemClock.uptimeMillis() == 0L ? 0 : -1)) - 1), Color.blue(0) + 1998646067).intern())) {
                    b3 = -1;
                } else {
                    b3 = 6;
                }
                break;
            case -350701718:
                if (!str.equals(m91957("䤼㡀䦃쾟", "៝贙鍹⋇↚㒈\udd8f\ueeffᘯ\ua6fb", "礛皵뛾烛", (char) (ViewConfiguration.getScrollDefaultDelay() >> 16), (-1) - ExpandableListView.getPackedPositionChild(0L)).intern())) {
                    b3 = -1;
                } else {
                    b3 = 10;
                }
                break;
            case -92732536:
                if (!str.equals(m91957("䤼㡀䦃쾟", "땣瘹\uef02좣ꇷ鶉슄鬋否⍬\uf684\uda32ᛶ䩁硊⥚筫ﱡ릵ꬡ퍝䲞\uda1e杤騑顥\udb5e길\uebc1敮", "把輱垵\udf55", (char) ((Process.myTid() >> 22) + 21847), ExpandableListView.getPackedPositionType(0L)).intern())) {
                    b3 = -1;
                } else {
                    int i4 = f97413 + 83;
                    f97412 = i4 % 128;
                    b3 = i4 % 2 == 0 ? Ascii.f52483FS : (byte) 51;
                }
                break;
            case 156342925:
                if (!str.equals(m91957("䤼㡀䦃쾟", "씜꼟ƞ৺왻篆㪢밶鼳\uabff涯আ\uef11膐ⲧ⣉", "燇퍫㈅辘", (char) (38962 - KeyEvent.getDeadChar(0, 0)), Color.argb(0, 0, 0, 0)).intern())) {
                    b3 = -1;
                } else {
                    b3 = Ascii.f52492US;
                }
                break;
            case 315438882:
                if (!str.equals(m91956("랓賋셝ד婅黇퍥៹汳ꃸ\ue56e㧾繗늓\uf71a쮇", 15227 - Color.green(0)).intern())) {
                    b3 = -1;
                } else {
                    f97412 = (f97413 + 47) % 128;
                    b3 = Ascii.f52484GS;
                }
                break;
            case 332396988:
                if (!str.equals(m91956("랒钇\uf1e9\udef1㬽ᡐ敆䆱꺊", 8999 - Color.blue(0)).intern())) {
                    b3 = -1;
                } else {
                    b3 = Ascii.DC4;
                }
                break;
            case 505165239:
                if (!str.equals(m91957("䤼㡀䦃쾟", "ꌪ\ue975葔铨䝒饸룜怜糧肆盧ꀺф畨誢룓Ἴ覭꼂攲\ue28a", "⑀劣\u137f㖶", (char) KeyEvent.normalizeMetaState(0), TextUtils.indexOf((CharSequence) "", '0') + 2136122149).intern())) {
                    b3 = -1;
                } else {
                    f97413 = (f97412 + 83) % 128;
                    b3 = 3;
                }
                break;
            case 670892517:
                if (!str.equals(m91957("䤼㡀䦃쾟", "⠀죎ꂶ넣❍묌綾\ue668\ueae1㈠厞㭥놷", "\uddf5꒲連뒆", (char) (34553 - (AudioTrack.getMinVolume() > 0.0f ? 1 : (AudioTrack.getMinVolume() == 0.0f ? 0 : -1))), AndroidCharacter.getMirror('0') - 19795).intern())) {
                    b3 = -1;
                } else {
                    b3 = 5;
                }
                break;
            case 746354589:
                if (str.equals(m91956("랉솩宠햭澥連玥趵ޮ醻⮵ꖐ㾄䦐", Gravity.getAbsoluteGravity(0, 0) + 30211).intern())) {
                    b3 = Ascii.f52489SI;
                } else {
                    b3 = -1;
                }
                break;
            case 798818448:
                if (!str.equals(m91956("랉\uf029㢠愭ꦥ툜᪾䌵讪", 18308 - (Process.getElapsedCpuTime() > 0L ? 1 : (Process.getElapsedCpuTime() == 0L ? 0 : -1))).intern())) {
                    b3 = -1;
                } else {
                    b3 = Ascii.f52490SO;
                }
                break;
            case 1033471823:
                if (!str.equals(m91957("䤼㡀䦃쾟", "찶ꃻ䥲隋庅\uf29c\uf134곞풝ⵟ㕰ᆆ切ࣳ콴뵵뽮偄ꍖ\uef6c\udad3ﲨ⇉⮦撍嶠焤ḿ涤\ue3e3扵㳩\ue20b\uf2f5彜", "㍂圥谦蛷", (char) ((-16777216) - Color.rgb(0, 0, 0)), (ViewConfiguration.getFadingEdgeLength() >> 16) + 643245363).intern())) {
                    b3 = -1;
                } else {
                    int i5 = f97413 + 27;
                    f97412 = i5 % 128;
                    if (i5 % 2 == 0) {
                        b3 = 2;
                    } else {
                        b3 = 4;
                    }
                }
                break;
            case 1110462460:
                if (!str.equals(m91956("랈Ἶ\ue6d6乷ᔥﳌ䑖⬶\uf2e8婓ℾ裲偌", 43178 - (Process.getElapsedCpuTime() > 0L ? 1 : (Process.getElapsedCpuTime() == 0L ? 0 : -1))).intern())) {
                    b3 = -1;
                } else {
                    f97412 = (f97413 + 75) % 128;
                    b3 = Ascii.CAN;
                }
                break;
            case 1205766784:
                if (!str.equals(m91956("랓阃\uf4cd튻ㅥ῟綶屃먩飧\ue74d씝⏕ƫ", (ViewConfiguration.getMinimumFlingVelocity() >> 16) + 8627).intern())) {
                    b3 = -1;
                } else {
                    b3 = 1;
                }
                break;
            case 1208038126:
                if (!str.equals(m91957("䤼㡀䦃쾟", "闱\uf04b暮뻸ᡋ澆덃ꁵ㸥胮둨ꯖ돡\u0c73兩", "坅㾨⹖လ", (char) (((byte) KeyEvent.getModifierMetaStateMask()) + 7215), View.getDefaultSize(0, 0) + 1447012439).intern())) {
                    b3 = -1;
                } else {
                    b3 = 7;
                }
                break;
            case 1230133745:
                if (!str.equals(m91957("䤼㡀䦃쾟", "ീḞ睟\udc85ꖗ\ueda6敏鷦⓿㵙\ue67fꤒ땆鸣", "㗳裡驲鸃", (char) (923 - (ViewConfiguration.getScrollFriction() > 0.0f ? 1 : (ViewConfiguration.getScrollFriction() == 0.0f ? 0 : -1))), KeyEvent.normalizeMetaState(0)).intern())) {
                    b3 = -1;
                } else {
                    b3 = Ascii.NAK;
                }
                break;
            case 1461477995:
                if (str.equals(m91957("䤼㡀䦃쾟", "ㆁ縑ꯞ\uf80d䙗◔飬䲉ᄐ덋儶鿗\uefe2믻좵魪䯷\uf84aᵅ\uf307\ue2ff瞐颩덕罡\uf237蹛⒱调홬劦\uf470", "ﴕⱝ羵雕", (char) ((ViewConfiguration.getEdgeSlop() >> 16) + 54655), ViewConfiguration.getScrollBarFadeDuration() >> 16).intern())) {
                    b3 = 19;
                } else {
                    b3 = -1;
                }
                break;
            case 1611471226:
                if (!str.equals(m91956("랉岛懄瘷᭭ⁱ㒇\ud9c2\uee3f\uf319顜겻뇧䛌欎灨", (PointF.length(0.0f, 0.0f) > 0.0f ? 1 : (PointF.length(0.0f, 0.0f) == 0.0f ? 0 : -1)) + 60209).intern())) {
                    b3 = -1;
                } else {
                    f97412 = (f97413 + 89) % 128;
                    b3 = Ascii.DLE;
                }
                break;
            case 1731532800:
                if (!str.equals(m91956("랉⥟詌死챽굍ฟ\uef35䀂ℶ舣挰쓘ꗗۗ", 40693 - View.MeasureSpec.getMode(0)).intern())) {
                    b3 = -1;
                } else {
                    b3 = Ascii.f52482FF;
                }
                break;
            case 1766407901:
                if (!str.equals(m91957("䤼㡀䦃쾟", "걽\ueabc칝ᶁ匷鶇ꃝ\ue120䠔ᚮᲠ糕", "줣䈌鴉틻", (char) (ViewConfiguration.getPressedStateDuration() >> 16), View.getDefaultSize(0, 0)).intern())) {
                    b3 = -1;
                } else {
                    b3 = Ascii.ESC;
                }
                break;
            case 1777696764:
                if (!str.equals(m91956("랕旌፮삓︐걘姘睧⒁툤聕뷳欚ᢏ", 53860 - TextUtils.lastIndexOf("", '0', 0, 0)).intern())) {
                    b3 = -1;
                } else {
                    f97413 = (f97412 + 5) % 128;
                    b3 = 9;
                }
                break;
            case 1861686093:
                if (!str.equals(m91957("䤼㡀䦃쾟", "\udaee똴ꤵ倐\ue733ꉺ呅煊\udb1b瀠喍轀䬁聆\u0eee卵挷\uea6e貣╯둞蚷ⶪ뵰䠵넀枕⛽㿾뵢ꮽ\ueca2䤂", "ꨱ䒲⏹送", (char) ((-1) - TextUtils.lastIndexOf("", '0')), (-112938326) - Drawable.resolveOpacity(0, 0)).intern())) {
                    b3 = -1;
                } else {
                    b3 = Ascii.DC2;
                }
                break;
            default:
                b3 = -1;
                break;
        }
        switch (b3) {
            case 0:
                return Vungle.class;
            case 1:
            case 2:
                return VungleActivity.class;
            case 3:
            case 4:
                return VungleWebViewActivity.class;
            case 5:
                return Advertisement.class;
            case 6:
                return Placement.class;
            case 7:
                return VungleWebClient.class;
            case 8:
                return Report.class;
            case 9:
                return PlayAdCallback.class;
            case 10:
                return Repository.class;
            case 11:
                return AdContract.class;
            case 12:
                return LocalAdContract.class;
            case 13:
                return LocalAdView.class;
            case 14:
                return LocalAdContract.LocalView.class;
            case 15:
                int i6 = f97412 + 23;
                f97413 = i6 % 128;
                if (i6 % 2 != 0) {
                    return LocalAdContract.LocalPresenter.class;
                }
                throw null;
            case 16:
                return LocalAdPresenter.class;
            case 17:
                return MRAIDAdPresenter.class;
            case 18:
                return AdContract.AdvertisementPresenter.class;
            case 19:
                return AdvertisementPresentationFactory.class;
            case 20:
                return WebAdContract.WebAdView.class;
            case 21:
                return WebAdContract.WebAdPresenter.class;
            case 22:
                return WebViewAPI.class;
            case 23:
                return MRAIDAdView.class;
            case 24:
                return WebViewAPI.MRAIDDelegate.class;
            case 25:
                return AdContract.AdvertisementPresenter.EventListener.class;
            case 26:
                return AdActivity.class;
            case 27:
            case Service.MONITORING_FIELD_NUMBER /* 28 */:
                return VungleBanner.class;
            case 29:
            case 30:
                return VungleBannerView.class;
            case DescriptorProtos.FileOptions.CC_ENABLE_ARENAS_FIELD_NUMBER /* 31 */:
            case 32:
                return VungleNativeView.class;
            default:
                return null;
        }
    }

    @Override // com.json.adqualitysdk.sdk.p209i.AbstractC13025bb
    /* JADX INFO: renamed from: ﾇ */
    public final String mo91188() {
        f97413 = (f97412 + 67) % 128;
        String strMo91213 = mo91213();
        if (strMo91213 == null) {
            return null;
        }
        String str = strMo91213.split(m91957("䤼㡀䦃쾟", "袂", "%ᴯ竓乣", (char) (25467 - (SystemClock.currentThreadTimeMillis() > (-1L) ? 1 : (SystemClock.currentThreadTimeMillis() == (-1L) ? 0 : -1))), (-753062144) - View.MeasureSpec.getMode(0)).intern())[1];
        f97412 = (f97413 + 113) % 128;
        return str;
    }
}
