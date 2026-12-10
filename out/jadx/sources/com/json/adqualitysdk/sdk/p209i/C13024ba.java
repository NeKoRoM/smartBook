package com.json.adqualitysdk.sdk.p209i;

import android.graphics.Color;
import android.graphics.PointF;
import android.graphics.drawable.Drawable;
import android.media.AudioTrack;
import android.os.Process;
import android.os.SystemClock;
import android.text.TextUtils;
import android.util.TypedValue;
import android.view.Gravity;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.widget.ExpandableListView;
import com.json.InterfaceC13347c3;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: renamed from: com.ironsource.adqualitysdk.sdk.i.ba */
/* JADX INFO: loaded from: classes10.dex */
public final class C13024ba {

    /* JADX INFO: renamed from: ﮐ */
    private static char f96796 = 0;

    /* JADX INFO: renamed from: ﱟ */
    private static int f96797 = 1;

    /* JADX INFO: renamed from: ﱡ */
    private static char[] f96798;

    /* JADX INFO: renamed from: ﺙ */
    private static long f96799;

    /* JADX INFO: renamed from: ﻏ */
    private static int f96800;

    /* JADX INFO: renamed from: ﻐ */
    private static Map<String, List<? extends InterfaceC13162gd>> f96801;

    /* JADX INFO: renamed from: ﻛ */
    private static char f96802;

    /* JADX INFO: renamed from: ｋ */
    private static char f96803;

    /* JADX INFO: renamed from: ﾇ */
    private static List<String> f96804;

    /* JADX INFO: renamed from: ﾒ */
    private static char f96805;

