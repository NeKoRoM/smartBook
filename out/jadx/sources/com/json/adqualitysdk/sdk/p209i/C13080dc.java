package com.json.adqualitysdk.sdk.p209i;

import android.media.AudioTrack;
import android.os.Process;
import android.os.SystemClock;
import android.text.AndroidCharacter;
import android.text.TextUtils;
import android.util.TypedValue;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewConfiguration;
import com.applovin.exoplayer2.common.base.Ascii;
import io.appmetrica.analytics.BuildConfig;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.ironsource.adqualitysdk.sdk.i.dc */
/* JADX INFO: loaded from: classes9.dex */
public class C13080dc extends C13078da implements InterfaceC13060cj {

    /* JADX INFO: renamed from: ﮐ */
    private static long f97782 = -4245785665514041075L;

    /* JADX INFO: renamed from: ﱟ */
    private static int f97783 = 1;

    /* JADX INFO: renamed from: ﱡ */
    private static int f97784 = 0;

    /* JADX INFO: renamed from: ﻏ */
    private static long f97785 = 7667057650435048431L;

    /* JADX INFO: renamed from: ﻐ */
    private String f97787;

    /* JADX INFO: renamed from: ﻛ */
    private String f97788;

    /* JADX INFO: renamed from: ｋ */
    private String f97789;

    /* JADX INFO: renamed from: ﾒ */
    private EnumC13194hi f97791;

    /* JADX INFO: renamed from: ﾇ */
    private final JSONObject f97790 = new JSONObject();

    /* JADX INFO: renamed from: ﺙ */
    private final List<String> f97786 = new ArrayList();

    /* JADX WARN: Code duplicated, block: B:9:0x0021  */
    /* JADX INFO: renamed from: ﭴ */
    private Object m92320() {
        int i3 = f97783 + 69;
        f97784 = i3 % 128;
        boolean z2 = false;
        if (i3 % 2 == 0) {
            if (TextUtils.isEmpty(this.f97788)) {
                if (!TextUtils.isEmpty(this.f97789)) {
                }
            }
            return Boolean.valueOf(z2);
        }
        int i4 = 52 / 0;
        if (TextUtils.isEmpty(this.f97788)) {
            if (!TextUtils.isEmpty(this.f97789) && TextUtils.isEmpty(this.f97787)) {
                int i5 = f97783 + 61;
                f97784 = i5 % 128;
                if (i5 % 2 != 0) {
                    this.f97786.size();
                    throw null;
                }
                if (this.f97786.size() > 0) {
                }
            }
        }
        return Boolean.valueOf(z2);
        z2 = true;
        return Boolean.valueOf(z2);
    }

    /* JADX INFO: renamed from: ﮉ */
    private JSONObject m92321() {
        JSONObject jSONObject = new JSONObject();
        try {
            String str = this.f97788;
            if (str != null) {
                f97784 = (f97783 + 33) % 128;
                if (this.f97791 != null) {
                    jSONObject.putOpt(C13223ik.f98628, str);
                    jSONObject.putOpt(C13223ik.f98627, Integer.valueOf(this.f97791.m92667()));
                }
            }
            jSONObject.putOpt(C13223ik.f98620, this.f97789);
            jSONObject.putOpt(C13223ik.f98623, this.f97787);
            if (this.f97786.size() > 0) {
                jSONObject.putOpt(C13223ik.f98617, new JSONArray((Collection) this.f97786));
            }
            if (this.f97790.length() > 0) {
                jSONObject.putOpt(C13223ik.f98625, this.f97790.toString());
                f97784 = (f97783 + 107) % 128;
            }
        } catch (JSONException unused) {
        }
        return jSONObject;
    }

    /* JADX INFO: renamed from: ﮐ */
    private JSONObject m92322() {
        int i3 = f97783;
        JSONObject jSONObject = this.f97790;
        f97784 = (i3 + 41) % 128;
        return jSONObject;
    }

    /* JADX INFO: renamed from: ﱟ */
    private String m92323() {
        f97784 = (f97783 + 87) % 128;
        String strOptString = this.f97790.optString(C13223ik.f98620);
        f97784 = (f97783 + 47) % 128;
        return strOptString;
    }

    /* JADX INFO: renamed from: ﱡ */
    private String m92324() {
        int i3 = f97784 + 85;
        f97783 = i3 % 128;
        if (i3 % 2 != 0) {
            return this.f97790.optString(C13223ik.f98617);
        }
        int i4 = 65 / 0;
        return this.f97790.optString(C13223ik.f98617);
    }

