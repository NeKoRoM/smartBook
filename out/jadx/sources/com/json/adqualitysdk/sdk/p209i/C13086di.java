package com.json.adqualitysdk.sdk.p209i;

import android.graphics.Color;
import android.media.AudioTrack;
import android.os.SystemClock;
import android.text.TextUtils;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.widget.ExpandableListView;
import com.applovin.exoplayer2.common.base.Ascii;
import io.appmetrica.analytics.BuildConfig;
import java.util.List;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.ironsource.adqualitysdk.sdk.i.di */
/* JADX INFO: loaded from: classes8.dex */
public class C13086di extends C13078da implements InterfaceC13060cj {

    /* JADX INFO: renamed from: ﮉ */
    private static int f97842 = 1;

    /* JADX INFO: renamed from: ﮐ */
    private static int f97843 = 0;

    /* JADX INFO: renamed from: ﱡ */
    private static char f97845 = 5;

    /* JADX INFO: renamed from: ﻐ */
    private boolean f97848;

    /* JADX INFO: renamed from: ｋ */
    private String f97850;

    /* JADX INFO: renamed from: ﾒ */
    private String f97852;

    /* JADX INFO: renamed from: ﱟ */
    private static char[] f97844 = {'f', 'u', 'l', 's', 'c', 'r', 'e', 'n', 'b', 'a', 'm', 'd', 'i', 't', 'o', '.', 'C', 'N', 'A', 'R', 'v', 'I', 'F', 'g', 'P'};

    /* JADX INFO: renamed from: ﺙ */
    private static long f97846 = -2091202158368779579L;

    /* JADX INFO: renamed from: ﻛ */
    private String f97849 = "";

    /* JADX INFO: renamed from: ﾇ */
    private double f97851 = -1.0d;

    /* JADX INFO: renamed from: ﻏ */
    private boolean f97847 = false;

    /* JADX INFO: renamed from: ﮐ */
    private String m92401() {
        int i3 = f97843;
        String str = this.f97852;
        f97842 = (i3 + 95) % 128;
        return str;
    }

    /* JADX INFO: renamed from: ﺙ */
    private String m92402() {
        String strIntern;
        int i3 = f97843 + 81;
        f97842 = i3 % 128;
        if (i3 % 2 == 0) {
            m92403();
            throw null;
        }
        if (m92403()) {
            strIntern = m92405(9 - MotionEvent.axisFromString(""), (byte) ((ViewConfiguration.getScrollBarFadeDuration() >> 16) + 88), "\u0001\u0002ÄÄ\u0004\u0000\u0006\u0007\u0007\b").intern();
            f97842 = (f97843 + 107) % 128;
        } else {
            strIntern = m92405((ViewConfiguration.getMaximumFlingVelocity() >> 16) + 6, (byte) (65 - TextUtils.getOffsetAfter("", 0)), "\t\u0005¯¯\u0007\u0006").intern();
        }
        StringBuilder sb = new StringBuilder();
        sb.append(m92405(10 - TextUtils.getTrimmedLength(""), (byte) (Color.alpha(0) + 90), "\u000b\u0005\f\r\b\u000e\r\n\u0005\u0011").intern());
        sb.append(this.f97849);
        sb.append(m92404("ﭶﭘ⫟忒꽙", (ViewConfiguration.getScrollBarFadeDuration() >> 16) + 1).intern());
        sb.append(strIntern);
        return sb.toString();
    }

    /* JADX INFO: renamed from: ﻏ */
    private boolean m92403() {
        int i3 = f97842 + 63;
        f97843 = i3 % 128;
        if (i3 % 2 == 0) {
            return this.f97848;
        }
        throw null;
    }