    static {
        m91191();
        f96804 = Arrays.asList(m91196("\uf418Ɋ歪\uf230샡ڸ晄\uf5d5\uf7d5龱\uef3b\u20f8\ue8eci", (AudioTrack.getMaxVolume() > 0.0f ? 1 : (AudioTrack.getMaxVolume() == 0.0f ? 0 : -1)) + 13).intern(), m91195((char) (AudioTrack.getMinVolume() > 0.0f ? 1 : (AudioTrack.getMinVolume() == 0.0f ? 0 : -1)), 11 - (ViewConfiguration.getMinimumFlingVelocity() >> 16), Gravity.getAbsoluteGravity(0, 0)).intern(), m91195((char) ((AudioTrack.getMaxVolume() > 0.0f ? 1 : (AudioTrack.getMaxVolume() == 0.0f ? 0 : -1)) + 14768), 15 - Drawable.resolveOpacity(0, 0), (Process.getElapsedCpuTime() > 0L ? 1 : (Process.getElapsedCpuTime() == 0L ? 0 : -1)) + 10).intern());
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put(m91196("\uf418Ɋ캰耉\ue323᭰", 5 - Color.argb(0, 0, 0, 0)).intern(), m91197(new C13154fw()));
        linkedHashMap.put(m91195((char) ((-1) - TextUtils.lastIndexOf("", '0', 0, 0)), 9 - (ViewConfiguration.getKeyRepeatTimeout() >> 16), TextUtils.lastIndexOf("", '0', 0) + 27).intern(), m91197(new C13159ga()));
        linkedHashMap.put(m91195((char) ((Process.myTid() >> 22) + 54339), (ViewConfiguration.getMaximumDrawingCacheSize() >> 24) + 8, Color.blue(0) + 35).intern(), m91197(new C13161gc()));
        linkedHashMap.put(m91196("麞賍\uf11d\ue6ad詮⍫孖賘⫷\ue3c3", (ViewConfiguration.getFadingEdgeLength() >> 16) + 9).intern(), m91197(new AbstractC13157fz.c(), new AbstractC13157fz.d()));
        linkedHashMap.put(m91196("涾줤햜㠭ﭺᣚ㆞꽱\ue4e3ቛ", KeyEvent.normalizeMetaState(0) + 10).intern(), m91197(new C13160gb()));
        linkedHashMap.put(m91195((char) ((ViewConfiguration.getWindowTouchSlop() >> 8) + 27910), 10 - (ViewConfiguration.getKeyRepeatTimeout() >> 16), KeyEvent.keyCodeFromString("") + 43).intern(), m91197(new C13156fy()));
        linkedHashMap.put(m91195((char) (Color.alpha(0) + 9015), ((byte) KeyEvent.getModifierMetaStateMask()) + 9, ExpandableListView.getPackedPositionType(0L) + 53).intern(), m91197(new C13165gg()));
        linkedHashMap.put(m91195((char) (34711 - (ViewConfiguration.getTouchSlop() >> 8)), 8 - (ViewConfiguration.getZoomControlsTimeout() > 0L ? 1 : (ViewConfiguration.getZoomControlsTimeout() == 0L ? 0 : -1)), 61 - View.MeasureSpec.makeMeasureSpec(0, 0)).intern(), m91197(new C13163ge()));
        linkedHashMap.put(m91195((char) (12516 - TextUtils.getOffsetBefore("", 0)), (ViewConfiguration.getJumpTapTimeout() >> 16) + 6, 69 - (SystemClock.currentThreadTimeMillis() > (-1L) ? 1 : (SystemClock.currentThreadTimeMillis() == (-1L) ? 0 : -1))).intern(), m91197(new C13164gf()));
        linkedHashMap.put(m91196("쇙䑭\ued88舗危蜫", 7 - (AudioTrack.getMaxVolume() > 0.0f ? 1 : (AudioTrack.getMaxVolume() == 0.0f ? 0 : -1))).intern(), m91197(new C13166gh()));
        linkedHashMap.put(m91195((char) ((ExpandableListView.getPackedPositionForGroup(0) > 0L ? 1 : (ExpandableListView.getPackedPositionForGroup(0) == 0L ? 0 : -1)) + 35542), 5 - MotionEvent.axisFromString(""), 74 - TextUtils.getOffsetBefore("", 0)).intern(), m91197(new C13168gj()));
        linkedHashMap.put(m91196("䢄關\ue4e3ቛㅍ\uf550⇪嚭꼭\uf696⫷\ue3c3", (ExpandableListView.getPackedPositionForChild(0, 0) > 0L ? 1 : (ExpandableListView.getPackedPositionForChild(0, 0) == 0L ? 0 : -1)) + 12).intern(), m91197(new C13169gk()));
        linkedHashMap.put(m91195((char) ((-16733797) - Color.rgb(0, 0, 0)), 9 - (ExpandableListView.getPackedPositionForChild(0, 0) > 0L ? 1 : (ExpandableListView.getPackedPositionForChild(0, 0) == 0L ? 0 : -1)), View.MeasureSpec.getMode(0) + 80).intern(), m91197(new C13170gl()));
        linkedHashMap.put(m91196("뵗梯컯ঘ", (ViewConfiguration.getPressedStateDuration() >> 16) + 4).intern(), m91197(new C13171gm()));
        linkedHashMap.put(m91196("ፖ䣼鶉턛\ue96c⨹ㅍ\uf550玆उ", 9 - Color.argb(0, 0, 0, 0)).intern(), m91197(new C13167gi.b(), new C13167gi.e()));
        linkedHashMap.put(m91196("캰耉ꪨဣ휵緊", (ViewConfiguration.getScrollDefaultDelay() >> 16) + 6).intern(), m91197(new C13173go()));
        linkedHashMap.put(m91196("櫨Ꜵფ꾳ꜘ뼾\ue60b˼", (ViewConfiguration.getTapTimeout() >> 16) + 8).intern(), m91197(new C13175gq()));
        linkedHashMap.put(m91195((char) (ViewConfiguration.getJumpTapTimeout() >> 16), 5 - TextUtils.indexOf("", "", 0), 90 - Color.blue(0)).intern(), m91197(new C13172gn()));
        linkedHashMap.put(m91196("䆝暷ᖑ\ue959ⲳ焰꼭\uf696⫷\ue3c3", 10 - (ViewConfiguration.getZoomControlsTimeout() > 0L ? 1 : (ViewConfiguration.getZoomControlsTimeout() == 0L ? 0 : -1))).intern(), m91197(new C13176gr()));
        linkedHashMap.put(m91195((char) TextUtils.getTrimmedLength(""), 5 - (ExpandableListView.getPackedPositionForChild(0, 0) > 0L ? 1 : (ExpandableListView.getPackedPositionForChild(0, 0) == 0L ? 0 : -1)), 95 - KeyEvent.normalizeMetaState(0)).intern(), m91197(new C13174gp()));
        linkedHashMap.put(m91195((char) View.MeasureSpec.makeMeasureSpec(0, 0), 12 - View.MeasureSpec.getMode(0), (TypedValue.complexToFloat(0) > 0.0f ? 1 : (TypedValue.complexToFloat(0) == 0.0f ? 0 : -1)) + 101).intern(), m91197(new C13177gs()));
        linkedHashMap.put(m91195((char) (32081 - Color.argb(0, 0, 0, 0)), 6 - (ViewConfiguration.getMaximumFlingVelocity() >> 16), KeyEvent.getDeadChar(0, 0) + 113).intern(), m91197(new C13181gw()));
        linkedHashMap.put(m91195((char) (ViewConfiguration.getScrollDefaultDelay() >> 16), 7 - (PointF.length(0.0f, 0.0f) > 0.0f ? 1 : (PointF.length(0.0f, 0.0f) == 0.0f ? 0 : -1)), 119 - (ViewConfiguration.getJumpTapTimeout() >> 16)).intern(), m91197(new C13180gv()));
        linkedHashMap.put(m91196("㴶퇹趿綏꩓\ue590ᛏﱜ", View.getDefaultSize(0, 0) + 8).intern(), m91197(new C13179gu(), new C13179gu.e()));
        linkedHashMap.put(m91195((char) Color.blue(0), 6 - (AudioTrack.getMinVolume() > 0.0f ? 1 : (AudioTrack.getMinVolume() == 0.0f ? 0 : -1)), 126 - Color.alpha(0)).intern(), m91197(new AbstractC13178gt.d(), new AbstractC13178gt.b()));
        linkedHashMap.put(m91195((char) (58743 - Drawable.resolveOpacity(0, 0)), 5 - (ExpandableListView.getPackedPositionForChild(0, 0) > 0L ? 1 : (ExpandableListView.getPackedPositionForChild(0, 0) == 0L ? 0 : -1)), 132 - (ViewConfiguration.getDoubleTapTimeout() >> 16)).intern(), m91197(new C13186ha()));
        f96801 = Collections.unmodifiableMap(linkedHashMap);
        f96800 = (f96797 + 113) % 128;
    }

