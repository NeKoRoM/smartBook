package com.json.adqualitysdk.sdk.p209i;

import android.graphics.Color;
import android.graphics.drawable.Drawable;
import android.media.AudioTrack;
import android.os.Process;
import android.os.SystemClock;
import android.text.AndroidCharacter;
import android.text.TextUtils;
import android.util.TypedValue;
import android.view.Gravity;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.widget.ExpandableListView;
import com.applovin.exoplayer2.common.base.Ascii;
import com.inmobi.ads.AdContainer;
import com.inmobi.ads.AdUnit;
import com.inmobi.ads.InMobiAdRequest;
import com.inmobi.ads.InMobiBanner;
import com.inmobi.ads.InMobiInterstitial;
import com.inmobi.ads.NativeRecyclerViewAdapter;
import com.inmobi.ads.NativeVideoView;
import com.inmobi.ads.ViewableAd;
import com.inmobi.ads.listeners.BannerAdEventListener;
import com.inmobi.ads.listeners.InterstitialAdEventListener;
import com.inmobi.ads.listeners.NativeAdEventListener;
import com.inmobi.ads.listeners.VideoEventListener;
import com.inmobi.rendering.InMobiAdActivity;
import com.inmobi.sdk.InMobiSdk;
import com.json.InterfaceC13347c3;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: renamed from: com.ironsource.adqualitysdk.sdk.i.bo */
/* JADX INFO: loaded from: classes6.dex */
public final class C13038bo extends AbstractC13025bb {

    /* JADX INFO: renamed from: ﻐ */
    private static int f97108 = 1;

    /* JADX INFO: renamed from: ﻛ */
    private static int f97109;

    /* JADX INFO: renamed from: ﾇ */
    private static char[] f97111 = {'I', 13978, 28069, 42163, 56242, 4781, 18937, 32968, 47073, 61175, 9724, 23573, 37638, 51725, 300, 14389, 52932, 63511, 41768, 27198, 5439, 56352, 34676, 20037, 31084, 8314, 60273, 37528, 23947, 1152, 53153, 63160, 41371, 26753, 'N', 13973, 28060, 42165, 56230, 4769, 18926, 32965, 47044, 61169, 9703, 23594, 37657, 51713, 303, 'A', 13968, 28069, 42173, 56226, 4783, 18893, 32988, 47092, 61165, 9720, 23577, 'A', 13968, 28075, 42163, 56254, 4784, 18905, 32965, 47054, 61169, 9722, 'I', 13978, 28069, 42163, 56242, 4781, 18938, 32973, 47054, 61178, 9709, 23566, 'I', 13978, 28069, 42163, 56242, 4781, 18923, 32968, 47051, 22406, 24919, 14970, 62325, 35966, 17783, 'I', 13978, 28060, 42169, 56226, 4791, 18892, 32965, 47060, 61181, 9705, 23568, 37681, 51712, 285, 14394, 28453, 42586, 56668, 5200, 19321, 33399, 47244, 61321, 9870, 23985, 38074, 'V', 13981, 28044, 42169, 56255, 4737, 18894, 32969, 47054, 61152, 9668, 23573, 37635, 51728, 317, 14370, 28453, 42566, 58185, 54719, 36530, 18355, 14490, 61865, 43748, 25575, 21743, 3534, 50895, 48932, 28731, 10526, 57871, 56082, 35851, 'P', 14008, 28073, 42143, 56213, 4745, 18941, 32994, 47092, 61131, 9692, 23589, 37664, 51745, 263, 14341, 28430, 42616, 56673, 5202, 19285, 'A', 14000, 28087, 42129, 56209, 4758, 18931, 33017, 47088, 61131, 9692, 23589, 37664, 51745, 263, 14341, 28430, 42617, 56695, 5204, 19268, 33353, 47284, 60499, 55970, 33189, 18563, 14211, 65156, 42465, 27883, 23522, 729, 51662, 45111, 32562, 9779, 60693, 54295, 33564, 19051, 12645, 63556, 42833, 28249, 21668, 35292, 48941, 58410, 11532, 21004, 39691, 49262, 2404, 15981, 26454, 44097, 54712, 6845, 17340, 34970, 45444, 59027, 12258, 21755, 40398, 49882, 3031, 'A', 14000, 28087, 42143, 56194, 4737, 18937, 33016, 47081, 61122, 9677, 23587, 37668, 51773, 264, 14345, 28447, 42594, 56673, 5208, 19285, 33355};