    /* JADX INFO: renamed from: ﻐ */
    private static String m92404(String str, int i3) {
        String str2;
        Object charArray = str;
        if (str != null) {
            charArray = str.toCharArray();
        }
        char[] cArr = (char[]) charArray;
        synchronized (C13212i.f98522) {
            try {
                char[] cArrM92874 = C13212i.m92874(f97846, cArr, i3);
                C13212i.f98521 = 4;
                while (true) {
                    int i4 = C13212i.f98521;
                    if (i4 < cArrM92874.length) {
                        C13212i.f98520 = i4 - 4;
                        int i5 = C13212i.f98521;
                        cArrM92874[i5] = (char) (((long) (cArrM92874[i5] ^ cArrM92874[i5 % 4])) ^ (((long) C13212i.f98520) * f97846));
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
    private static String m92405(int i3, byte b3, String str) {
        String str2;
        Object charArray = str;
        if (str != null) {
            charArray = str.toCharArray();
        }
        char[] cArr = (char[]) charArray;
        synchronized (C13185h.f98353) {
            try {
                char[] cArr2 = f97844;
                char c3 = f97845;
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

    /* JADX INFO: renamed from: ﻛ */
    private void m92406(String str) {
        int i3 = (f97843 + 31) % 128;
        f97842 = i3;
        this.f97849 = str;
        int i4 = i3 + 17;
        f97843 = i4 % 128;
        if (i4 % 2 != 0) {
            throw null;
        }
    }

    /* JADX INFO: renamed from: ﻛ */
    private boolean m92407() {
        int i3 = f97843 + 73;
        f97842 = i3 % 128;
        if (i3 % 2 != 0) {
            return this.f97847;
        }
        throw null;
    }

    /* JADX INFO: renamed from: ｋ */
    private Double m92408() {
        int i3 = f97842 + 97;
        f97843 = i3 % 128;
        if (i3 % 2 == 0) {
            return Double.valueOf(this.f97851);
        }
        throw null;
    }

    /* JADX INFO: renamed from: ﾇ */
    private String m92409() {
        int i3 = f97843 + 27;
        f97842 = i3 % 128;
        if (i3 % 2 != 0) {
            return this.f97850;
        }
        int i4 = 96 / 0;
        return this.f97850;
    }

    /* JADX INFO: renamed from: ﾇ */
    private void m92410(boolean z2) {
        int i3 = f97842;
        this.f97848 = z2;
        int i4 = i3 + 99;
        f97843 = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 30 / 0;
        }
    }

    /* JADX INFO: renamed from: ﾒ */
    private String m92411() {
        int i3 = f97843 + 105;
        int i4 = i3 % 128;
        f97842 = i4;
        if (i3 % 2 == 0) {
            throw null;
        }
        String str = this.f97849;
        int i5 = i4 + 27;
        f97843 = i5 % 128;
        if (i5 % 2 == 0) {
            return str;
        }
        throw null;
    }

    /* JADX INFO: renamed from: ﻐ */
    public final JSONObject m92412() {
        JSONObject jSONObject = new JSONObject();
        JSONObject jSONObject2 = new JSONObject();
        try {
            jSONObject2.put(C13223ik.f98638, this.f97850);
            double d3 = this.f97851;
            if (d3 > -1.0d) {
                f97843 = (f97842 + 87) % 128;
                jSONObject2.put(C13223ik.f98588, d3);
            }
            jSONObject2.put(C13223ik.f98586, this.f97852);
        } catch (JSONException unused) {
        }
        try {
            if (jSONObject2.length() > 0) {
                int i3 = f97843 + 95;
                f97842 = i3 % 128;
                if (i3 % 2 == 0) {
                    throw null;
                }
                if (this.f97847) {
                    jSONObject2.put(C13223ik.f98587, true);
                }
                jSONObject.put(C13223ik.f98584, jSONObject2);
            }
            f97842 = (f97843 + 99) % 128;
        } catch (JSONException unused2) {
        }
        f97842 = (f97843 + 59) % 128;
        return jSONObject;
    }

    /* JADX INFO: renamed from: ﻐ */
    public final void m92413(String str) {
        int i3 = (f97842 + 93) % 128;
        f97843 = i3;
        this.f97852 = str;
        f97842 = (i3 + 53) % 128;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:49:0x01d5  */
    @Override // com.json.adqualitysdk.sdk.p209i.InterfaceC13060cj
    /* JADX INFO: renamed from: ﻛ */
    public final Object mo91210(String str, List<Object> list, InterfaceC13058ch interfaceC13058ch) {
        int iHashCode = str.hashCode();
        byte b3 = Ascii.f52482FF;
        switch (iHashCode) {
            case -2010356102:
                if (!str.equals(m92404("枡柆莘鄸\udd02큆\uf8fc\ue84bⳇ\ude2e蠃歌\uf1ea⬔䌽♈蛘矯﹟\uf1ae䮅볃ꥇ貹Ⴀ", (ViewConfiguration.getScrollFriction() > 0.0f ? 1 : (ViewConfiguration.getScrollFriction() == 0.0f ? 0 : -1))).intern())) {
                    b3 = -1;
                } else {
                    int i3 = f97842 + 69;
                    f97843 = i3 % 128;
                    if (i3 % 2 != 0) {
                        b3 = 57;
                    }
                }
                break;
            case -1679773410:
                if (!str.equals(m92405(14 - (ViewConfiguration.getKeyRepeatDelay() >> 16), (byte) (68 - TextUtils.lastIndexOf("", '0')), "\u0001\b\u000e\u0017\u0004\u0007\u0001\t\u000b\u0005\b\f\u0001\u0010").intern())) {
                    b3 = -1;
                } else {
                    b3 = 8;
                }
                break;
            case -1457409854:
                if (!str.equals(m92404("錃鍤磞橾姽\uee10簃혜\ud878╩ೳ唚Ո큇쟞᠙牱貾窨쿲", (ViewConfiguration.getKeyRepeatTimeout() >> 16) + 1).intern())) {
                    b3 = -1;
                } else {
                    b3 = 1;
                }
                break;
            case -1033133001:
                if (!str.equals(m92405(View.MeasureSpec.getSize(0) + 12, (byte) (67 - TextUtils.getCapsMode("", 0, 0)), "\u0001\b\u0012\u0017\u000e\u0010\u0005\u0015\u0007\b\u0006\u000b").intern())) {
                    b3 = -1;
                } else {
                    b3 = 4;
                }
                break;
            case -869156349:
                if (!str.equals(m92404("㴷㵃\uf3a9\ue103\uea08\ue028쿈\ud814癌긞", -(ExpandableListView.getPackedPositionForChild(0, 0) > 0L ? 1 : (ExpandableListView.getPackedPositionForChild(0, 0) == 0L ? 0 : -1))).intern())) {
                    b3 = -1;
                } else {
                    f97842 = (f97843 + 69) % 128;
                    b3 = Ascii.f52480CR;
                }
                break;
            case -303276684:
                if (!str.equals(m92404("阼陛䠡媁↾졯р\uf06d\udd4dᖜ璷獯`\ue0a9뾖㹔睥뱔˱\ue989먞睟嗔钓\ue135쉭", 1 - TextUtils.getOffsetAfter("", 0)).intern())) {
                    b3 = -1;
                } else {
                    b3 = 3;
                }
                break;
            case 91962794:
                if (!str.equals(m92404("欁武缪涊ᄅ㭕㓻͊⁹⊒䐆职﵄힢輧쵉詴譏", 1 - (ViewConfiguration.getTapTimeout() >> 16)).intern())) {
                    b3 = -1;
                } else {
                    b3 = 9;
                }
                break;
            case 701278346:
                if (!str.equals(m92405(16 - MotionEvent.axisFromString(""), (byte) (32 - (ViewConfiguration.getWindowTouchSlop() >> 8)), "\u0001\b\u000b\u0017\u0002\u0017\u0002\u0003\u0003\u0004\u0000\t\u0085\u0085\b\u0011\u0084").intern())) {
                    b3 = -1;
                } else {
                    b3 = 6;
                }
                break;
            case 1006114614:
                if (!str.equals(m92405(Color.red(0) + 16, (byte) (1 - (ViewConfiguration.getTapTimeout() >> 16)), "\u0001\b\u000b\u0012\f\t\b\u0007\u0003\u000e\n\t\u0013\u0007\u000b\u0005").intern())) {
                    b3 = -1;
                } else {
                    f97843 = (f97842 + 13) % 128;
                    b3 = 0;
                }
                break;
            case 1009851624:
                if (!str.equals(m92404("櫌檿珛慻郦\ue4ea딘\udce8↽\u2e66엯忪ﲐ\udb53໎ዑ讕螮뎩씌䛮䲥\ue48c렖᷅聯", -TextUtils.lastIndexOf("", '0', 0, 0)).intern())) {
                    b3 = -1;
                } else {
                    b3 = 2;
                }
                break;
            case 1314266045:
                if (!str.equals(m92404("䚇䛴囊䑪ᕄ륔ズ腒\u0de0\u0b50䁑ɂ탛﹈譥", (SystemClock.currentThreadTimeMillis() > (-1L) ? 1 : (SystemClock.currentThreadTimeMillis() == (-1L) ? 0 : -1))).intern())) {
                    b3 = -1;
                } else {
                    b3 = 10;
                }
                break;
            case 1402845873:
                if (!str.equals(m92405((ViewConfiguration.getScrollFriction() > 0.0f ? 1 : (ViewConfiguration.getScrollFriction() == 0.0f ? 0 : -1)) + 10, (byte) ((AudioTrack.getMinVolume() > 0.0f ? 1 : (AudioTrack.getMinVolume() == 0.0f ? 0 : -1)) + 57), "\u0015\b\u000b\u0017\u0001\u0012\u0002\u0004\u000e\n¦").intern())) {
                    b3 = -1;
                } else {
                    f97842 = (f97843 + 49) % 128;
                    b3 = Ascii.f52493VT;
                }
                break;
            case 1641431166:
                if (!str.equals(m92405(18 - (AudioTrack.getMaxVolume() > 0.0f ? 1 : (AudioTrack.getMaxVolume() == 0.0f ? 0 : -1)), (byte) (9 - (ViewConfiguration.getMaximumDrawingCacheSize() >> 24)), "\u0015\b\u000b\u0017\u0002\u0017\u0002\u0003\u0003\u0004\u0000\tnn\b\u0011m").intern())) {
                    b3 = -1;
                } else {
                    b3 = 7;
                }
                break;
            case 1712841667:
                if (!str.equals(m92404("䈺䉝靵藕\udc46Ҳ隸㲼ॊ쫾襃뾩푷㿶䉿\uf2ae", Color.blue(0) + 1).intern())) {
                    b3 = -1;
                } else {
                    b3 = 5;
                }
                break;
            default:
                b3 = -1;
                break;
        }
        switch (b3) {
            case 0:
                m92415((String) C13078da.m92277(list, 0, String.class));
                return null;
            case 1:
                return m92409();
            case 2:
                m92406((String) C13078da.m92277(list, 0, String.class));
                return null;
            case 3:
                return m92411();
            case 4:
                m92414((Double) C13078da.m92277(list, 0, Double.class));
                f97842 = (f97843 + 79) % 128;
                return null;
            case 5:
                return m92408();
            case 6:
                m92410(((Boolean) C13078da.m92277(list, 0, Boolean.class)).booleanValue());
                return null;
            case 7:
                return Boolean.valueOf(m92403());
            case 8:
                m92413((String) C13078da.m92277(list, 0, String.class));
                return null;
            case 9:
                return m92401();
            case 10:
                m92416(((Boolean) C13078da.m92277(list, 0, Boolean.class)).booleanValue());
                break;
            case 11:
                break;
            case 12:
                return m92402();
            case 13:
                return m92412();
            default:
                return null;
        }
        return Boolean.valueOf(m92407());
    }

    /* JADX INFO: renamed from: ﾇ */
    public final void m92414(Double d3) {
        int i3 = f97843 + BuildConfig.API_LEVEL;
        f97842 = i3 % 128;
        if (i3 % 2 != 0) {
            this.f97851 = d3.doubleValue();
        } else {
            this.f97851 = d3.doubleValue();
            throw null;
        }
    }

    /* JADX INFO: renamed from: ﾇ */
    public final void m92415(String str) {
        int i3 = f97843 + 77;
        f97842 = i3 % 128;
        int i4 = i3 % 2;
        this.f97850 = str;
        if (i4 == 0) {
            int i5 = 43 / 0;
        }
    }

    /* JADX INFO: renamed from: ﾒ */
    public final void m92416(boolean z2) {
        int i3 = f97843 + 87;
        f97842 = i3 % 128;
        int i4 = i3 % 2;
        this.f97847 = z2;
        if (i4 == 0) {
            int i5 = 46 / 0;
        }
    }
}