    /* JADX INFO: renamed from: ﺙ */
    static void m91191() {
        f96802 = (char) 20532;
        f96805 = (char) 41361;
        f96796 = (char) 39325;
        f96803 = (char) 1719;
        f96798 = new char[]{'A', 6294, 12725, 19077, 25504, 31963, 38366, 44795, 51188, 57544, 63783, 14832, 8487, 2052, 29492, 23057, 17770, 44143, 38730, 65093, 55666, 49313, 11169, 4778, 32143, 25851, 'A', 6303, 12677, 19116, 25511, 31956, 38381, 44782, 51171, 54274, 52417, 58839, 40665, 47076, 43151, 16774, 31411, 27973, 30108, 23683, 10146, 3770, 4574, 63685, 50167, 43749, 36336, 9073, 15268, 4784, 27012, 16541, 24546, 46836, 36290, 34769, 40708, 46618, 52531, 58397, 64324, 4703, 12450, 10367, 374, 31319, 21357, 19514, 35487, 37450, 47999, 49263, 59772, 62981, 43474, 45339, 38928, 58147, 51712, 54606, 15426, 1911, 28264, 18812, 'O', 6293, 12689, 19108, 25521, 'S', 6303, 12677, 19127, 25532, 31957, 'S', 6279, 12692, 19123, 25530, 31995, 38363, 44795, 51171, 57581, 63769, 4611, 32005, 26050, 19653, 14317, 7926, 402, 'T', 6295, 12682, 19125, 25517, 31956, 38360, 'V', 6279, 12682, 19121, 25508, 31967, 58670, 64996, 54525, 44997, 34522, 39349};
        f96799 = 3070752619713992946L;
    }

    /* JADX INFO: renamed from: ﻐ */
    static String m91192() {
        int i3 = f96800 + 27;
        f96797 = i3 % 128;
        String strIntern = m91196("\uf418Ɋ۳돿뤣\uf3df趿綏\ue2c8\u2fd7샡ڸ晄\uf5d5ᵘﳂ", i3 % 2 == 0 ? 119 % Color.blue(0) : 15 - Color.blue(0)).intern();
        f96797 = (f96800 + InterfaceC13347c3.d.b.INSTANCE_SUCCESSFUL_RECOVERY_ERROR) % 128;
        return strIntern;
    }