    /* JADX INFO: renamed from: ｋ */
    private static long f97110 = 7475016061176592116L;

    /* JADX INFO: renamed from: ﾒ */
    private static long f97112 = 5046759346928193068L;

    public C13038bo(String str) {
        super(str);
    }

    /* JADX WARN: Code duplicated, block: B:13:0x0069  */
    /* JADX INFO: renamed from: ﮐ */
    private static Enum m91550(String str) {
        f97109 = (f97108 + 11) % 128;
        int iHashCode = str.hashCode();
        byte b3 = 0;
        if (iHashCode != -1097819034) {
            if (iHashCode == 1554700484 && str.equals(m91557((char) (Process.myPid() >> 22), (ExpandableListView.getPackedPositionForGroup(0) > 0L ? 1 : (ExpandableListView.getPackedPositionForGroup(0) == 0L ? 0 : -1)) + 21, 161 - Drawable.resolveOpacity(0, 0)).intern())) {
                f97108 = (f97109 + 19) % 128;
            } else {
                b3 = -1;
            }
        } else if (str.equals(m91559("蹼\u1ccdꬷ㙨쓝匀\ufe67賙ᬐꙦ㒺쌚湠ﲠ謅ᙉ꒩㌝\ude4a沨ﯫ虏ᒷꏢ乚", 37549 - Gravity.getAbsoluteGravity(0, 0)).intern())) {
            f97109 = (f97108 + 67) % 128;
            b3 = 1;
        } else {
            b3 = -1;
        }
        if (b3 == 0) {
            return AdContainer.RenderingProperties.PlacementType.PLACEMENT_TYPE_INLINE;
        }
        if (b3 != 1) {
            return null;
        }
        return AdContainer.RenderingProperties.PlacementType.PLACEMENT_TYPE_FULLSCREEN;
    }

    /* JADX INFO: renamed from: ﱟ */
    private static Enum m91551(String str) {
        int i3 = f97108 + 71;
        f97109 = i3 % 128;
        if (i3 % 2 != 0) {
            str.hashCode();
            throw null;
        }
        int iHashCode = str.hashCode();
        byte b3 = -1;
        if (iHashCode != -2102692847) {
            if (iHashCode != -1357644918) {
                if (iHashCode == 235669401 && str.equals(m91559("蹭诏蔽麚飢鈪꾇ꧩꍝ벥뛯끞춬윎셞\udaa0퐃\uee6e\uebdc\ue502ｮ\uf8d0\uf221ౣ", 1447 - ExpandableListView.getPackedPositionType(0L)).intern())) {
                    f97108 = (f97109 + 1) % 128;
                    b3 = 0;
                }
            } else if (str.equals(m91557((char) (Process.myPid() >> 22), (ViewConfiguration.getScrollBarFadeDuration() >> 16) + 22, 250 - View.MeasureSpec.getMode(0)).intern())) {
                b3 = 1;
            }
        } else if (str.equals(m91559("蹭찕ઉ䤘螊수\u0083弓鶍\ud81fᚋ唬鎤\uee2cⲪ欺ꦣ\ue425⊯愸뾸﨡㣓睎", 17069 - AndroidCharacter.getMirror('0')).intern())) {
            b3 = 2;
        }
        if (b3 == 0) {
            return AdUnit.AdCreativeType.AD_CREATIVE_TYPE_UNSUPPORTED_OR_UNKNOWN;
        }
        if (b3 == 1) {
            return AdUnit.AdCreativeType.AD_CREATIVE_TYPE_VIDEO;
        }
        if (b3 != 2) {
            return null;
        }
        return AdUnit.AdCreativeType.AD_CREATIVE_TYPE_DISPLAY;
    }