    /* JADX INFO: renamed from: ﱡ */
    private void m92325(String str) {
        f97783 = (f97784 + 19) % 128;
        try {
            this.f97790.put(C13223ik.f98623, str);
            int i3 = f97784 + 117;
            f97783 = i3 % 128;
            if (i3 % 2 == 0) {
                throw null;
            }
        } catch (JSONException unused) {
        }
    }

    /* JADX INFO: renamed from: ﺙ */
    private Object m92326() {
        f97784 = (f97783 + 25) % 128;
        String strOptString = this.f97790.optString(C13223ik.f98623);
        int i3 = f97784 + 123;
        f97783 = i3 % 128;
        if (i3 % 2 == 0) {
            int i4 = 67 / 0;
        }
        return strOptString;
    }

    /* JADX INFO: renamed from: ﺙ */
    private void m92327(String str) {
        f97783 = (f97784 + 53) % 128;
        try {
            this.f97790.put(C13223ik.f98617, str);
            int i3 = f97784 + BuildConfig.API_LEVEL;
            f97783 = i3 % 128;
            if (i3 % 2 == 0) {
                int i4 = 68 / 0;
            }
        } catch (JSONException unused) {
        }
    }

    /* JADX INFO: renamed from: ﻏ */
    private String m92328() {
        int i3 = f97783 + 97;
        f97784 = i3 % 128;
        if (i3 % 2 != 0) {
            this.f97790.optString(C13223ik.f98628);
            throw null;
        }
        String strOptString = this.f97790.optString(C13223ik.f98628);
        int i4 = f97783 + 59;
        f97784 = i4 % 128;
        if (i4 % 2 == 0) {
            return strOptString;
        }
        throw null;
    }

    /* JADX INFO: renamed from: ﻏ */
    private void m92329(String str) {
        int i3 = f97783 + 95;
        f97784 = i3 % 128;
        try {
            if (i3 % 2 != 0) {
                this.f97790.put(C13223ik.f98620, str);
                int i4 = 72 / 0;
            } else {
                this.f97790.put(C13223ik.f98620, str);
            }
            f97783 = (f97784 + 73) % 128;
        } catch (JSONException unused) {
        }
    }

    /* JADX INFO: renamed from: ﻐ */
    private String m92330() {
        int i3 = f97783;
        String str = this.f97787;
        int i4 = i3 + 73;
        f97784 = i4 % 128;
        if (i4 % 2 == 0) {
            return str;
        }
        throw null;
    }

    /* JADX INFO: renamed from: ﻐ */
    private void m92331(String str) {
        f97783 = (f97784 + 9) % 128;
        try {
            this.f97790.put(C13223ik.f98628, str);
            int i3 = f97783 + 79;
            f97784 = i3 % 128;
            if (i3 % 2 != 0) {
                int i4 = 10 / 0;
            }
        } catch (JSONException unused) {
        }
    }

    /* JADX INFO: renamed from: ﻛ */
    private String m92332() {
        int i3 = (f97784 + 89) % 128;
        f97783 = i3;
        String str = this.f97789;
        f97784 = (i3 + BuildConfig.API_LEVEL) % 128;
        return str;
    }