    /* JADX INFO: renamed from: ﻛ */
    static List<InterfaceC13162gd> m91193() {
        List<InterfaceC13162gd> listAsList = Arrays.asList(new C13155fx(), new C13153fv(), new C13152fu());
        int i3 = f96797 + 43;
        f96800 = i3 % 128;
        if (i3 % 2 == 0) {
            return listAsList;
        }
        throw null;
    }

    /* JADX INFO: renamed from: ｋ */
    static InterfaceC13162gd m91194() {
        C13151ft c13151ft = new C13151ft();
        f96800 = (f96797 + 53) % 128;
        return c13151ft;
    }

    /* JADX INFO: renamed from: ｋ */
    private static String m91195(char c3, int i3, int i4) {
        String str;
        synchronized (C13077d.f97765) {
            try {
                char[] cArr = new char[i3];
                C13077d.f97764 = 0;
                while (true) {
                    int i5 = C13077d.f97764;
                    if (i5 < i3) {
                        cArr[i5] = (char) ((((long) f96798[i4 + i5]) ^ (((long) i5) * f96799)) ^ ((long) c3));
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
    private static String m91196(String str, int i3) {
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
                            char c5 = (char) (c3 - (((c4 + i5) ^ ((c4 << 4) + f96802)) ^ ((c4 >>> 5) + f96796)));
                            cArr3[1] = c5;
                            cArr3[0] = (char) (c4 - (((c5 >>> 5) + f96805) ^ ((c5 + i5) ^ ((c5 << 4) + f96803))));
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

    /* JADX INFO: renamed from: ﾇ */
    private static List<? extends InterfaceC13162gd> m91197(InterfaceC13162gd... interfaceC13162gdArr) {
        f96800 = (f96797 + InterfaceC13347c3.d.b.INSTANCE_AUCTION_RESPONSE_WATERFALL) % 128;
        List<? extends InterfaceC13162gd> listAsList = Arrays.asList(interfaceC13162gdArr);
        int i3 = f96800 + 105;
        f96797 = i3 % 128;
        if (i3 % 2 != 0) {
            return listAsList;
        }
        throw null;
    }

    /* JADX INFO: renamed from: ﾇ */
    static Map<String, List<InterfaceC13162gd>> m91198() {
        String str;
        List<? extends InterfaceC13162gd> list;
        ArrayList arrayList = new ArrayList(f96801.keySet());
        HashMap map = new HashMap();
        Iterator it = arrayList.iterator();
        int i3 = f96800 + 45;
        while (true) {
            f96797 = i3 % 128;
            do {
                if (!it.hasNext()) {
                    f96800 = (f96797 + 49) % 128;
                    return map;
                }
                str = (String) it.next();
                list = f96801.get(str);
            } while (list == null);
            ArrayList arrayList2 = new ArrayList();
            for (InterfaceC13162gd interfaceC13162gd : list) {
                if (m91200(interfaceC13162gd)) {
                    int i4 = f96797 + 57;
                    f96800 = i4 % 128;
                    if (i4 % 2 != 0) {
                        arrayList2.add(interfaceC13162gd);
                        int i5 = 56 / 0;
                    } else {
                        arrayList2.add(interfaceC13162gd);
                    }
                }
            }
            map.put(str, arrayList2);
            i3 = f96800 + 53;
        }
    }

    /* JADX INFO: renamed from: ﾒ */
    static List<String> m91199() {
        int i3 = f96800 + 87;
        int i4 = i3 % 128;
        f96797 = i4;
        if (i3 % 2 == 0) {
            throw null;
        }
        List<String> list = f96804;
        int i5 = i4 + 71;
        f96800 = i5 % 128;
        if (i5 % 2 != 0) {
            int i6 = 2 / 0;
        }
        return list;
    }

    /* JADX INFO: renamed from: ﾒ */
    public static boolean m91200(InterfaceC13162gd interfaceC13162gd) {
        try {
            if (Prode.m90742()) {
                f96800 = (f96797 + 119) % 128;
                interfaceC13162gd.mo92610();
                f96797 = (f96800 + 1) % 128;
            } else {
                Class.forName(interfaceC13162gd.mo92608());
            }
            return true;
        } catch (Throwable unused) {
            return false;
        }
    }
}