    /* JADX WARN: Code duplicated, block: B:18:0x00a3  */
    /* JADX INFO: renamed from: ﱡ */
    private static Enum m91552(String str) {
        f97108 = (f97109 + InterfaceC13347c3.d.b.f99518i) % 128;
        int iHashCode = str.hashCode();
        byte b3 = 0;
        if (iHashCode != 556003820) {
            if (iHashCode != 556062505) {
                if (iHashCode == 1382961856 && str.equals(m91557((char) (View.resolveSizeAndState(0, 0, 0) + 35229), ((Process.getThreadPriority(0) + 20) >> 6) + 22, (ViewConfiguration.getScrollFriction() > 0.0f ? 1 : (ViewConfiguration.getScrollFriction() == 0.0f ? 0 : -1)) + 227).intern())) {
                    b3 = 2;
                } else {
                    b3 = -1;
                }
            } else if (str.equals(m91557((char) (60434 - KeyEvent.keyCodeFromString("")), (ViewConfiguration.getWindowTouchSlop() >> 8) + 23, (ViewConfiguration.getMaximumFlingVelocity() >> 16) + InterfaceC13347c3.c.b.f99507f).intern())) {
                b3 = 1;
            } else {
                b3 = -1;
            }
        } else if (str.equals(m91557((char) View.MeasureSpec.getMode(0), 23 - ExpandableListView.getPackedPositionType(0L), (ViewConfiguration.getLongPressTimeout() >> 16) + 182).intern())) {
            f97109 = (f97108 + 65) % 128;
        } else {
            b3 = -1;
        }
        if (b3 == 0) {
            return AdUnit.AdMarkupType.AD_MARKUP_TYPE_INM_HTML;
        }
        if (b3 == 1) {
            return AdUnit.AdMarkupType.AD_MARKUP_TYPE_INM_JSON;
        }
        if (b3 != 2) {
            return null;
        }
        return AdUnit.AdMarkupType.AD_MARKUP_TYPE_UNKNOWN;
    }

    /* JADX INFO: renamed from: ﺙ */
    static /* synthetic */ Enum m91553(String str) {
        int i3 = f97108 + 25;
        f97109 = i3 % 128;
        if (i3 % 2 != 0) {
            m91552(str);
            throw null;
        }
        Enum enumM91552 = m91552(str);
        int i4 = f97108 + 39;
        f97109 = i4 % 128;
        if (i4 % 2 == 0) {
            return enumM91552;
        }
        throw null;
    }

    /* JADX INFO: renamed from: ﻏ */
    static /* synthetic */ Enum m91554(String str) {
        int i3 = f97109 + 99;
        f97108 = i3 % 128;
        if (i3 % 2 != 0) {
            return m91551(str);
        }
        m91551(str);
        throw null;
    }