    /* JADX INFO: renamed from: ﻛ */
    private static String m92333(String str, int i3) {
        String str2;
        Object charArray = str;
        if (str != null) {
            charArray = str.toCharArray();
        }
        char[] cArr = (char[]) charArray;
        synchronized (C13212i.f98522) {
            try {
                char[] cArrM92874 = C13212i.m92874(f97785, cArr, i3);
                C13212i.f98521 = 4;
                while (true) {
                    int i4 = C13212i.f98521;
                    if (i4 < cArrM92874.length) {
                        C13212i.f98520 = i4 - 4;
                        int i5 = C13212i.f98521;
                        cArrM92874[i5] = (char) (((long) (cArrM92874[i5] ^ cArrM92874[i5 % 4])) ^ (((long) C13212i.f98520) * f97785));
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
    private void m92334(String str) {
        int i3 = f97784 + 35;
        f97783 = i3 % 128;
        if (i3 % 2 == 0) {
            TextUtils.isEmpty(str);
            throw null;
        }
        if (!TextUtils.isEmpty(str)) {
            int i4 = f97784 + 71;
            f97783 = i4 % 128;
            if (i4 % 2 == 0) {
                this.f97786.contains(str);
                throw null;
            }
            if (!this.f97786.contains(str)) {
                this.f97786.add(str);
            }
        }
        int i5 = f97784 + 99;
        f97783 = i5 % 128;
        if (i5 % 2 == 0) {
            int i6 = 34 / 0;
        }
    }

    /* JADX INFO: renamed from: ｋ */
    private EnumC13194hi m92335() {
        int i3 = f97784;
        EnumC13194hi enumC13194hi = this.f97791;
        f97783 = (i3 + 73) % 128;
        return enumC13194hi;
    }

    /* JADX INFO: renamed from: ｋ */
    private void m92336(String str) {
        int i3 = f97783 + 91;
        f97784 = i3 % 128;
        int i4 = i3 % 2;
        this.f97788 = str;
        if (i4 != 0) {
            throw null;
        }
    }

    /* JADX INFO: renamed from: ﾇ */
    private String m92337() {
        int i3 = f97784;
        int i4 = i3 + 15;
        f97783 = i4 % 128;
        if (i4 % 2 == 0) {
            throw null;
        }
        String str = this.f97788;
        int i5 = i3 + 23;
        f97783 = i5 % 128;
        if (i5 % 2 != 0) {
            return str;
        }
        throw null;
    }

    /* JADX INFO: renamed from: ﾇ */
    private void m92338(EnumC13194hi enumC13194hi) {
        int i3 = f97784 + 55;
        f97783 = i3 % 128;
        int i4 = i3 % 2;
        this.f97791 = enumC13194hi;
        if (i4 == 0) {
            int i5 = 70 / 0;
        }
    }

    /* JADX INFO: renamed from: ﾇ */
    private void m92339(String str) {
        int i3 = f97784;
        this.f97789 = str;
        int i4 = i3 + 53;
        f97783 = i4 % 128;
        if (i4 % 2 == 0) {
            throw null;
        }
    }

    /* JADX INFO: renamed from: ﾒ */
    private static String m92340(String str, int i3) {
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
                        cArr2[i4] = (char) (((long) (cArr[i4] ^ (C13131f.f98116 * i4))) ^ f97782);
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
    private List<String> m92341() {
        int i3 = f97783;
        List<String> list = this.f97786;
        f97784 = (i3 + 15) % 128;
        return list;
    }

    /* JADX INFO: renamed from: ﾒ */
    private void m92342(String str) {
        int i3 = (f97784 + 85) % 128;
        f97783 = i3;
        this.f97787 = str;
        int i4 = i3 + 11;
        f97784 = i4 % 128;
        if (i4 % 2 != 0) {
            throw null;
        }
    }

    /* JADX INFO: renamed from: ﾒ */
    private void m92343(List<String> list) {
        Iterator<String> it = list.iterator();
        while (it.hasNext()) {
            int i3 = f97783 + 33;
            f97784 = i3 % 128;
            if (i3 % 2 != 0) {
                m92334(it.next());
                int i4 = 69 / 0;
            } else {
                m92334(it.next());
            }
        }
        f97784 = (f97783 + 17) % 128;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:79:0x028e  */
    @Override // com.json.adqualitysdk.sdk.p209i.InterfaceC13060cj
    /* JADX INFO: renamed from: ﻛ */
    public final Object mo91210(String str, List<Object> list, InterfaceC13058ch interfaceC13058ch) {
        byte b3 = 19;
        switch (str.hashCode()) {
            case -2118395364:
                if (!str.equals(m92340("ᅪ킥鋣含ᙝ\ud87a鮦巤ἑ셑荼䊧ӣ옭衟", 49613 - View.resolveSize(0, 0)).intern())) {
                    b3 = -1;
                } else {
                    b3 = 0;
                }
                break;
            case -1836320845:
                if (!str.equals(m92333("訄꜋銜ⵛ詥\ue480ᔦ\ue6c5藗\uf4d5մ\uf6b1错쐹㖸왲", (ViewConfiguration.getGlobalActionKeyTimeout() > 0L ? 1 : (ViewConfiguration.getGlobalActionKeyTimeout() == 0L ? 0 : -1))).intern())) {
                    b3 = -1;
                } else {
                    b3 = 9;
                }
                break;
            case -1700761801:
                if (!str.equals(m92333("执㯤⬞┲戀确겴\ueebb涾格볰ﻮ絭壯", -Process.getGidForName("")).intern())) {
                    b3 = -1;
                } else {
                    b3 = 4;
                }
                break;
            case -1409157227:
                if (!str.equals(m92333("驁曼뇛䑥騦╶㙱迻閒㔢☳龏蕜\u05ce\u16ff꽌딆", 1 - View.getDefaultSize(0, 0)).intern())) {
                    b3 = -1;
                } else {
                    b3 = 8;
                }
                break;
            case -1296571754:
                if (!str.equals(m92340("ᅾ鲭\u0af3렄♰햺䏲\uf102罰\uea92飓ة둞≹톹忥촸", View.resolveSize(0, 0) + 36293).intern())) {
                    b3 = -1;
                } else {
                    b3 = Ascii.DLE;
                }
                break;
            case -1247838300:
                if (!str.equals(m92333("䡸ꢮ켧㬡䠟\ueb24䢍\uf0ad䞠ﭳ壘\ue0da坴쮠栂퀁朾\udbde硚쁕盺⨒ঌ㇖ڧ㩚ᧃ", 1 - (ViewConfiguration.getKeyRepeatDelay() >> 16)).intern())) {
                    b3 = -1;
                } else {
                    f97784 = (f97783 + 31) % 128;
                }
                break;
            case -1207642840:
                if (!str.equals(m92333("䍬硅ժ崨䌟㯏苀隤䲴⮘銕蛓屠ᭋꉏ똈氪ଯ눜", (TypedValue.complexToFraction(0, 0.0f, 0.0f) > 0.0f ? 1 : (TypedValue.complexToFraction(0, 0.0f, 0.0f) == 0.0f ? 0 : -1)) + 1).intern())) {
                    b3 = -1;
                } else {
                    f97783 = (f97784 + 23) % 128;
                    b3 = 1;
                }
                break;
            case -1091371232:
                if (!str.equals(m92340("ᅬ軚⸏칇澮༇꽍䲋\uecf0谓ⶁ췐洚", 40883 - TextUtils.getCapsMode("", 0, 0)).intern())) {
                    b3 = -1;
                } else {
                    b3 = 10;
                }
                break;
            case -869156349:
                if (!str.equals(m92333("鮌ꚉ\uebe2চ鯸\ue509汶숤鑟\uf54c", (AudioTrack.getMinVolume() > 0.0f ? 1 : (AudioTrack.getMinVolume() == 0.0f ? 0 : -1)) + 1).intern())) {
                    b3 = -1;
                } else {
                    b3 = Ascii.NAK;
                }
                break;
            case -772930430:
                if (!str.equals(m92340("ᅾ\ue8a5\ue2e3ﰫ\uf65d\uf07a쮦엤\udf11\ud951퍼ꪧꓣ븭롟뉚趤蟠脂", (SystemClock.currentThreadTimeMillis() > (-1L) ? 1 : (SystemClock.currentThreadTimeMillis() == (-1L) ? 0 : -1)) + 63948).intern())) {
                    b3 = -1;
                } else {
                    b3 = 3;
                }
                break;
            case -407028174:
                if (!str.equals(m92340("ᅪ㪏䚷鋼뻴쫽ᘓ∉乇驾Ꙙ\uf38fᾬ⯄矌菡", 11239 - View.combineMeasuredStates(0, 0)).intern())) {
                    b3 = -1;
                } else {
                    b3 = Ascii.f52480CR;
                }
                break;
            case -356418934:
                if (!str.equals(m92340("ᅪ⾡泫괐\uea40⢎槚ꘞ\ue710⑮抻ꏽ\ue00e⅍羁벩ﷸ", (ViewConfiguration.getJumpTapTimeout() >> 16) + 16073).intern())) {
                    b3 = -1;
                } else {
                    b3 = Ascii.f52489SI;
                }
                break;
            case -140869031:
                if (!str.equals(m92340("ᅪ\ueb4d\ue533Ｑ臨\uf3c1춡왭쁀\uda15퐍껶꣢ꊃ뽾륔댾贝", 64036 - TextUtils.lastIndexOf("", '0', 0)).intern())) {
                    b3 = -1;
                } else {
                    b3 = 17;
                }
                break;
            case 205499235:
                if (!str.equals(m92333("Ⴏⰿ㵈\ueb88ნ澵뫢\u2004ί翢ꪷびྣ伱驭¨㿩录訾ლ⸰꺕ﯴ\ue156幦", -TextUtils.lastIndexOf("", '0')).intern())) {
                    b3 = -1;
                } else {
                    b3 = Ascii.f52482FF;
                }
                break;
            case 236043435:
                if (!str.equals(m92333("䐺ﱾ횠≦䑉뿴儊\ue9ef䯣꾦䅎了嬰齵", TextUtils.indexOf("", "", 0, 0) + 1).intern())) {
                    b3 = -1;
                } else {
                    f97784 = (f97783 + 19) % 128;
                }
                break;
            case 770797430:
                if (!str.equals(m92340("ᅪ\uda41蜫瀷㷍\ue6b6펞齠䠱㔕ﻤꮫ钓䁑ൗ\uf63eꏤ泄妊", Process.getGidForName("") + 52010).intern())) {
                    b3 = -1;
                } else {
                    int i3 = f97783 + 5;
                    f97784 = i3 % 128;
                    b3 = i3 % 2 == 0 ? (byte) 2 : (byte) 5;
                }
                break;
            case 779164621:
                if (!str.equals(m92333("\ufde7疛뷝섙ﶔ㘑㩷ઇ\uf234♅⨵\u1af3\ue2faᚩ\u1af9⨰튀ۗ\u0aba㩪썴\uf721", (ViewConfiguration.getScrollBarSize() >> 8) + 1).intern())) {
                    b3 = -1;
                } else {
                    int i4 = f97784 + 47;
                    f97783 = i4 % 128;
                    b3 = i4 % 2 != 0 ? Ascii.DC2 : Ascii.f52488RS;
                }
                break;
            case 1308044955:
                if (!str.equals(m92340("ᅾྕⲃ䶼檐讒ꢂ즊\ue6b0ޚ⒃", 7933 - TextUtils.getOffsetBefore("", 0)).intern())) {
                    b3 = -1;
                } else {
                    b3 = 7;
                }
                break;
            case 1396624783:
                if (!str.equals(m92340("ᅪ䂝늓\ue494嚰袪㮝Ⳓ黰\uf0e2⋳", 20980 - ((byte) KeyEvent.getModifierMetaStateMask())).intern())) {
                    b3 = -1;
                } else {
                    b3 = 6;
                }
                break;
            case 1924460979:
                if (!str.equals(m92340("ᅥ\ue94d\ue13c勞\uf1ed짞솮\ud998큱ꡍꀴ렃냳裩肭预鍲", 63569 - AndroidCharacter.getMirror('0')).intern())) {
                    b3 = -1;
                } else {
                    b3 = Ascii.DC4;
                }
                break;
            case 1964255575:
                if (!str.equals(m92333("鎯諰Ἰ\ue1d2鏈쥺颒⩞鱷\ud92d裇㨩貣\ue9fe렝\u0af2볩連ꡎ᪀괰࡚\ud984\ueb0c\udd66", 1 - (KeyEvent.getMaxKeyCode() >> 16)).intern())) {
                    b3 = -1;
                } else {
                    b3 = Ascii.f52493VT;
                }
                break;
            case 2056496294:
                if (!str.equals(m92333("鿏ࣣジ挬龼䭩뜒ꢥ逖嬻Ꝗ룰胅毨鞽蠆낎箲蟉顈", 1 - (ViewConfiguration.getFadingEdgeLength() >> 16)).intern())) {
                    b3 = -1;
                } else {
                    b3 = Ascii.f52490SO;
                }
                break;
            default:
                b3 = -1;
                break;
        }
        switch (b3) {
            case 0:
                return m92337();
            case 1:
                m92336((String) C13078da.m92277(list, 0, String.class));
                return null;
            case 2:
                if (m92335() == null) {
                    return null;
                }
                int i5 = f97783 + 69;
                f97784 = i5 % 128;
                if (i5 % 2 == 0) {
                    return Integer.valueOf(m92335().m92667());
                }
                m92335().m92667();
                throw null;
            case 3:
                m92338(EnumC13194hi.m92666(((Integer) C13078da.m92277(list, 0, Integer.class)).intValue()));
                return null;
            case 4:
                return m92332();
            case 5:
                m92339((String) C13078da.m92277(list, 0, String.class));
                return null;
            case 6:
                return m92330();
            case 7:
                m92342((String) C13078da.m92277(list, 0, String.class));
                return null;
            case 8:
                return m92341();
            case 9:
                m92334((String) C13078da.m92277(list, 0, String.class));
                f97784 = (f97783 + 67) % 128;
                return null;
            case 10:
                m92343((List<String>) C13078da.m92277(list, 0, List.class));
                return null;
            case 11:
                return m92328();
            case 12:
                m92331((String) C13078da.m92277(list, 0, String.class));
                return null;
            case 13:
                return m92323();
            case 14:
                m92329((String) C13078da.m92277(list, 0, String.class));
                return null;
            case 15:
                return m92326();
            case 16:
                m92325((String) C13078da.m92277(list, 0, String.class));
                return null;
            case 17:
                return m92324();
            case 18:
                m92327((String) C13078da.m92277(list, 0, String.class));
                return null;
            case 19:
                return m92322();
            case 20:
                return m92320();
            case 21:
                return m92321();
            default:
                return null;
        }
    }
}