    /* JADX INFO: renamed from: ﻐ */
    static /* synthetic */ Object m91555(AdContainer adContainer) {
        int i3 = f97108 + 73;
        f97109 = i3 % 128;
        if (i3 % 2 != 0) {
            m91558(adContainer);
            throw null;
        }
        Object objM91558 = m91558(adContainer);
        int i4 = f97109 + 117;
        f97108 = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 54 / 0;
        }
        return objM91558;
    }

    /* JADX INFO: renamed from: ｋ */
    static /* synthetic */ Enum m91556(String str) {
        int i3 = f97109 + InterfaceC13347c3.d.b.f99518i;
        f97108 = i3 % 128;
        int i4 = i3 % 2;
        Enum enumM91550 = m91550(str);
        if (i4 == 0) {
            int i5 = 55 / 0;
        }
        int i6 = f97109 + 7;
        f97108 = i6 % 128;
        if (i6 % 2 != 0) {
            return enumM91550;
        }
        throw null;
    }

    /* JADX INFO: renamed from: ｋ */
    private static String m91557(char c3, int i3, int i4) {
        String str;
        synchronized (C13077d.f97765) {
            try {
                char[] cArr = new char[i3];
                C13077d.f97764 = 0;
                while (true) {
                    int i5 = C13077d.f97764;
                    if (i5 < i3) {
                        cArr[i5] = (char) ((((long) f97111[i4 + i5]) ^ (((long) i5) * f97110)) ^ ((long) c3));
                        C13077d.f97764 = i5 + 1;
                    } else {
                        str = new String(cArr);
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return str;
    }

    /* JADX INFO: renamed from: ﾇ */
    private static Object m91558(AdContainer adContainer) {
        f97109 = (f97108 + 113) % 128;
        Object dataModel = adContainer.getDataModel();
        int i3 = f97109 + 81;
        f97108 = i3 % 128;
        if (i3 % 2 != 0) {
            return dataModel;
        }
        throw null;
    }

    /* JADX INFO: renamed from: ﾒ */
    private static String m91559(String str, int i3) {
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
                        cArr2[i4] = (char) (((long) (cArr[i4] ^ (C13131f.f98116 * i4))) ^ f97112);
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

    @Override // com.json.adqualitysdk.sdk.p209i.AbstractC13025bb
    /* JADX INFO: renamed from: ﻐ */
    final Map<String, AbstractC13025bb.a> mo91186() {
        HashMap map = new HashMap();
        map.put(m91559("蹋禆懆椑兼奆䂕䣠〹㠎⁔⮽Ꮜᯖ̎୨\uf299\ufafd\ue2d7\uea1c", 63440 - (ViewConfiguration.getZoomControlsTimeout() > 0L ? 1 : (ViewConfiguration.getZoomControlsTimeout() == 0L ? 0 : -1))).intern(), new AbstractC13025bb.a() { // from class: com.ironsource.adqualitysdk.sdk.i.bo.2
            @Override // com.json.adqualitysdk.sdk.p209i.AbstractC13025bb.a
            /* JADX INFO: renamed from: ﾇ */
            public final Object mo91217(List<Object> list, InterfaceC13058ch interfaceC13058ch) {
                return C13038bo.m91556((String) list.get(0));
            }
        });
        map.put(m91559("蹋輂賎趌譤蠖規蝓萟藺芲聁臑麓鱓鴌髲鮢餇", 331 - Color.red(0)).intern(), new AbstractC13025bb.a() { // from class: com.ironsource.adqualitysdk.sdk.i.bo.4
            @Override // com.json.adqualitysdk.sdk.p209i.AbstractC13025bb.a
            /* JADX INFO: renamed from: ﾇ */
            public final Object mo91217(List<Object> list, InterfaceC13058ch interfaceC13058ch) {
                return C13038bo.m91553((String) list.get(0));
            }
        });
        map.put(m91559("蹋驦ꘆ닥\udef1\ueab3\uf757̨⼻㯯䞟偅", 5167 - (ViewConfiguration.getMinimumFlingVelocity() >> 16)).intern(), new AbstractC13025bb.a() { // from class: com.ironsource.adqualitysdk.sdk.i.bo.5
            @Override // com.json.adqualitysdk.sdk.p209i.AbstractC13025bb.a
            /* JADX INFO: renamed from: ﾇ */
            public final Object mo91217(List<Object> list, InterfaceC13058ch interfaceC13058ch) {
                return C13038bo.m91555((AdContainer) list.get(0));
            }
        });
        map.put(m91557((char) (MotionEvent.axisFromString("") + 58159), 16 - ExpandableListView.getPackedPositionChild(0L), (ViewConfiguration.getEdgeSlop() >> 16) + 144).intern(), new AbstractC13025bb.a() { // from class: com.ironsource.adqualitysdk.sdk.i.bo.3
            @Override // com.json.adqualitysdk.sdk.p209i.AbstractC13025bb.a
            /* JADX INFO: renamed from: ﾇ */
            public final Object mo91217(List<Object> list, InterfaceC13058ch interfaceC13058ch) {
                return C13038bo.m91554((String) list.get(0));
            }
        });
        int i3 = f97109 + InterfaceC13347c3.d.b.f99513d;
        f97108 = i3 % 128;
        if (i3 % 2 == 0) {
            int i4 = 24 / 0;
        }
        return map;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:42:0x01bb  */
    /* JADX WARN: Code duplicated, block: B:80:0x0333  */
    @Override // com.json.adqualitysdk.sdk.p209i.AbstractC13025bb
    /* JADX INFO: renamed from: ﾇ */
    final Class mo91187(String str) {
        f97109 = (f97108 + 85) % 128;
        byte b3 = 1;
        switch (str.hashCode()) {
            case -2044438337:
                if (!str.equals(m91559("蹾蠎苌鲝靕鄽\uabefꖳ뱳똃나쭎씈\udfd2\ud9bc큱\uea35\ue4feﺡ", 1607 - View.MeasureSpec.getSize(0)).intern())) {
                    b3 = -1;
                } else {
                    b3 = 7;
                }
                break;
            case -1769689844:
                if (!str.equals(m91557((char) (TextUtils.indexOf((CharSequence) "", '0', 0, 0) + 1), 9 - (AudioTrack.getMinVolume() > 0.0f ? 1 : (AudioTrack.getMinVolume() == 0.0f ? 0 : -1)), (ViewConfiguration.getMaximumDrawingCacheSize() >> 24) + 84).intern())) {
                    b3 = -1;
                } else {
                    int i3 = f97108 + 15;
                    f97109 = i3 % 128;
                    if (i3 % 2 == 0) {
                        b3 = Ascii.f52482FF;
                    } else {
                        b3 = 0;
                    }
                }
                break;
            case -1716191362:
                if (!str.equals(m91557((char) (TypedValue.complexToFloat(0) > 0.0f ? 1 : (TypedValue.complexToFloat(0) == 0.0f ? 0 : -1)), 11 - View.MeasureSpec.getMode(0), 61 - View.MeasureSpec.getMode(0)).intern())) {
                    b3 = -1;
                } else {
                    b3 = 6;
                }
                break;
            case -1405271692:
                if (!str.equals(m91559("蹢䫨ܒ쎪鳎奰ᖠ\ueecaꭧ枘‽ﵗ맵爿佼௮쐙肮巷ᙷ튩꿕桶⒚\ue126", 50341 - View.combineMeasuredStates(0, 0)).intern())) {
                    b3 = -1;
                } else {
                    f97108 = (f97109 + 15) % 128;
                    b3 = Ascii.DLE;
                }
                break;
            case -1401317165:
                if (!str.equals(m91557((char) (AudioTrack.getMinVolume() > 0.0f ? 1 : (AudioTrack.getMinVolume() == 0.0f ? 0 : -1)), (ViewConfiguration.getMinimumFlingVelocity() >> 16) + 18, 126 - Color.green(0)).intern())) {
                    b3 = -1;
                } else {
                    b3 = Ascii.DC4;
                }
                break;
            case -1304544044:
                if (!str.equals(m91559("蹢\uefb2䶦ꮸদ枲얗⎱膑ﾭ嶿뮷\u19ac瞓햷㎮醨ྦ涬쮤⦲", 25087 - TextUtils.getTrimmedLength("")).intern())) {
                    b3 = -1;
                } else {
                    b3 = 19;
                }
                break;
            case -1062227179:
                if (!str.equals(m91559("蹏꓀\udb47\uf18b⑉嫍煓Ꟗ\uda56\uf0de✜巿灭ꛥ\udd62\uf3e4♮島獴꧲\udc3e\uf2da⤀徤爋ꢅ\udf0b\uf5bc⠜庺甕ꮅ\ude25\uf4b9⬣䆱琹", (ViewConfiguration.getScrollDefaultDelay() >> 16) + 10883).intern())) {
                    b3 = -1;
                }
                break;
            case -808014786:
                if (!str.equals(m91559("蹥⋟흛讔㰺텔藃㘃\uea96鿌み\ue4e6餕䶦ﻎ", (SystemClock.uptimeMillis() > 0L ? 1 : (SystemClock.uptimeMillis() == 0L ? 0 : -1)) + 44188).intern())) {
                    b3 = -1;
                } else {
                    f97108 = (f97109 + 59) % 128;
                    b3 = Ascii.f52480CR;
                }
                break;
            case -595852006:
                if (str.equals(m91557((char) Color.red(0), TextUtils.lastIndexOf("", '0', 0, 0) + 13, 72 - TextUtils.indexOf("", "")).intern())) {
                    int i4 = f97108 + 105;
                    f97109 = i4 % 128;
                    b3 = i4 % 2 == 0 ? (byte) 10 : (byte) 94;
                } else {
                    b3 = -1;
                }
                break;
            case -560158238:
                if (!str.equals(m91557((char) (View.combineMeasuredStates(0, 0) + 52877), 18 - View.MeasureSpec.getSize(0), 16 - ExpandableListView.getPackedPositionGroup(0L)).intern())) {
                    b3 = -1;
                } else {
                    b3 = 2;
                }
                break;
            case -541364416:
                if (!str.equals(m91557((char) (KeyEvent.getMaxKeyCode() >> 16), 17 - (SystemClock.currentThreadTimeMillis() > (-1L) ? 1 : (SystemClock.currentThreadTimeMillis() == (-1L) ? 0 : -1)), ViewConfiguration.getEdgeSlop() >> 16).intern())) {
                    b3 = -1;
                } else {
                    b3 = 0;
                }
                break;
            case -235933147:
                if (!str.equals(m91557((char) Color.blue(0), 12 - Color.red(0), 49 - (ViewConfiguration.getKeyRepeatTimeout() >> 16)).intern())) {
                    b3 = -1;
                } else {
                    f97109 = (f97108 + 69) % 128;
                    b3 = 5;
                }
                break;
            case -204096109:
                if (!str.equals(m91559("蹏龸궷믳즩\ud7a5\ue5a3\uf39eƖ⾖㷌䮄妌柠疸菫釹뿩췮\udbe8\ue9c2\uf7d2אᏆ↊俦崼欘礷蜡锯ꌈ넨\udf36\ued19\ufb09उ\u171d┇㍥䅭", (ViewConfiguration.getFadingEdgeLength() >> 16) + 4603).intern())) {
                    b3 = -1;
                } else {
                    b3 = 3;
                }
                break;
            case -93733047:
                if (!str.equals(m91557((char) ((ExpandableListView.getPackedPositionForChild(0, 0) > 0L ? 1 : (ExpandableListView.getPackedPositionForChild(0, 0) == 0L ? 0 : -1)) + 1), ((Process.getThreadPriority(0) + 20) >> 6) + 15, 34 - (ViewConfiguration.getMaximumDrawingCacheSize() >> 24)).intern())) {
                    b3 = -1;
                } else {
                    b3 = 4;
                }
                break;
            case -32161126:
                if (!str.equals(m91559("蹥\ude11⻇纺켂Ὶ澗밇ೀ岢굠\ufdce䶼驲\uead2㪘譽\udbc3", (ViewConfiguration.getScrollFriction() > 0.0f ? 1 : (ViewConfiguration.getScrollFriction() == 0.0f ? 0 : -1)) + 20562).intern())) {
                    b3 = -1;
                } else {
                    b3 = Ascii.f52493VT;
                }
                break;
            case 99044255:
                if (!str.equals(m91559("蹼ㆡ\uf18f뇬燍ㄤ\uf10f녥煐ゑ\uf09f냷烅", Drawable.resolveOpacity(0, 0) + 49121).intern())) {
                    b3 = -1;
                } else {
                    b3 = 8;
                }
                break;
            case 515339810:
                if (!str.equals(m91559("蹺媰➣\uf084\udd99ꚇ現峺⧅\uf2d5", Color.red(0) + 54517).intern())) {
                    b3 = -1;
                } else {
                    b3 = Ascii.f52490SO;
                }
                break;
            case 957243679:
                if (!str.equals(m91559("蹮㦌\ue1c0꤁免ᢛ샫蠏ちﮓꏃ欉ፔ\udaad苋䨐\uf248붘旐ⴚ핊", 47041 - (TypedValue.complexToFloat(0) > 0.0f ? 1 : (TypedValue.complexToFloat(0) == 0.0f ? 0 : -1))).intern())) {
                    b3 = -1;
                } else {
                    b3 = Ascii.DC2;
                }
                break;
            case 1228411167:
                if (!str.equals(m91557((char) (Process.getGidForName("") + 1), 27 - (ViewConfiguration.getEdgeSlop() >> 16), Color.argb(0, 0, 0, 0) + 99).intern())) {
                    b3 = -1;
                } else {
                    int i5 = f97108 + 23;
                    f97109 = i5 % 128;
                    b3 = i5 % 2 == 0 ? (byte) 17 : (byte) 108;
                }
                break;
            case 1955888231:
                if (str.equals(m91557((char) ((TypedValue.complexToFraction(0, 0.0f, 0.0f) > 0.0f ? 1 : (TypedValue.complexToFraction(0, 0.0f, 0.0f) == 0.0f ? 0 : -1)) + 22471), KeyEvent.getDeadChar(0, 0) + 6, 94 - (SystemClock.uptimeMillis() > 0L ? 1 : (SystemClock.uptimeMillis() == 0L ? 0 : -1))).intern())) {
                    f97108 = (f97109 + 1) % 128;
                    b3 = Ascii.f52489SI;
                } else {
                    b3 = -1;
                }
                break;
            case 2035398868:
                if (str.equals(m91559("蹩盱缟摃泴唯婗䋱䬑", 63659 - (ViewConfiguration.getPressedStateDuration() >> 16)).intern())) {
                    f97109 = (f97108 + 93) % 128;
                    b3 = 9;
                } else {
                    b3 = -1;
                }
                break;
            default:
                b3 = -1;
                break;
        }
        switch (b3) {
            case 0:
            case 1:
                return InMobiAdActivity.class;
            case 2:
            case 3:
                return com.inmobi.ads.rendering.InMobiAdActivity.class;
            case 4:
                return NativeVideoView.class;
            case 5:
                return AdUnit.AdMarkupType.class;
            case 6:
                return AdContainer.class;
            case 7:
                return AdContainer.RenderingProperties.class;
            case 8:
                return AdContainer.RenderingProperties.PlacementType.class;
            case 9:
                return AdContainer.EventType.class;
            case 10:
                return InMobiBanner.class;
            case 11:
                return InMobiInterstitial.class;
            case 12:
                return InMobiSdk.class;
            case 13:
                return InMobiAdRequest.class;
            case 14:
                return ViewableAd.class;
            case 15:
                f97108 = (f97109 + 11) % 128;
                return AdUnit.class;
            case 16:
                return NativeRecyclerViewAdapter.class;
            case 17:
                return InterstitialAdEventListener.class;
            case 18:
                return BannerAdEventListener.class;
            case 19:
                return NativeAdEventListener.class;
            case 20:
                return VideoEventListener.class;
            default:
                return null;
        }
    }

    @Override // com.json.adqualitysdk.sdk.p209i.AbstractC13025bb
    /* JADX INFO: renamed from: ﾇ */
    public final String mo91188() {
        f97108 = (f97109 + 119) % 128;
        String version = InMobiSdk.getVersion();
        f97109 = (f97108 + InterfaceC13347c3.d.b.f99518i) % 128;
        return version;
    }
}
