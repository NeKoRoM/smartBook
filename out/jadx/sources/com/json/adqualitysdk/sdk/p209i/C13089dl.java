package com.json.adqualitysdk.sdk.p209i;

import android.graphics.Color;
import android.graphics.ImageFormat;
import android.graphics.PointF;
import android.graphics.drawable.Drawable;
import android.media.AudioTrack;
import android.os.Process;
import android.os.SystemClock;
import android.text.AndroidCharacter;
import android.text.TextUtils;
import android.util.Pair;
import android.util.TypedValue;
import android.view.Gravity;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.widget.ExpandableListView;
import com.google.android.gms.games.GamesActivityResultCodes;
import com.json.InterfaceC13347c3;
import com.json.mediationsdk.logger.IronSourceError;
import io.appmetrica.analytics.BuildConfig;
import java.io.UnsupportedEncodingException;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: renamed from: com.ironsource.adqualitysdk.sdk.i.dl */
/* JADX INFO: loaded from: classes13.dex */
public final class C13089dl {

    /* JADX INFO: renamed from: ﮐ */
    private static char[] f97886 = null;

    /* JADX INFO: renamed from: ﱟ */
    private static int f97887 = 1;

    /* JADX INFO: renamed from: ﱡ */
    private static int f97888;

    /* JADX INFO: renamed from: ﺙ */
    private static long f97889;

    /* JADX INFO: renamed from: ｋ */
    private static Map<AbstractC13149fr, AbstractC13149fr> f97890;

    /* JADX INFO: renamed from: ﾇ */
    private static Map<AbstractC13103dz, AbstractC13103dz> f97891;

    /* JADX INFO: renamed from: ﻐ */
    private String f97892;

    /* JADX INFO: renamed from: ﻛ */
    private String f97893;

    /* JADX INFO: renamed from: ﾒ */
    private int f97894 = 0;

    /* JADX INFO: renamed from: com.ironsource.adqualitysdk.sdk.i.dl$a */
    /* JADX INFO: loaded from: classes3.dex */
    interface a<T> {
        /* JADX INFO: renamed from: ﻛ */
        T mo92481(List<C13097dt> list);
    }

    static {
        m92458();
        f97891 = new HashMap();
        f97890 = new HashMap();
        int i3 = f97887 + 1;
        f97888 = i3 % 128;
        if (i3 % 2 != 0) {
            throw null;
        }
    }

    public C13089dl(String str, String str2) {
        this.f97893 = str;
        this.f97892 = str2;
    }

    /* JADX INFO: renamed from: リ */
    private boolean m92435(List<C13097dt> list) {
        if (this.f97894 < list.size()) {
            f97888 = (f97887 + 7) % 128;
            return true;
        }
        f97887 = (f97888 + 71) % 128;
        return false;
    }

    /* JADX INFO: renamed from: ヮ */
    private C13097dt m92436(List<C13097dt> list) {
        f97887 = (f97888 + 39) % 128;
        try {
            if (!m92435(list)) {
                return null;
            }
            f97887 = (f97888 + 47) % 128;
            return list.get(this.f97894);
        } catch (Exception e3) {
            m92461(m92468((char) (31247 - (ViewConfiguration.getScrollDefaultDelay() >> 16)), 37 - Drawable.resolveOpacity(0, 0), 1202 - Gravity.getAbsoluteGravity(0, 0)).intern(), e3);
            return null;
        }
    }

    /* JADX INFO: renamed from: 乁 */
    private C13097dt m92437(List<C13097dt> list) {
        try {
            if (!m92435(list)) {
                m92461(m92468((char) (ExpandableListView.getPackedPositionChild(0L) + 1), (KeyEvent.getMaxKeyCode() >> 16) + 24, 1143 - (ExpandableListView.getPackedPositionForChild(0, 0) > 0L ? 1 : (ExpandableListView.getPackedPositionForChild(0, 0) == 0L ? 0 : -1))).intern(), (Throwable) null);
                int i3 = f97888 + 105;
                f97887 = i3 % 128;
                if (i3 % 2 != 0) {
                    return null;
                }
                throw null;
            }
            int i4 = f97887 + 21;
            f97888 = i4 % 128;
            if (i4 % 2 != 0) {
                int i5 = this.f97894;
                this.f97894 = i5 / 0;
                return list.get(i5);
            }
            int i6 = this.f97894;
            this.f97894 = i6 + 1;
            return list.get(i6);
        } catch (Exception e3) {
            m92461(m92468((char) (ViewConfiguration.getJumpTapTimeout() >> 16), (AudioTrack.getMinVolume() > 0.0f ? 1 : (AudioTrack.getMinVolume() == 0.0f ? 0 : -1)) + 34, (Process.myTid() >> 22) + 1168).intern(), e3);
        }
    }

    /* JADX INFO: renamed from: 爫 */
    private Map<String, AbstractC13103dz> m92438(List<C13097dt> list) {
        HashMap map = new HashMap();
        Iterator it = m92469(list, m92468((char) (42389 - (ViewConfiguration.getGlobalActionKeyTimeout() > 0L ? 1 : (ViewConfiguration.getGlobalActionKeyTimeout() == 0L ? 0 : -1))), -TextUtils.lastIndexOf("", '0', 0, 0), (KeyEvent.getMaxKeyCode() >> 16) + 764).intern(), new a<Pair<String, AbstractC13103dz>>() { // from class: com.ironsource.adqualitysdk.sdk.i.dl.4
            @Override // com.json.adqualitysdk.sdk.p209i.C13089dl.a
            /* JADX INFO: renamed from: ﻛ */
            public final /* synthetic */ Pair<String, AbstractC13103dz> mo92481(List list2) {
                return C13089dl.m92453(C13089dl.this, list2);
            }
        }).iterator();
        f97888 = (f97887 + 65) % 128;
        while (!(!it.hasNext())) {
            int i3 = f97887 + 117;
            f97888 = i3 % 128;
            if (i3 % 2 != 0) {
                Pair pair = (Pair) it.next();
                map.put(pair.first, pair.second);
                throw null;
            }
            Pair pair2 = (Pair) it.next();
            map.put(pair2.first, pair2.second);
        }
        return map;
    }

    /* JADX INFO: renamed from: ﬤ */
    private List<AbstractC13103dz> m92439(List<C13097dt> list) {
        List<AbstractC13103dz> listM92469 = m92469(list, m92468((char) (31095 - View.getDefaultSize(0, 0)), View.combineMeasuredStates(0, 0) + 1, 774 - ExpandableListView.getPackedPositionGroup(0L)).intern(), new a<AbstractC13103dz>() { // from class: com.ironsource.adqualitysdk.sdk.i.dl.3

            /* JADX INFO: renamed from: ﮐ */
            private static int f97902 = 0;

            /* JADX INFO: renamed from: ﱟ */
            private static int f97903 = 1;

            /* JADX INFO: renamed from: ﻛ */
            private static char[] f97904 = {186, 237, 229, 218, 216, 233, 217, 149, 225, 214, 232, 164, 235, 231, 215, 234, 222};

            /* JADX INFO: renamed from: ｋ */
            private static int f97905 = 117;

            /* JADX INFO: renamed from: ﾇ */
            private static boolean f97906 = true;

            /* JADX INFO: renamed from: ﾒ */
            private static boolean f97907 = true;

            /* JADX INFO: renamed from: ﾇ */
            private AbstractC13103dz m92482(List<C13097dt> list2) {
                f97903 = (f97902 + 77) % 128;
                AbstractC13103dz abstractC13103dzM92470 = C13089dl.m92470(C13089dl.this, list2);
                if (!(abstractC13103dzM92470 instanceof C13101dx)) {
                    f97902 = (f97903 + 125) % 128;
                    if (!(abstractC13103dzM92470 instanceof C13110ef)) {
                        C13089dl c13089dl = C13089dl.this;
                        StringBuilder sb = new StringBuilder();
                        sb.append(m92483(null, null, (-16777089) - Color.rgb(0, 0, 0), "\u0088\u0087\u0084\u008d\u0091\u0084\u0085\u0084\u008e\u0088\u0086\u0090\u008f\u0088\u008e\u008a\u008d\u008c\u008b\u008b\u008a\u0089\u0085\u0088\u0087\u0084\u0086\u0085\u0084\u0083\u0082\u0081").intern());
                        sb.append(abstractC13103dzM92470);
                        C13089dl.m92475(c13089dl, sb.toString());
                        return null;
                    }
                }
                f97902 = (f97903 + 99) % 128;
                return abstractC13103dzM92470;
            }

            /* JADX INFO: renamed from: ﾒ */
            private static String m92483(String str, int[] iArr, int i3, String str2) throws UnsupportedEncodingException {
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
                        char[] cArr2 = f97904;
                        int i4 = f97905;
                        if (f97906) {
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
                        if (f97907) {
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

            @Override // com.json.adqualitysdk.sdk.p209i.C13089dl.a
            /* JADX INFO: renamed from: ﻛ */
            public final /* synthetic */ AbstractC13103dz mo92481(List list2) {
                int i3 = f97903 + 77;
                f97902 = i3 % 128;
                if (i3 % 2 == 0) {
                    return m92482(list2);
                }
                m92482(list2);
                throw null;
            }
        });
        f97888 = (f97887 + InterfaceC13347c3.d.b.INSTANCE_AUCTION_RESPONSE_WATERFALL) % 128;
        return listM92469;
    }

    /* JADX INFO: renamed from: טּ */
    private Pair<String, AbstractC13103dz> m92440(List<C13097dt> list) {
        int i3 = f97888 + InterfaceC13347c3.d.b.INSTANCE_AUCTION_RESPONSE_WATERFALL;
        f97887 = i3 % 128;
        if (i3 % 2 == 0) {
            m92437(list).m92524();
            throw null;
        }
        C13097dt c13097dtM92437 = m92437(list);
        if (!c13097dtM92437.m92524()) {
            StringBuilder sb = new StringBuilder();
            sb.append(m92468((char) (TextUtils.lastIndexOf("", '0') + 41156), 25 - (ViewConfiguration.getZoomControlsTimeout() > 0L ? 1 : (ViewConfiguration.getZoomControlsTimeout() == 0L ? 0 : -1)), (ViewConfiguration.getGlobalActionKeyTimeout() > 0L ? 1 : (ViewConfiguration.getGlobalActionKeyTimeout() == 0L ? 0 : -1)) + 1046).intern());
            sb.append(c13097dtM92437);
            m92461(sb.toString(), (Throwable) null);
        }
        String strM92525 = c13097dtM92437.m92525();
        m92456(list, m92468((char) (TextUtils.lastIndexOf("", '0', 0, 0) + 1), 1 - TextUtils.indexOf("", ""), TextUtils.lastIndexOf("", '0') + 1072).intern(), strM92525, m92468((char) (21966 - TextUtils.lastIndexOf("", '0', 0)), (ViewConfiguration.getGlobalActionKeyTimeout() > 0L ? 1 : (ViewConfiguration.getGlobalActionKeyTimeout() == 0L ? 0 : -1)) + 47, 1071 - Process.getGidForName("")).intern());
        Pair<String, AbstractC13103dz> pair = new Pair<>(strM92525, m92478(list));
        f97888 = (f97887 + 85) % 128;
        return pair;
    }

    /* JADX WARN: Code duplicated, block: B:19:0x0091  */
    /* JADX WARN: Code duplicated, block: B:76:0x020c  */
    /* JADX INFO: renamed from: סּ */
    private AbstractC13103dz m92441(List<C13097dt> list) {
        byte b3;
        byte b4;
        try {
            C13097dt c13097dtM92437 = m92437(list);
            C13090dm c13090dmM92485 = C13090dm.m92485(this.f97892, c13097dtM92437.m92521());
            if (c13097dtM92437.m92515()) {
                String strM92525 = c13097dtM92437.m92525();
                String strM92526 = m92437(list).m92525();
                int iHashCode = strM92526.hashCode();
                if (iHashCode != 40) {
                    if (iHashCode == 61 && strM92526.equals(m92468((char) (58731 - View.MeasureSpec.getSize(0)), 1 - Color.blue(0), 790 - (ViewConfiguration.getMaximumDrawingCacheSize() >> 24)).intern())) {
                        f97887 = (f97888 + 15) % 128;
                        b4 = 0;
                    } else {
                        b4 = -1;
                    }
                } else if (strM92526.equals(m92468((char) (45632 - View.MeasureSpec.getMode(0)), 1 - (ViewConfiguration.getScrollDefaultDelay() >> 16), 109 - TextUtils.lastIndexOf("", '0', 0, 0)).intern())) {
                    b4 = 1;
                } else {
                    b4 = -1;
                }
                if (b4 == 0) {
                    return m92466(new C13102dy((C13110ef) m92466(new C13110ef(strM92525, c13090dmM92485)), m92478(list), c13090dmM92485));
                }
                if (b4 == 1) {
                    return m92466(new C13099dv(strM92525, m92455(list, m92468((char) TextUtils.indexOf("", "", 0, 0), 1 - TextUtils.getTrimmedLength(""), (KeyEvent.getMaxKeyCode() >> 16) + 151).intern()), c13090dmM92485));
                }
                this.f97894--;
                return m92466(new C13110ef(strM92525, c13090dmM92485));
            }
            if (c13097dtM92437.m92526()) {
                return m92454(c13097dtM92437);
            }
            if (c13097dtM92437.m92518()) {
                return m92466(new C13101dx(c13097dtM92437.m92525(), c13090dmM92485));
            }
            if (!(!c13097dtM92437.m92514())) {
                int i3 = f97887 + 63;
                f97888 = i3 % 128;
                if (i3 % 2 == 0) {
                    return m92462(c13097dtM92437, list);
                }
                m92462(c13097dtM92437, list);
                throw null;
            }
            if (!c13097dtM92437.m92520()) {
                StringBuilder sb = new StringBuilder();
                sb.append(m92468((char) KeyEvent.keyCodeFromString(""), 18 - (ViewConfiguration.getGlobalActionKeyTimeout() > 0L ? 1 : (ViewConfiguration.getGlobalActionKeyTimeout() == 0L ? 0 : -1)), (ViewConfiguration.getScrollDefaultDelay() >> 16) + 832).intern());
                sb.append(c13097dtM92437);
                m92460(sb.toString());
                return null;
            }
            String strM92527 = c13097dtM92437.m92525();
            int iHashCode2 = strM92527.hashCode();
            if (iHashCode2 != 33) {
                if (iHashCode2 != 40) {
                    if (iHashCode2 != 45) {
                        if (iHashCode2 != 91) {
                            if (iHashCode2 == 123 && strM92527.equals(m92468((char) (55106 - (ViewConfiguration.getScrollBarFadeDuration() >> 16)), '1' - AndroidCharacter.getMirror('0'), Color.green(0)).intern())) {
                                b3 = 2;
                            } else {
                                b3 = -1;
                            }
                        } else if (strM92527.equals(m92468((char) (TextUtils.indexOf((CharSequence) "", '0', 0, 0) + 1), 1 - View.MeasureSpec.getSize(0), 788 - TextUtils.indexOf((CharSequence) "", '0', 0, 0)).intern())) {
                            b3 = 1;
                        } else {
                            b3 = -1;
                        }
                    } else if (strM92527.equals(m92468((char) (55342 - TextUtils.indexOf((CharSequence) "", '0', 0, 0)), (ViewConfiguration.getKeyRepeatDelay() >> 16) + 1, 780 - Color.alpha(0)).intern())) {
                        b3 = 4;
                    } else {
                        b3 = -1;
                    }
                } else if (!strM92527.equals(m92468((char) (45631 - TextUtils.indexOf((CharSequence) "", '0', 0)), 1 - KeyEvent.normalizeMetaState(0), 110 - (ViewConfiguration.getKeyRepeatDelay() >> 16)).intern())) {
                    b3 = -1;
                } else {
                    f97887 = (f97888 + 117) % 128;
                    b3 = 0;
                }
            } else if (strM92527.equals(m92468((char) (TextUtils.indexOf("", "", 0) + GamesActivityResultCodes.RESULT_LICENSE_FAILED), (ViewConfiguration.getKeyRepeatTimeout() >> 16) + 1, 790 - TextUtils.lastIndexOf("", '0', 0, 0)).intern())) {
                b3 = 3;
            } else {
                b3 = -1;
            }
            if (b3 == 0) {
                AbstractC13103dz abstractC13103dzM92466 = m92466(new C13108ed(m92478(list), c13090dmM92485));
                m92456(list, m92468((char) (1 - (SystemClock.currentThreadTimeMillis() > (-1L) ? 1 : (SystemClock.currentThreadTimeMillis() == (-1L) ? 0 : -1))), View.combineMeasuredStates(0, 0) + 1, (ViewConfiguration.getTouchSlop() >> 8) + 151).intern(), abstractC13103dzM92466, m92468((char) (TypedValue.complexToFloat(0) > 0.0f ? 1 : (TypedValue.complexToFloat(0) == 0.0f ? 0 : -1)), 18 - (ExpandableListView.getPackedPositionForChild(0, 0) > 0L ? 1 : (ExpandableListView.getPackedPositionForChild(0, 0) == 0L ? 0 : -1)), View.resolveSize(0, 0) + 792).intern());
                return abstractC13103dzM92466;
            }
            if (b3 == 1) {
                return m92466(new C13095dr(m92455(list, m92468((char) KeyEvent.keyCodeFromString(""), Color.alpha(0) + 1, (-16776405) - Color.rgb(0, 0, 0)).intern()), c13090dmM92485));
            }
            if (b3 == 2) {
                return m92466(new C13100dw(m92438(list), c13090dmM92485));
            }
            if (b3 == 3) {
                return m92466(new C13127ew(m92442(list), c13090dmM92485));
            }
            if (b3 == 4) {
                return m92466(new C13125eu(m92466(new C13136fe(0, c13090dmM92485)), m92441(list), c13090dmM92485));
            }
            StringBuilder sb2 = new StringBuilder();
            sb2.append(m92468((char) (5088 - AndroidCharacter.getMirror('0')), (TypedValue.complexToFraction(0, 0.0f, 0.0f) > 0.0f ? 1 : (TypedValue.complexToFraction(0, 0.0f, 0.0f) == 0.0f ? 0 : -1)) + 20, TextUtils.lastIndexOf("", '0', 0, 0) + 813).intern());
            sb2.append(c13097dtM92437.m92525());
            m92460(sb2.toString());
            return null;
        } catch (Exception e3) {
            m92461(m92468((char) (64791 - ((byte) KeyEvent.getModifierMetaStateMask())), 16 - View.getDefaultSize(0, 0), 849 - (ViewConfiguration.getFadingEdgeLength() >> 16)).intern(), e3);
        }
    }

    /* JADX WARN: Code duplicated, block: B:19:0x0087  */
    /* JADX INFO: renamed from: ףּ */
    private AbstractC13103dz m92442(List<C13097dt> list) {
        AbstractC13103dz abstractC13103dzM92441 = m92441(list);
        while (m92435(list)) {
            f97887 = (f97888 + 107) % 128;
            String strM92525 = m92437(list).m92525();
            int iHashCode = strM92525.hashCode();
            byte b3 = 0;
            if (iHashCode != 46) {
                if (iHashCode == 91 && strM92525.equals(m92468((char) View.MeasureSpec.getMode(0), View.combineMeasuredStates(0, 0) + 1, 788 - TextUtils.indexOf((CharSequence) "", '0', 0, 0)).intern())) {
                    int i3 = f97887 + 69;
                    f97888 = i3 % 128;
                    if (i3 % 2 == 0) {
                        b3 = 1;
                    }
                } else {
                    b3 = -1;
                }
            } else if (strM92525.equals(m92468((char) (52293 - MotionEvent.axisFromString("")), (ViewConfiguration.getScrollFriction() > 0.0f ? 1 : (ViewConfiguration.getScrollFriction() == 0.0f ? 0 : -1)), 788 - TextUtils.indexOf("", "")).intern())) {
                f97888 = (f97887 + 69) % 128;
            } else {
                b3 = -1;
            }
            if (b3 == 0) {
                abstractC13103dzM92441 = m92471(abstractC13103dzM92441, list);
            } else {
                if (b3 != 1) {
                    this.f97894--;
                    return abstractC13103dzM92441;
                }
                abstractC13103dzM92441 = m92463(abstractC13103dzM92441, list);
            }
        }
        int i4 = f97888 + 39;
        f97887 = i4 % 128;
        if (i4 % 2 != 0) {
            return abstractC13103dzM92441;
        }
        throw null;
    }

    /* JADX INFO: renamed from: ﭖ */
    private AbstractC13149fr m92443(List<C13097dt> list) {
        m92465(list, m92468((char) View.combineMeasuredStates(0, 0), (ViewConfiguration.getScrollBarFadeDuration() >> 16) + 1, TextUtils.indexOf("", "") + 43).intern(), m92468((char) (Process.myPid() >> 22), 37 - ExpandableListView.getPackedPositionChild(0L), 726 - Color.green(0)).intern());
        AbstractC13149fr abstractC13149frM92472 = m92472(new C13141fj());
        f97888 = (f97887 + 91) % 128;
        return abstractC13149frM92472;
    }

    /* JADX INFO: renamed from: ﭴ */
    private C13142fk m92444(List<C13097dt> list) {
        ArrayList arrayList = new ArrayList();
        C13097dt c13097dtM92436 = m92436(list);
        f97887 = (f97888 + 73) % 128;
        while (!c13097dtM92436.m92523(m92468((char) (View.resolveSizeAndState(0, 0, 0) + 42388), 1 - (ViewConfiguration.getTouchSlop() >> 8), TextUtils.lastIndexOf("", '0') + 765).intern())) {
            f97887 = (f97888 + 83) % 128;
            arrayList.add(m92467(list));
            c13097dtM92436 = m92436(list);
        }
        this.f97894++;
        C13142fk c13142fk = (C13142fk) m92472(new C13142fk(arrayList));
        f97888 = (f97887 + InterfaceC13347c3.d.b.INSTANCE_AUCTION_RESPONSE_WATERFALL) % 128;
        return c13142fk;
    }

    /* JADX WARN: Code duplicated, block: B:42:0x0160  */
    /* JADX INFO: renamed from: ﭸ */
    private AbstractC13103dz m92445(List<C13097dt> list) {
        int i3 = f97888 + 71;
        f97887 = i3 % 128;
        if (i3 % 2 == 0) {
            m92446(list);
            m92435(list);
            throw null;
        }
        AbstractC13103dz abstractC13103dzM92446 = m92446(list);
        if (!m92435(list)) {
            return abstractC13103dzM92446;
        }
        C13090dm c13090dmM92485 = C13090dm.m92485(this.f97892, abstractC13103dzM92446.m92551());
        String strM92525 = m92437(list).m92525();
        int iHashCode = strM92525.hashCode();
        byte b3 = 0;
        if (iHashCode != 60) {
            if (iHashCode != 62) {
                if (iHashCode != 1084) {
                    if (iHashCode != 1921) {
                        if (iHashCode != 1952) {
                            if (iHashCode == 1983 && strM92525.equals(m92468((char) Drawable.resolveOpacity(0, 0), 2 - View.resolveSizeAndState(0, 0, 0), 777 - TextUtils.indexOf("", "")).intern())) {
                                f97887 = (f97888 + 47) % 128;
                            }
                        } else if (strM92525.equals(m92468((char) (63678 - (ExpandableListView.getPackedPositionForChild(0, 0) > 0L ? 1 : (ExpandableListView.getPackedPositionForChild(0, 0) == 0L ? 0 : -1))), 2 - (PointF.length(0.0f, 0.0f) > 0.0f ? 1 : (PointF.length(0.0f, 0.0f) == 0.0f ? 0 : -1)), ExpandableListView.getPackedPositionChild(0L) + 770).intern())) {
                            f97888 = (f97887 + 93) % 128;
                        }
                        b3 = -1;
                    } else if (strM92525.equals(m92468((char) (View.MeasureSpec.makeMeasureSpec(0, 0) + 20555), 2 - (ViewConfiguration.getJumpTapTimeout() >> 16), Color.rgb(0, 0, 0) + 16777991).intern())) {
                        int i4 = f97887 + 43;
                        f97888 = i4 % 128;
                        b3 = i4 % 2 != 0 ? (byte) 5 : (byte) 4;
                    } else {
                        b3 = -1;
                    }
                } else if (strM92525.equals(m92468((char) (Process.getGidForName("") + 13680), TextUtils.indexOf((CharSequence) "", '0', 0, 0) + 3, (ViewConfiguration.getMaximumFlingVelocity() >> 16) + 771).intern())) {
                    b3 = 1;
                } else {
                    b3 = -1;
                }
            } else if (strM92525.equals(m92468((char) ((ViewConfiguration.getScrollDefaultDelay() >> 16) + 31095), -(ExpandableListView.getPackedPositionForChild(0, 0) > 0L ? 1 : (ExpandableListView.getPackedPositionForChild(0, 0) == 0L ? 0 : -1)), (ViewConfiguration.getMinimumFlingVelocity() >> 16) + 774).intern())) {
                b3 = 3;
            } else {
                b3 = -1;
            }
        } else if (strM92525.equals(m92468((char) (TextUtils.indexOf((CharSequence) "", '0', 0) + 38560), -ImageFormat.getBitsPerPixel(0), (ViewConfiguration.getTapTimeout() >> 16) + 773).intern())) {
            f97888 = (f97887 + 89) % 128;
            b3 = 2;
        } else {
            b3 = -1;
        }
        if (b3 == 0) {
            return m92466(new C13119eo(abstractC13103dzM92446, m92445(list), c13090dmM92485));
        }
        if (b3 == 1) {
            return m92466(new C13126ev(abstractC13103dzM92446, m92445(list), c13090dmM92485));
        }
        if (b3 == 2) {
            return m92466(new C13124et(abstractC13103dzM92446, m92445(list), c13090dmM92485));
        }
        if (b3 == 3) {
            return m92466(new C13123es(abstractC13103dzM92446, m92445(list), c13090dmM92485));
        }
        if (b3 == 4) {
            return m92466(new C13121eq(abstractC13103dzM92446, m92445(list), c13090dmM92485));
        }
        if (b3 == 5) {
            return m92466(new C13122er(abstractC13103dzM92446, m92445(list), c13090dmM92485));
        }
        this.f97894--;
        return abstractC13103dzM92446;
    }

    /* JADX WARN: Code duplicated, block: B:17:0x0069  */
    /* JADX WARN: Code duplicated, block: B:29:0x00d2  */
    /* JADX INFO: renamed from: ﮉ */
    private AbstractC13103dz m92446(List<C13097dt> list) {
        AbstractC13103dz abstractC13103dzM92447 = m92447(list);
        if (!m92435(list)) {
            return abstractC13103dzM92447;
        }
        int i3 = f97888 + 5;
        f97887 = i3 % 128;
        if (i3 % 2 == 0) {
            C13090dm.m92485(this.f97892, abstractC13103dzM92447.m92551());
            m92437(list).m92525().hashCode();
            throw null;
        }
        C13090dm c13090dmM92485 = C13090dm.m92485(this.f97892, abstractC13103dzM92447.m92551());
        String strM92525 = m92437(list).m92525();
        int iHashCode = strM92525.hashCode();
        byte b3 = -1;
        if (iHashCode != 43) {
            if (iHashCode != 45) {
                if (iHashCode != 1376) {
                    if (iHashCode == 1440 && strM92525.equals(m92468((char) View.resolveSize(0, 0), 2 - TextUtils.getOffsetAfter("", 0), 782 - TextUtils.indexOf((CharSequence) "", '0')).intern())) {
                        b3 = 3;
                    }
                } else if (strM92525.equals(m92468((char) ((SystemClock.uptimeMillis() > 0L ? 1 : (SystemClock.uptimeMillis() == 0L ? 0 : -1)) + 41646), 1 - ImageFormat.getBitsPerPixel(0), Color.red(0) + 781).intern())) {
                    int i4 = f97887 + 117;
                    f97888 = i4 % 128;
                    if (i4 % 2 != 0) {
                        b3 = 3;
                    } else {
                        b3 = 2;
                    }
                }
            } else if (strM92525.equals(m92468((char) (55344 - (ViewConfiguration.getGlobalActionKeyTimeout() > 0L ? 1 : (ViewConfiguration.getGlobalActionKeyTimeout() == 0L ? 0 : -1))), 1 - TextUtils.indexOf("", ""), 780 - (ViewConfiguration.getJumpTapTimeout() >> 16)).intern())) {
                int i5 = f97887 + InterfaceC13347c3.d.b.INSTANCE_AUCTION_RESPONSE_WATERFALL;
                f97888 = i5 % 128;
                if (i5 % 2 != 0) {
                    b3 = 0;
                } else {
                    b3 = 1;
                }
            }
        } else if (strM92525.equals(m92468((char) (54615 - ExpandableListView.getPackedPositionChild(0L)), 1 - ((Process.getThreadPriority(0) + 20) >> 6), TextUtils.indexOf((CharSequence) "", '0', 0, 0) + 780).intern())) {
            b3 = 0;
        }
        if (b3 == 0) {
            return m92466(new C13134fc(abstractC13103dzM92447, m92446(list), c13090dmM92485));
        }
        if (b3 == 1) {
            return m92466(new C13125eu(abstractC13103dzM92447, m92446(list), c13090dmM92485));
        }
        if (b3 == 2) {
            return m92466(new C13120ep((C13110ef) abstractC13103dzM92447, c13090dmM92485));
        }
        if (b3 == 3) {
            return m92466(new C13116el((C13110ef) abstractC13103dzM92447, c13090dmM92485));
        }
        this.f97894--;
        return abstractC13103dzM92447;
    }

    /* JADX WARN: Code duplicated, block: B:20:0x00bc  */
    /* JADX INFO: renamed from: ﮌ */
    private AbstractC13103dz m92447(List<C13097dt> list) {
        AbstractC13103dz abstractC13103dzM92442 = m92442(list);
        if (!m92435(list)) {
            return abstractC13103dzM92442;
        }
        f97888 = (f97887 + 39) % 128;
        C13090dm c13090dmM92485 = C13090dm.m92485(this.f97892, abstractC13103dzM92442.m92551());
        String strM92525 = m92437(list).m92525();
        int iHashCode = strM92525.hashCode();
        byte b3 = 0;
        if (iHashCode != 37) {
            if (iHashCode != 42) {
                if (iHashCode == 47 && strM92525.equals(m92468((char) (15276 - ExpandableListView.getPackedPositionChild(0L)), -Process.getGidForName(""), 787 - (SystemClock.elapsedRealtime() > 0L ? 1 : (SystemClock.elapsedRealtime() == 0L ? 0 : -1))).intern())) {
                    f97888 = (f97887 + 89) % 128;
                    b3 = 1;
                } else {
                    b3 = -1;
                }
            } else if (strM92525.equals(m92468((char) (Color.rgb(0, 0, 0) + 16782710), (Process.getElapsedCpuTime() > 0L ? 1 : (Process.getElapsedCpuTime() == 0L ? 0 : -1)), (PointF.length(0.0f, 0.0f) > 0.0f ? 1 : (PointF.length(0.0f, 0.0f) == 0.0f ? 0 : -1)) + 785).intern())) {
                f97887 = (f97888 + 69) % 128;
            } else {
                b3 = -1;
            }
        } else if (!strM92525.equals(m92468((char) (1 - (SystemClock.uptimeMillis() > 0L ? 1 : (SystemClock.uptimeMillis() == 0L ? 0 : -1))), 1 - Color.argb(0, 0, 0, 0), 787 - Color.red(0)).intern())) {
            b3 = -1;
        } else {
            b3 = 2;
        }
        if (b3 == 0) {
            return m92466(new C13129ey(abstractC13103dzM92442, m92447(list), c13090dmM92485));
        }
        if (b3 == 1) {
            return m92466(new C13117em(abstractC13103dzM92442, m92447(list), c13090dmM92485));
        }
        if (b3 == 2) {
            return m92466(new C13128ex(abstractC13103dzM92442, m92447(list), c13090dmM92485));
        }
        this.f97894--;
        return abstractC13103dzM92442;
    }

    /* JADX INFO: renamed from: ﮐ */
    private AbstractC13149fr m92448(List<C13097dt> list) {
        m92465(list, m92468((char) (55106 - (ViewConfiguration.getEdgeSlop() >> 16)), (SystemClock.currentThreadTimeMillis() > (-1L) ? 1 : (SystemClock.currentThreadTimeMillis() == (-1L) ? 0 : -1)), View.MeasureSpec.makeMeasureSpec(0, 0)).intern(), m92468((char) View.MeasureSpec.makeMeasureSpec(0, 0), (KeyEvent.getMaxKeyCode() >> 16) + 44, 400 - (ViewConfiguration.getEdgeSlop() >> 16)).intern());
        C13142fk c13142fkM92444 = m92444(list);
        m92465(list, m92468((char) (3928 - (ViewConfiguration.getScrollDefaultDelay() >> 16)), (ViewConfiguration.getDoubleTapTimeout() >> 16) + 5, 443 - (ExpandableListView.getPackedPositionForChild(0, 0) > 0L ? 1 : (ExpandableListView.getPackedPositionForChild(0, 0) == 0L ? 0 : -1))).intern(), m92468((char) (ImageFormat.getBitsPerPixel(0) + 8832), 52 - ImageFormat.getBitsPerPixel(0), View.MeasureSpec.getSize(0) + 449).intern());
        m92465(list, m92468((char) ((ViewConfiguration.getEdgeSlop() >> 16) + 45632), 1 - TextUtils.getOffsetBefore("", 0), View.MeasureSpec.getSize(0) + InterfaceC13347c3.d.b.INSTANCE_LOAD_FAILED_INIT_IN_PROGRESS).intern(), m92468((char) ((SystemClock.uptimeMillis() > 0L ? 1 : (SystemClock.uptimeMillis() == 0L ? 0 : -1)) - 1), (SystemClock.currentThreadTimeMillis() > (-1L) ? 1 : (SystemClock.currentThreadTimeMillis() == (-1L) ? 0 : -1)) + 40, 550 - AndroidCharacter.getMirror('0')).intern());
        C13097dt c13097dtM92437 = m92437(list);
        m92476(c13097dtM92437, C13097dt.b.f97979, c13142fkM92444, m92468((char) View.MeasureSpec.getMode(0), 27 - KeyEvent.normalizeMetaState(0), Color.alpha(0) + 543).intern());
        C13110ef c13110ef = (C13110ef) m92466(new C13110ef(c13097dtM92437.m92525(), C13090dm.m92485(this.f97892, c13097dtM92437.m92521())));
        m92465(list, m92468((char) (ViewConfiguration.getFadingEdgeLength() >> 16), (TypedValue.complexToFraction(0, 0.0f, 0.0f) > 0.0f ? 1 : (TypedValue.complexToFraction(0, 0.0f, 0.0f) == 0.0f ? 0 : -1)) + 1, Color.red(0) + 151).intern(), m92468((char) (29282 - ExpandableListView.getPackedPositionType(0L)), (AudioTrack.getMaxVolume() > 0.0f ? 1 : (AudioTrack.getMaxVolume() == 0.0f ? 0 : -1)) + 38, 571 - (SystemClock.currentThreadTimeMillis() > (-1L) ? 1 : (SystemClock.currentThreadTimeMillis() == (-1L) ? 0 : -1))).intern());
        m92465(list, m92468((char) (55106 - (ViewConfiguration.getMinimumFlingVelocity() >> 16)), 1 - (ViewConfiguration.getScrollBarFadeDuration() >> 16), ViewConfiguration.getLongPressTimeout() >> 16).intern(), m92468((char) (TextUtils.lastIndexOf("", '0') + 1), (ViewConfiguration.getZoomControlsTimeout() > 0L ? 1 : (ViewConfiguration.getZoomControlsTimeout() == 0L ? 0 : -1)) + 45, (ViewConfiguration.getDoubleTapTimeout() >> 16) + IronSourceError.ERROR_BN_INSTANCE_RELOAD_TIMEOUT).intern());
        AbstractC13149fr abstractC13149frM92472 = m92472(new C13150fs(c13142fkM92444, m92444(list), c13110ef));
        f97887 = (f97888 + 23) % 128;
        return abstractC13149frM92472;
    }

    /* JADX INFO: renamed from: ﱟ */
    private AbstractC13149fr m92449(List<C13097dt> list) {
        AbstractC13149fr abstractC13149frM92472;
        f97888 = (f97887 + 19) % 128;
        if (m92436(list).m92523(m92468((char) (ViewConfiguration.getWindowTouchSlop() >> 8), 1 - (ViewConfiguration.getMinimumFlingVelocity() >> 16), View.combineMeasuredStates(0, 0) + 43).intern())) {
            abstractC13149frM92472 = m92472(new C13143fl(null));
        } else {
            abstractC13149frM92472 = m92472(new C13143fl(m92478(list)));
            f97887 = (f97888 + 27) % 128;
        }
        m92456(list, m92468((char) (ViewConfiguration.getKeyRepeatTimeout() >> 16), -TextUtils.lastIndexOf("", '0'), 43 - KeyEvent.normalizeMetaState(0)).intern(), abstractC13149frM92472, m92468((char) ((ViewConfiguration.getZoomControlsTimeout() > 0L ? 1 : (ViewConfiguration.getZoomControlsTimeout() == 0L ? 0 : -1)) - 1), View.getDefaultSize(0, 0) + 36, Color.green(0) + 655).intern());
        return abstractC13149frM92472;
    }

    /* JADX INFO: renamed from: ﱡ */
    private AbstractC13149fr m92450(List<C13097dt> list) {
        AbstractC13149fr abstractC13149frM92472 = m92472(new C13146fo(m92469(list, m92468((char) ((SystemClock.currentThreadTimeMillis() > (-1L) ? 1 : (SystemClock.currentThreadTimeMillis() == (-1L) ? 0 : -1)) - 1), 1 - TextUtils.getOffsetAfter("", 0), 43 - (ViewConfiguration.getFadingEdgeLength() >> 16)).intern(), new a<AbstractC13103dz>() { // from class: com.ironsource.adqualitysdk.sdk.i.dl.1

            /* JADX INFO: renamed from: ﺙ */
            private static int f97895 = 1;

            /* JADX INFO: renamed from: ﻏ */
            private static int f97896 = 0;

            /* JADX INFO: renamed from: ﻐ */
            private static char f97897 = 36885;

            /* JADX INFO: renamed from: ﻛ */
            private static char f97898 = 2998;

            /* JADX INFO: renamed from: ｋ */
            private static char f97899 = 12145;

            /* JADX INFO: renamed from: ﾒ */
            private static char f97900 = 63179;

            /* JADX INFO: renamed from: ﻐ */
            private static String m92479(String str, int i3) {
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
                                    char c5 = (char) (c3 - (((c4 + i5) ^ ((c4 << 4) + f97899)) ^ ((c4 >>> 5) + f97898)));
                                    cArr3[1] = c5;
                                    cArr3[0] = (char) (c4 - (((c5 >>> 5) + f97897) ^ ((c5 + i5) ^ ((c5 << 4) + f97900))));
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

            /* JADX INFO: renamed from: ｋ */
            private AbstractC13103dz m92480(List<C13097dt> list2) {
                int i3 = f97896 + 119;
                f97895 = i3 % 128;
                if (i3 % 2 == 0) {
                    boolean z2 = C13089dl.this.m92478(list2) instanceof C13110ef;
                    throw null;
                }
                AbstractC13103dz abstractC13103dzM92478 = C13089dl.this.m92478(list2);
                if (!(abstractC13103dzM92478 instanceof C13110ef)) {
                    int i4 = f97895 + 41;
                    f97896 = i4 % 128;
                    if (i4 % 2 != 0) {
                        boolean z3 = abstractC13103dzM92478 instanceof C13102dy;
                        throw null;
                    }
                    if (!(abstractC13103dzM92478 instanceof C13102dy)) {
                        C13089dl c13089dl = C13089dl.this;
                        StringBuilder sb = new StringBuilder();
                        sb.append(m92479("֏褠穫姬⬆䣔鎜❙ⴡጕ蝾㈞\ue431꒻ഋ輾郂颰瘈鸅༤鈒﹂懌\uf87c辩騖⾉鎜❙ੑ\ue522", 31 - View.resolveSize(0, 0)).intern());
                        sb.append(abstractC13103dzM92478);
                        C13089dl.m92475(c13089dl, sb.toString());
                        f97896 = (f97895 + 73) % 128;
                        return null;
                    }
                }
                return abstractC13103dzM92478;
            }

            @Override // com.json.adqualitysdk.sdk.p209i.C13089dl.a
            /* JADX INFO: renamed from: ﻛ */
            public final /* synthetic */ AbstractC13103dz mo92481(List list2) {
                f97895 = (f97896 + 35) % 128;
                AbstractC13103dz abstractC13103dzM92480 = m92480(list2);
                f97896 = (f97895 + 99) % 128;
                return abstractC13103dzM92480;
            }
        })));
        f97888 = (f97887 + 3) % 128;
        return abstractC13149frM92472;
    }

    /* JADX INFO: renamed from: ﺙ */
    private AbstractC13149fr m92451(List<C13097dt> list) {
        m92465(list, m92468((char) (45632 - (ViewConfiguration.getKeyRepeatDelay() >> 16)), 1 - TextUtils.getOffsetAfter("", 0), 110 - ((Process.getThreadPriority(0) + 20) >> 6)).intern(), m92468((char) ((TypedValue.complexToFraction(0, 0.0f, 0.0f) > 0.0f ? 1 : (TypedValue.complexToFraction(0, 0.0f, 0.0f) == 0.0f ? 0 : -1)) + 20722), (KeyEvent.getMaxKeyCode() >> 16) + 43, 311 - (SystemClock.uptimeMillis() > 0L ? 1 : (SystemClock.uptimeMillis() == 0L ? 0 : -1))).intern());
        AbstractC13103dz abstractC13103dzM92478 = m92478(list);
        m92465(list, m92468((char) (AudioTrack.getMinVolume() > 0.0f ? 1 : (AudioTrack.getMinVolume() == 0.0f ? 0 : -1)), -Process.getGidForName(""), 151 - TextUtils.indexOf("", "")).intern(), m92468((char) (TextUtils.indexOf((CharSequence) "", '0', 0) + 1), 47 - TextUtils.indexOf("", "", 0), 352 - TextUtils.indexOf((CharSequence) "", '0', 0)).intern());
        AbstractC13149fr abstractC13149frM92472 = m92472(new C13148fq(abstractC13103dzM92478, m92467(list)));
        int i3 = f97888 + InterfaceC13347c3.d.b.INSTANCE_AUCTION_RESPONSE_WATERFALL;
        f97887 = i3 % 128;
        if (i3 % 2 == 0) {
            int i4 = 91 / 0;
        }
        return abstractC13149frM92472;
    }

    /* JADX INFO: renamed from: ﻏ */
    private AbstractC13149fr m92452(List<C13097dt> list) {
        m92465(list, m92468((char) TextUtils.getCapsMode("", 0, 0), 1 - (ViewConfiguration.getMinimumFlingVelocity() >> 16), Color.red(0) + 43).intern(), m92468((char) Color.blue(0), (SystemClock.currentThreadTimeMillis() > (-1L) ? 1 : (SystemClock.currentThreadTimeMillis() == (-1L) ? 0 : -1)) + 34, 691 - (ViewConfiguration.getLongPressTimeout() >> 16)).intern());
        AbstractC13149fr abstractC13149frM92472 = m92472(new C13140fi());
        f97887 = (f97888 + 65) % 128;
        return abstractC13149frM92472;
    }

    /* JADX INFO: renamed from: ﻐ */
    static /* synthetic */ Pair m92453(C13089dl c13089dl, List list) {
        int i3 = f97888 + 43;
        f97887 = i3 % 128;
        int i4 = i3 % 2;
        Pair<String, AbstractC13103dz> pairM92440 = c13089dl.m92440(list);
        if (i4 == 0) {
            int i5 = 94 / 0;
        }
        return pairM92440;
    }

    /* JADX INFO: renamed from: ﻐ */
    private AbstractC13103dz m92454(C13097dt c13097dt) {
        f97888 = (f97887 + 3) % 128;
        C13090dm c13090dmM92485 = C13090dm.m92485(this.f97892, c13097dt.m92521());
        if (c13097dt.m92519()) {
            try {
                try {
                    return m92466(new C13136fe(Integer.valueOf(Integer.parseInt(c13097dt.m92525())), c13090dmM92485));
                } catch (Exception unused) {
                    return m92466(new C13139fh(Long.valueOf(Long.parseLong(c13097dt.m92525())), c13090dmM92485));
                }
            } catch (Exception unused2) {
            }
        } else {
            if (c13097dt.m92516()) {
                AbstractC13103dz abstractC13103dzM92466 = m92466(new C13130ez(Double.valueOf(Double.parseDouble(c13097dt.m92525())), c13090dmM92485));
                f97888 = (f97887 + 125) % 128;
                return abstractC13103dzM92466;
            }
            if (c13097dt.m92517()) {
                return m92466(new C13135fd(Boolean.valueOf(Boolean.parseBoolean(c13097dt.m92525())), c13090dmM92485));
            }
        }
        return m92466(new C13138fg(c13097dt.m92525(), c13090dmM92485));
    }

    /* JADX INFO: renamed from: ﻐ */
    private List<AbstractC13103dz> m92455(List<C13097dt> list, String str) {
        List<AbstractC13103dz> listM92469 = m92469(list, str, new a<AbstractC13103dz>() { // from class: com.ironsource.adqualitysdk.sdk.i.dl.5
            @Override // com.json.adqualitysdk.sdk.p209i.C13089dl.a
            /* JADX INFO: renamed from: ﻛ */
            public final /* bridge */ /* synthetic */ AbstractC13103dz mo92481(List list2) {
                return C13089dl.this.m92478((List<C13097dt>) list2);
            }
        });
        f97887 = (f97888 + 15) % 128;
        return listM92469;
    }

    /* JADX INFO: renamed from: ﻐ */
    private void m92456(List<C13097dt> list, String str, Object obj, String str2) {
        int i3 = f97888 + 13;
        f97887 = i3 % 128;
        if (i3 % 2 != 0) {
            m92459(m92437(list), str, obj, str2);
        } else {
            m92459(m92437(list), str, obj, str2);
            int i4 = 35 / 0;
        }
    }

    /* JADX INFO: renamed from: ﻛ */
    private AbstractC13103dz m92457(List<C13097dt> list, String str) {
        int i3 = f97888 + 113;
        f97887 = i3 % 128;
        AbstractC13103dz abstractC13103dzM92478 = null;
        if (i3 % 2 == 0) {
            m92436(list).m92523(str);
            throw null;
        }
        if (!m92436(list).m92523(str)) {
            abstractC13103dzM92478 = m92478(list);
            StringBuilder sb = new StringBuilder();
            sb.append(m92468((char) (57929 - TextUtils.getTrimmedLength("")), 37 - (ViewConfiguration.getGlobalActionKeyTimeout() > 0L ? 1 : (ViewConfiguration.getGlobalActionKeyTimeout() == 0L ? 0 : -1)), (ViewConfiguration.getPressedStateDuration() >> 16) + 274).intern());
            sb.append(str);
            m92456(list, str, abstractC13103dzM92478, sb.toString());
        }
        int i4 = f97887 + 5;
        f97888 = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 95 / 0;
        }
        return abstractC13103dzM92478;
    }

    /* JADX INFO: renamed from: ﻛ */
    static void m92458() {
        char[] cArr = new char[1307];
        ByteBuffer.wrap("×9\u0000mª\u000eT¢ÿ)©ÃTsþ¢¨\u008fS7ý§¨WR¹ýw§\u0007Qµü0¦ÜQ\u007fû¦¥\u0093P9úç¥SO½úk¤\u001cN³ù9£ÛNjøä¢\u0091M@÷¸¢BLÀ÷x¡\u0012K\u008fö( ÖKW\u0000;\u0000iª\rÒhx\n\u0086ª\u0087\u0083-÷ÓKxÙ.=³³\u0019ÏçcLõ\u001a\u001fç¸\u0003 ©[Wñübª\u0085í\u009eGù¹E\u0012ÈD8¹\u0084\u0013\nEu\u0000tª\u0019T¯\u0000vª\nT¤\u0088\u0097\"øÜ_wÈ!?Ü\u0083v\u001f 7Û\u0085u\u0002 óÚCu\u009f/áÙ\u0000tÚ.$Ù\u0085s\\-dØÀr\u001d-»Ç\u0013r\u0093,ýÆAqÞ++Æ\u008bp\u0004²h\u0000iª\rTöÿ2©ØTvþö¨\u0088S5ý¦¨@Ríý$§\u001cQ²ü*¦ÅQwûâ¥ÑP>ú¢¥\u0012Oûúg¤\u001fN²ù&£ÃNzøî¢ÕM\u0002÷²¢\u0016LÀ÷,¡PKÊöj\u0000){\u0019Ñ}/\u0086\u0084BÒ¨/\u0006\u0085\u0086Óø(E\u0086ÖÓ0)\u009d\u0086TÜ|*Å\u0087[Ý¤*\u0002\u0080\u0082Þè+C\u0081ÙÞb4\u009e\u0081\u0010ßl5Û\u0082UØ 5O\u0083\u0098Ùà60\u008cÒÙ(7¢\u008c\u0015Úc0÷\u008d\u001dÛï0{\u008e×ä®\u0000eª\u0007T¥ÿ$r{Ø\u0019&¹\u008d|ÛÂ&~\u008cþÚ\u0084! \u008f³ÚV ê\u008fmÕR#´\u008e0ÔÂ#s\u0089÷×\u0088\"a\u0088¸×J= \u0088sÖ\u0001<¯\u008b8ÑÆ<u\u008aòÐ\u008c?]\u0085´ÐR>\u009c\u0085pÓJ9Ø\u0084xÒ\u0082\u0000fª\u0004T¤ÿa©ÏTxþì¨\u0089S1ý·¨GRöýj§OQ©ü-¦ßQnûê¥\u0095P|ú¢¥\\Oùú(¤\u0004N·ù=£ÜN?ø\u00ad¢ÎMGâ&HR¶ë\u001daK\u008a¶0\u001cªJÈ±1\u001fïJ\u001f° \u001f?EC³à\u001e\u007fD\u0090³=\u0019¡G\u0098²f\u0018æG\u0014\u00ad¡\u0018-F^¬·\u001beA\u0093¬2\u001aã@Ë¯@\u0015ö@\u0017®ÈP\u0085úñ\u0004M¯ßù;\u0004Å®\u0003øk\u0003Ë\u00adEø¹\u0002\u0006\u00ad\u0093÷ó\u0001\\¬\u0097ö1\u0001\u0081«\u001bõv\u0000ÂªQõà\u001f\rª\u009fô¡\u001eJ©Ôó*\u001e\u0081¨\u0017òp\u001d÷§]òä\u001c1§\u0087ñ¥\u001bq¦\u009fðm\u001bù¥[\u0000wª\u0003T¿ÿ-©ÉT7þñ¨\u0099S9ý·¨KRôýa§\u0001Q®üe¦ÓQtûè¥\u0095P5ú³¥[Oòúf¤SN\u00adù!£ÛNjøæ¢\u0091M@÷©¢SL\u0081÷e¡\u0019K\u0091ö$ ÜKFõ®\u009fÞJLôæ\u009f\u001d\u0000tª\u0019T¯ÿa©ßTcþã¨\u0099S=ý®¨KR÷ýp§OQ·ü0¦ÃQoû¦¥\u0093P9úç¥QOòúe¤\u0003N±ù<£ÚN{øª¢ÝM\t÷¥¢ELÈ÷h¡\u0012KÂöj ÃK^õ©\u009fÐ\u000f;¥R[úðz¦\u009c\"\u000b\u0088fvÐÝ\u001e\u008b v\u001cÜ\u009c\u008aæqBßÑ\u008a4p\u0088ß\u000f\u00850sÖÞR\u0084 s\u0011Ù\u0095\u0087êr\u0003ØÚ\u0087(mÂØ\u0011\u0086clÍÛZ\u0081¤l\u0017Ú\u0090\u0080îo?ÕÖ\u00800nþÕ\u0012\u0083(iþÔS\u0082³i?×\u0099½¦hhÖÄ½$k®Ö\n¼ijüÑ@¿·\u0000cª\nT¢ÿ\"©ÄT7þé¨\u0088S!ý´¨ARëý`§OQ©ü-¦ßQnûê¥\u0095P|ú¥¥WO½ún¤\u001cN²ù%£ÛNhøï¢\u0091M@÷©¢OL\u0081÷m¡WKÅöe \u009f\u0000mª\u0002T¥ÿ2©ÅTyþå¨ÍS;ý¢¨ZRúýl§OQ¬ü$¦ÂQrûç¥\u0093P0ú¢¥\u0012Oóúi¤\u001eN»r\u0001Øh&À\u008d@Û¦&U\u008c\u0090Úî!H\u008fÀÚ! Û\u008f\u0015Õe#×\u008eRÔ¾#\u001d\u0089Ä×ñ\"[\u0088\u0085×6=\u0090\u0088\u0006Ö}<Ó\u008b\\Ñ³<\u0019\u008aÈÐõ?{\u0085\u0089Ð5>ã\u0085IÓ<9§\u0000cª\nT¢ÿ\"©ÄT7þñ¨\u0099S9ý·¨KRôýa§\u0001Q®üe¦ÝQnûõ¥\u0085P|ú¥¥WO½úk¤\u001cN³ù9£ÛNjøä¢\u0091M@÷ã¢_LÏ÷\u007f¡\u001eK\u0086ö( \u0098K\u0004õõ\u009f\u0084JCôæ\u0000rª\u000eT¢ÿ4©ÞTyþ¢¨\u009eS,ý¢¨ZRüýi§\nQ´ü1¦\u0090Qhûî¥\u009eP)ú«¥VO½úm¤\u001dNºùi£ÃNvøþ¢\u009dM@÷ì¢\rL\u0086\u0000bª\u0019T³ÿ ©ÇT7þñ¨\u0099S9ý·¨KRôýa§\u0001Q®üe¦ÃQsûé¥\u0084P0ú£¥\u0012Oøúf¤\u0017Nþù>£ÝNkøâ¢ÕMG÷ð¢\u0011\u0000cª\u0004T¸ÿ5©ÅTyþ÷¨\u0088Sxý°¨ZRøýp§\nQ·ü ¦ÞQoû¦¥\u0082P4ú¨¥GOñúl¤SN»ù'£ÐN?øý¢\u009cM\u0014÷£¢\u0016L\u0086÷7¡P¥é\u0000&ªM\u0000|ª\u0017ø\u0082Ré5N\u009f9\u0096£yIPwú\u001d\u0000>ªVÕsØ\u0002¢\u0084\bï\u0000-ªF\u0015\\;\u0082\u0000%Ìh\u0000[åV'2\u0000mª\u0002T¥ÿ2©ÅTyþå¨ÍS;ý¯¨ARêým§\u0001Q½üe¦\u0097Q2û¡\u0000]\u0013å¹µG\u0003ì\u0089ºlGÂíQ»)@\u008dî\u0017»¾AFîÄ´ºB\u0018ï\u0094µtBÄèD¶a\u0000Uª\u0005T³ÿ9©ÜTrþá¨\u0099S=ý§¨\u000eRíýk§\u0004Q¿ü+¦\u0090ý[W\u0012©»\u0002>TÜ©{\u0003ºU\u0090®8\u0000¸US¯ñ\u0000hZ\u001e¬\u00ad\u00013\u0000Eª\u0013T¦ÿ$©ÏTcþç¨\u0089Sxýª¨JRüýj§\u001bQ³ü#¦ÙQ~ûô¥ÑP>ú²¥FO½úo¤\u001cNªùi¸a\u0012\u001dì£G>\u0011ÚìgFå\u0010\u0097ë$E¾\u0010\u001dêéE{\u001f\u001déºD%\u001e\u0083éfCô\u001d\u008fè*B§\u001d\u0001÷ýBs\u001c\u000fö¸A6\u001bÃö,@û\u001a\u0083õSO¾\u001aJôÞOs\u0019\u000bó\u0086N;\u0018Ïó\u0010Mÿ'\u0093òWLµ'GñÀLl&\u000bð\u0094K6%Æð[Jï$Îÿ\\Iè$\u0003þ\u0094I)#EýÞ\u0000sª\u001eT´ÿ2©ÏTeþë¨\u009dS,ýã¨]Rñýk§\u001aQ¶ü!¦\u0090Qyûã¥ÑP?ú«¥]Oîúm¤\u0017Nþù>£ÝNkøâ¢ÕMG÷\u0096¢\u0011ðXZ(¤\u008c\u000f\u001b\u0000sª\u001eT¦ÿ$©Þ=z\u0097\u0017i¯Â-\u0094×i>Ãø\u0095\u008cn>À¿\u0095KoôÀ-\u009a\u0004l¶Ál\u009bßl}Æã\u0098\u0094m:Ç¹\u0098^rðÇ!\u0099\u0018s®Ä`\u009eÜs6Åî\u009f\u0099p\u001dÊª\u009fPqÌÊ%\u009c\u0017v\u0085Ë2\u009dÞvIÈæ¢\u0084w\u0004É©¢] \u0086\nÐôe_ç\t\fô ^$\bJó»]S\b\u0099ò(]®\u0007Âñ~\\¦\u0006\u0011ñ\u00ad[1\u0005\u0012ðøZk\u0005\u0085ï~\u0000:U¥ÿ×\u0001vªàüC\u0001³«(ý[\u0006·¨\u007fý\u0089\u00079¨¾òÌ\u0004q©ªó\u001d\u0004±®iðX\u0005ü¯dð\u0091\u001a=¯°ñÙ\u001bu¬¦ö\u0019\u001b©\u00ade÷[\u0018\u008f¢r÷\u0098\u0019\u0002¢¶ôÝ\u001e\r£ãõ\u0011\u001e\u0098 $ÊD\u001f\u008b¡'ÊÏ\u001cM\u0000,\u0000lª\u0002T¥ÿ5©\u008cTdþê¨\u0082S-ý¯¨JR¹ýa§\u0001Q¾üe¦ÇQrûò¥\u0099P|úà!\u000f\u0000Uª\u0005T³ÿ9©ÜTrþá¨\u0099S=ý§¨\u000eRüýj§\u000bQúü*¦ÖQ;ûò¥\u009eP7ú¢¥\\Oî\u0000Eª\u0013Tµÿ$©ÜTcþë¨\u0082S6ýã¨YRñým§\u0003Q¿üe¦×Q~ûò¥\u0085P5ú©¥UO½úf¤\u0016N¦ù=£\u0094Nkøå¢\u009eM\u0005÷¥zJÐ\u001c.º\u0085+ÓÓ.l\u0084äÒ\u008d)9\u0087ìÒV(þ\u0087bÝ\f+°\u0086jÜÏ+q\u0081ìß\u0095*:\u0080¦ßZ5²\u0080fÞ\b4ñ\u0083(ÙÞ4h\u0082ñØÚ7\u001b\u008d«ØR6Ë\u008dmv\u0085Ü¯\"\u0015\u0089\u0090ßl\"À\u0088\u0007\u0000Eª\u0013T¦ÿ$©ÏTcþç¨\u0089SxïÚEó»Y\u0010ÏFv»\u009f\u0011\u001dGt¼Ç\u0012PG¢½\u0006\u0012\u009aHµ\u0000 ªFTöí\u008dG×¹y\u0012ïD\u0014¹¸\u0013pÄºnà\u0090N;Øm/\u0090\u0093:\u000fl'\u0097Ô9Hl\u00ad\u0096\u001f9\u008bcá\u0095\u00108Ëb/\u0095\u0094?Lao\u0094Ù>\ra½\u008b\u0005>\u0090`ö\u008aF=Ð".getBytes("ISO-8859-1")).asCharBuffer().get(cArr, 0, 1307);
        f97886 = cArr;
        f97889 = -8369203666575840661L;
    }

    /* JADX INFO: renamed from: ﻛ */
    private void m92459(C13097dt c13097dt, String str, Object obj, String str2) {
        int i3 = f97888 + 23;
        f97887 = i3 % 128;
        if (i3 % 2 == 0) {
            c13097dt.m92523(str);
            throw null;
        }
        if (!c13097dt.m92523(str)) {
            StringBuilder sb = new StringBuilder();
            sb.append(m92468((char) (8487 - TextUtils.lastIndexOf("", '0', 0)), (Process.getElapsedCpuTime() > 0L ? 1 : (Process.getElapsedCpuTime() == 0L ? 0 : -1)), 1143 - (ViewConfiguration.getMaximumDrawingCacheSize() >> 24)).intern());
            sb.append(str);
            sb.append(m92468((char) (Color.green(0) + 8488), (SystemClock.currentThreadTimeMillis() > (-1L) ? 1 : (SystemClock.currentThreadTimeMillis() == (-1L) ? 0 : -1)), (AudioTrack.getMinVolume() > 0.0f ? 1 : (AudioTrack.getMinVolume() == 0.0f ? 0 : -1)) + 1143).intern());
            String string = sb.toString();
            StringBuilder sb2 = new StringBuilder();
            sb2.append(m92468((char) (TextUtils.indexOf("", "") + 8488), (ViewConfiguration.getEdgeSlop() >> 16) + 1, 1143 - TextUtils.getCapsMode("", 0, 0)).intern());
            sb2.append(c13097dt.m92525());
            sb2.append(m92468((char) (8487 - MotionEvent.axisFromString("")), (ExpandableListView.getPackedPositionForGroup(0) > 0L ? 1 : (ExpandableListView.getPackedPositionForGroup(0) == 0L ? 0 : -1)) + 1, 1143 - View.resolveSize(0, 0)).intern());
            m92460(m92474(string, sb2.toString(), obj, str2));
        }
        int i4 = f97887 + 61;
        f97888 = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 76 / 0;
        }
    }

    /* JADX INFO: renamed from: ﻛ */
    private void m92460(String str) {
        f97887 = (f97888 + 125) % 128;
        m92461(str, (Throwable) null);
        f97888 = (f97887 + 55) % 128;
    }

    /* JADX INFO: renamed from: ﻛ */
    private void m92461(String str, Throwable th) {
        StringBuilder sb = new StringBuilder();
        sb.append(m92468((char) (60893 - (ViewConfiguration.getLongPressTimeout() >> 16)), 7 - TextUtils.getTrimmedLength(""), (ViewConfiguration.getWindowTouchSlop() >> 8) + 1272).intern());
        sb.append(this.f97893);
        sb.append(m92468((char) ((ExpandableListView.getPackedPositionForGroup(0) > 0L ? 1 : (ExpandableListView.getPackedPositionForGroup(0) == 0L ? 0 : -1)) + 15277), Color.red(0) + 1, 786 - (ViewConfiguration.getMinimumFlingVelocity() >> 16)).intern());
        sb.append(this.f97892);
        C13066cp.m92184(sb.toString(), str, th);
        throw new RuntimeException(m92468((char) (50410 - View.getDefaultSize(0, 0)), AndroidCharacter.getMirror('0') - 20, (ViewConfiguration.getScrollDefaultDelay() >> 16) + 1279).intern(), th);
    }

    /* JADX WARN: Code duplicated, block: B:9:0x0046  */
    /* JADX INFO: renamed from: ｋ */
    private AbstractC13103dz m92462(C13097dt c13097dt, List<C13097dt> list) {
        f97887 = (f97888 + 89) % 128;
        String strM92525 = c13097dt.m92525();
        int iHashCode = strM92525.hashCode();
        byte b3 = -1;
        if (iHashCode != 3392903) {
            if (iHashCode == 109801339 && strM92525.equals(m92468((char) ((SystemClock.currentThreadTimeMillis() > (-1L) ? 1 : (SystemClock.currentThreadTimeMillis() == (-1L) ? 0 : -1)) - 1), View.combineMeasuredStates(0, 0) + 5, 995 - (ViewConfiguration.getMaximumFlingVelocity() >> 16)).intern())) {
                b3 = 1;
            }
        } else if (strM92525.equals(m92468((char) (61494 - (ViewConfiguration.getKeyRepeatDelay() >> 16)), 4 - TextUtils.indexOf("", ""), (ViewConfiguration.getFadingEdgeLength() >> 16) + 991).intern())) {
            int i3 = f97887 + 69;
            f97888 = i3 % 128;
            if (i3 % 2 != 0) {
                b3 = 1;
            } else {
                b3 = 0;
            }
        }
        if (b3 == 0) {
            return C13137ff.m92593();
        }
        if (b3 != 1) {
            return null;
        }
        m92456(list, m92468((char) ((TypedValue.complexToFloat(0) > 0.0f ? 1 : (TypedValue.complexToFloat(0) == 0.0f ? 0 : -1)) + 52294), -TextUtils.lastIndexOf("", '0'), 788 - (ViewConfiguration.getScrollDefaultDelay() >> 16)).intern(), c13097dt, m92468((char) (15625 - TextUtils.indexOf("", "", 0, 0)), (ViewConfiguration.getMinimumFlingVelocity() >> 16) + 47, 1000 - TextUtils.indexOf("", "", 0, 0)).intern());
        return m92471(m92466(new C13110ef(m92468((char) (ViewConfiguration.getPressedStateDuration() >> 16), 6 - (SystemClock.currentThreadTimeMillis() > (-1L) ? 1 : (SystemClock.currentThreadTimeMillis() == (-1L) ? 0 : -1)), (ViewConfiguration.getMinimumFlingVelocity() >> 16) + 995).intern(), C13090dm.m92485(this.f97892, c13097dt.m92521()))), list);
    }

    /* JADX INFO: renamed from: ｋ */
    private AbstractC13103dz m92463(AbstractC13103dz abstractC13103dz, List<C13097dt> list) {
        f97887 = (f97888 + 67) % 128;
        AbstractC13103dz abstractC13103dzM92478 = m92478(list);
        m92456(list, m92468((char) TextUtils.getOffsetBefore("", 0), 1 - Color.green(0), KeyEvent.normalizeMetaState(0) + 811).intern(), abstractC13103dzM92478, m92468((char) ((Process.getElapsedCpuTime() > 0L ? 1 : (Process.getElapsedCpuTime() == 0L ? 0 : -1)) - 1), (ViewConfiguration.getPressedStateDuration() >> 16) + 35, (KeyEvent.getMaxKeyCode() >> 16) + 956).intern());
        C13097dt c13097dtM92437 = m92437(list);
        C13090dm c13090dmM92485 = C13090dm.m92485(this.f97892, c13097dtM92437.m92521());
        if (c13097dtM92437.m92523(m92468((char) (58732 - (AudioTrack.getMaxVolume() > 0.0f ? 1 : (AudioTrack.getMaxVolume() == 0.0f ? 0 : -1))), TextUtils.indexOf("", "", 0) + 1, TextUtils.indexOf((CharSequence) "", '0', 0, 0) + 791).intern())) {
            return m92466(new C13112eh(abstractC13103dz, abstractC13103dzM92478, m92478(list), c13090dmM92485));
        }
        this.f97894--;
        AbstractC13103dz abstractC13103dzM92466 = m92466(new C13111eg(abstractC13103dz, abstractC13103dzM92478, c13090dmM92485));
        int i3 = f97888 + 41;
        f97887 = i3 % 128;
        if (i3 % 2 == 0) {
            int i4 = 46 / 0;
        }
        return abstractC13103dzM92466;
    }

    /* JADX WARN: Code duplicated, block: B:12:0x0103  */
    /* JADX INFO: renamed from: ｋ */
    private AbstractC13149fr m92464(List<C13097dt> list) {
        AbstractC13149fr abstractC13149frM92467;
        m92465(list, m92468((char) (Process.getGidForName("") + 45633), -(ExpandableListView.getPackedPositionForChild(0, 0) > 0L ? 1 : (ExpandableListView.getPackedPositionForChild(0, 0) == 0L ? 0 : -1)), 110 - (KeyEvent.getMaxKeyCode() >> 16)).intern(), m92468((char) (ViewConfiguration.getJumpTapTimeout() >> 16), 40 - (ViewConfiguration.getPressedStateDuration() >> 16), 112 - (SystemClock.currentThreadTimeMillis() > (-1L) ? 1 : (SystemClock.currentThreadTimeMillis() == (-1L) ? 0 : -1))).intern());
        AbstractC13103dz abstractC13103dzM92478 = m92478(list);
        m92456(list, m92468((char) (TextUtils.indexOf((CharSequence) "", '0', 0) + 1), (ViewConfiguration.getTouchSlop() >> 8) + 1, 151 - (ViewConfiguration.getKeyRepeatDelay() >> 16)).intern(), abstractC13103dzM92478, m92468((char) ((ViewConfiguration.getScrollFriction() > 0.0f ? 1 : (ViewConfiguration.getScrollFriction() == 0.0f ? 0 : -1)) + 31599), 43 - TextUtils.lastIndexOf("", '0', 0, 0), KeyEvent.normalizeMetaState(0) + 152).intern());
        AbstractC13149fr abstractC13149frM92468 = m92467(list);
        if (m92435(list)) {
            int i3 = f97888 + 125;
            f97887 = i3 % 128;
            if (i3 % 2 != 0 ? !m92436(list).m92523(m92468((char) (ViewConfiguration.getWindowTouchSlop() >> 8), 4 - ExpandableListView.getPackedPositionType(0L), 196 - TextUtils.indexOf("", "")).intern()) : !m92436(list).m92523(m92468((char) (ViewConfiguration.getWindowTouchSlop() - 53), 2 / ExpandableListView.getPackedPositionType(0L), 31746 % TextUtils.indexOf("", "")).intern())) {
                abstractC13149frM92467 = null;
            } else {
                f97888 = (f97887 + 97) % 128;
                this.f97894++;
                abstractC13149frM92467 = m92467(list);
            }
        } else {
            abstractC13149frM92467 = null;
        }
        return m92472(new C13145fn(abstractC13103dzM92478, abstractC13149frM92468, abstractC13149frM92467));
    }

    /* JADX INFO: renamed from: ｋ */
    private void m92465(List<C13097dt> list, String str, String str2) {
        int i3 = f97888 + 95;
        f97887 = i3 % 128;
        int i4 = i3 % 2;
        m92456(list, str, null, str2);
        if (i4 == 0) {
            int i5 = 92 / 0;
        }
        int i6 = f97887 + 95;
        f97888 = i6 % 128;
        if (i6 % 2 != 0) {
            int i7 = 71 / 0;
        }
    }

    /* JADX INFO: renamed from: ﾇ */
    private static AbstractC13103dz m92466(AbstractC13103dz abstractC13103dz) {
        f97887 = (f97888 + InterfaceC13347c3.d.b.INSTANCE_SUCCESSFUL_RECOVERY_ERROR) % 128;
        AbstractC13103dz abstractC13103dz2 = f97891.get(abstractC13103dz);
        if (abstractC13103dz2 == null) {
            f97887 = (f97888 + 45) % 128;
            f97891.put(abstractC13103dz, abstractC13103dz);
        } else {
            abstractC13103dz = abstractC13103dz2;
        }
        f97888 = (f97887 + 57) % 128;
        return abstractC13103dz;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:42:0x01ea  */
    /* JADX INFO: renamed from: ﾇ */
    private AbstractC13149fr m92467(List<C13097dt> list) {
        String strM92525 = m92437(list).m92525();
        byte b3 = 33;
        switch (strM92525.hashCode()) {
            case -934396624:
                if (!strM92525.equals(m92468((char) (46016 - (ExpandableListView.getPackedPositionForChild(0, 0) > 0L ? 1 : (ExpandableListView.getPackedPositionForChild(0, 0) == 0L ? 0 : -1))), (TypedValue.complexToFraction(0, 0.0f, 0.0f) > 0.0f ? 1 : (TypedValue.complexToFraction(0, 0.0f, 0.0f) == 0.0f ? 0 : -1)) + 6, 54 - TextUtils.getOffsetAfter("", 0)).intern())) {
                    b3 = -1;
                } else {
                    f97887 = (f97888 + 55) % 128;
                    b3 = 4;
                }
                break;
            case -567202649:
                if (!strM92525.equals(m92468((char) (60924 - TextUtils.indexOf((CharSequence) "", '0', 0, 0)), 8 - (PointF.length(0.0f, 0.0f) > 0.0f ? 1 : (PointF.length(0.0f, 0.0f) == 0.0f ? 0 : -1)), 65 - (ViewConfiguration.getTouchSlop() >> 8)).intern())) {
                    b3 = -1;
                } else {
                    f97887 = (f97888 + 33) % 128;
                    b3 = 6;
                }
                break;
            case 59:
                if (!strM92525.equals(m92468((char) (ViewConfiguration.getKeyRepeatTimeout() >> 16), (SystemClock.uptimeMillis() > 0L ? 1 : (SystemClock.uptimeMillis() == 0L ? 0 : -1)), (ViewConfiguration.getTapTimeout() >> 16) + 43).intern())) {
                    b3 = -1;
                } else {
                    b3 = 0;
                }
                break;
            case 123:
                if (!strM92525.equals(m92468((char) ((-16722110) - Color.rgb(0, 0, 0)), -TextUtils.lastIndexOf("", '0'), AndroidCharacter.getMirror('0') - '0').intern())) {
                    b3 = -1;
                } else {
                    b3 = 7;
                }
                break;
            case 3357:
                if (!strM92525.equals(m92468((char) ((-1) - Process.getGidForName("")), 1 - (ExpandableListView.getPackedPositionForChild(0, 0) > 0L ? 1 : (ExpandableListView.getPackedPositionForChild(0, 0) == 0L ? 0 : -1)), (Process.myTid() >> 22) + 44).intern())) {
                    b3 = -1;
                } else {
                    b3 = 1;
                }
                break;
            case 101577:
                if (!strM92525.equals(m92468((char) ((TypedValue.complexToFraction(0, 0.0f, 0.0f) > 0.0f ? 1 : (TypedValue.complexToFraction(0, 0.0f, 0.0f) == 0.0f ? 0 : -1)) + 53774), (Process.myTid() >> 22) + 3, (ViewConfiguration.getLongPressTimeout() >> 16) + 46).intern())) {
                    b3 = -1;
                } else {
                    int i3 = f97888 + 85;
                    f97887 = i3 % 128;
                    b3 = i3 % 2 != 0 ? (byte) 2 : (byte) 3;
                }
                break;
            case 115131:
                if (!strM92525.equals(m92468((char) (ExpandableListView.getPackedPositionChild(0L) + 1), 2 - TextUtils.lastIndexOf("", '0', 0, 0), 73 - View.resolveSizeAndState(0, 0, 0)).intern())) {
                    b3 = -1;
                } else {
                    f97887 = (f97888 + 55) % 128;
                    b3 = 8;
                }
                break;
            case 116519:
                if (!strM92525.equals(m92468((char) ((ViewConfiguration.getScrollFriction() > 0.0f ? 1 : (ViewConfiguration.getScrollFriction() == 0.0f ? 0 : -1)) - 1), 3 - View.resolveSize(0, 0), (SystemClock.currentThreadTimeMillis() > (-1L) ? 1 : (SystemClock.currentThreadTimeMillis() == (-1L) ? 0 : -1)) + 75).intern())) {
                    b3 = -1;
                } else {
                    int i4 = f97887 + 63;
                    f97888 = i4 % 128;
                    if (i4 % 2 == 0) {
                        b3 = 9;
                    }
                }
                break;
            case 94001407:
                if (!strM92525.equals(m92468((char) ((ViewConfiguration.getKeyRepeatTimeout() >> 16) + 834), (ViewConfiguration.getPressedStateDuration() >> 16) + 5, 61 - (AudioTrack.getMaxVolume() > 0.0f ? 1 : (AudioTrack.getMaxVolume() == 0.0f ? 0 : -1))).intern())) {
                    b3 = -1;
                } else {
                    b3 = 5;
                }
                break;
            case 113101617:
                if (!strM92525.equals(m92468((char) (34804 - (ViewConfiguration.getTapTimeout() >> 16)), (Process.myTid() >> 22) + 5, 48 - TextUtils.indexOf((CharSequence) "", '0', 0, 0)).intern())) {
                    b3 = -1;
                } else {
                    f97887 = (f97888 + 25) % 128;
                }
                break;
            default:
                b3 = -1;
                break;
        }
        switch (b3) {
            case 0:
                return m92472(new C13147fp(null));
            case 1:
                return m92464(list);
            case 2:
                return m92473(list);
            case 3:
                return m92451(list);
            case 4:
                return m92449(list);
            case 5:
                return m92452(list);
            case 6:
                return m92443(list);
            case 7:
                C13142fk c13142fkM92444 = m92444(list);
                int i5 = f97888 + 97;
                f97887 = i5 % 128;
                if (i5 % 2 == 0) {
                    int i6 = 68 / 0;
                }
                return c13142fkM92444;
            case 8:
                return m92448(list);
            case 9:
                return m92450(list);
            default:
                this.f97894--;
                AbstractC13103dz abstractC13103dzM92478 = m92478(list);
                m92456(list, m92468((char) ((Process.getThreadPriority(0) + 20) >> 6), 1 - Drawable.resolveOpacity(0, 0), TextUtils.getCapsMode("", 0, 0) + 43).intern(), abstractC13103dzM92478, m92468((char) ((ViewConfiguration.getMaximumDrawingCacheSize() >> 24) + 35066), 31 - (KeyEvent.getMaxKeyCode() >> 16), View.MeasureSpec.getSize(0) + 79).intern());
                return m92472(new C13147fp(abstractC13103dzM92478));
        }
    }

    /* JADX INFO: renamed from: ﾇ */
    private static String m92468(char c3, int i3, int i4) {
        String str;
        synchronized (C13077d.f97765) {
            try {
                char[] cArr = new char[i3];
                C13077d.f97764 = 0;
                while (true) {
                    int i5 = C13077d.f97764;
                    if (i5 < i3) {
                        cArr[i5] = (char) ((((long) f97886[i4 + i5]) ^ (((long) i5) * f97889)) ^ ((long) c3));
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
    private <T> List<T> m92469(List<C13097dt> list, String str, a<T> aVar) {
        ArrayList arrayList = new ArrayList();
        if (!m92437(list).m92523(str)) {
            this.f97894--;
            arrayList.add(aVar.mo92481(list));
            C13097dt c13097dtM92437 = m92437(list);
            while (c13097dtM92437.m92523(m92468((char) (ViewConfiguration.getWindowTouchSlop() >> 8), -((byte) KeyEvent.getModifierMetaStateMask()), 1121 - (SystemClock.elapsedRealtime() > 0L ? 1 : (SystemClock.elapsedRealtime() == 0L ? 0 : -1))).intern())) {
                int i3 = f97887 + BuildConfig.API_LEVEL;
                f97888 = i3 % 128;
                if (i3 % 2 != 0) {
                    arrayList.add(aVar.mo92481(list));
                    m92437(list);
                    throw null;
                }
                arrayList.add(aVar.mo92481(list));
                c13097dtM92437 = m92437(list);
                f97887 = (f97888 + 11) % 128;
            }
            StringBuilder sb = new StringBuilder();
            sb.append(m92468((char) (Process.getGidForName("") + 1), TextUtils.lastIndexOf("", '0', 0) + 23, Color.argb(0, 0, 0, 0) + 1121).intern());
            sb.append(str);
            sb.append(m92468((char) (8488 - (TypedValue.complexToFraction(0, 0.0f, 0.0f) > 0.0f ? 1 : (TypedValue.complexToFraction(0, 0.0f, 0.0f) == 0.0f ? 0 : -1))), Color.green(0) + 1, (ViewConfiguration.getDoubleTapTimeout() >> 16) + 1143).intern());
            m92459(c13097dtM92437, str, arrayList, sb.toString());
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: ﾒ */
    static /* synthetic */ AbstractC13103dz m92470(C13089dl c13089dl, List list) {
        int i3 = f97888 + 65;
        f97887 = i3 % 128;
        if (i3 % 2 == 0) {
            c13089dl.m92441(list);
            throw null;
        }
        AbstractC13103dz abstractC13103dzM92441 = c13089dl.m92441(list);
        int i4 = f97887 + 23;
        f97888 = i4 % 128;
        if (i4 % 2 == 0) {
            return abstractC13103dzM92441;
        }
        throw null;
    }

    /* JADX INFO: renamed from: ﾒ */
    private AbstractC13103dz m92471(AbstractC13103dz abstractC13103dz, List<C13097dt> list) {
        f97887 = (f97888 + InterfaceC13347c3.d.b.INSTANCE_SUCCESSFUL_RECOVERY_ERROR) % 128;
        C13097dt c13097dtM92437 = m92437(list);
        List<AbstractC13103dz> listM92439 = null;
        if (!c13097dtM92437.m92515()) {
            StringBuilder sb = new StringBuilder();
            sb.append(m92468((char) KeyEvent.getDeadChar(0, 0), 28 - (ViewConfiguration.getTapTimeout() >> 16), (ViewConfiguration.getEdgeSlop() >> 16) + 865).intern());
            sb.append(c13097dtM92437);
            m92461(sb.toString(), (Throwable) null);
            f97888 = (f97887 + 17) % 128;
        }
        String strM92525 = c13097dtM92437.m92525();
        C13097dt c13097dtM92438 = m92437(list);
        if (c13097dtM92438.m92523(m92468((char) (38559 - Drawable.resolveOpacity(0, 0)), 1 - View.combineMeasuredStates(0, 0), Color.rgb(0, 0, 0) + 16777989).intern())) {
            f97887 = (f97888 + 21) % 128;
            listM92439 = m92439(list);
            m92456(list, m92468((char) (View.MeasureSpec.makeMeasureSpec(0, 0) + 45632), -TextUtils.indexOf((CharSequence) "", '0', 0), TextUtils.getCapsMode("", 0, 0) + InterfaceC13347c3.d.b.INSTANCE_LOAD_FAILED_INIT_IN_PROGRESS).intern(), listM92439, m92468((char) (47124 - (ViewConfiguration.getZoomControlsTimeout() > 0L ? 1 : (ViewConfiguration.getZoomControlsTimeout() == 0L ? 0 : -1))), (ViewConfiguration.getScrollBarSize() >> 8) + 63, TextUtils.lastIndexOf("", '0', 0, 0) + 894).intern());
        } else if (!c13097dtM92438.m92523(m92468((char) (45632 - (ExpandableListView.getPackedPositionForGroup(0) > 0L ? 1 : (ExpandableListView.getPackedPositionForGroup(0) == 0L ? 0 : -1))), 1 - (KeyEvent.getMaxKeyCode() >> 16), (ViewConfiguration.getGlobalActionKeyTimeout() > 0L ? 1 : (ViewConfiguration.getGlobalActionKeyTimeout() == 0L ? 0 : -1)) + InterfaceC13347c3.d.b.INSTANCE_SUCCESSFUL_RECOVERY_ERROR).intern())) {
            this.f97894--;
            return m92466(new C13106eb(abstractC13103dz, strM92525, C13090dm.m92485(strM92525, c13097dtM92438.m92521())));
        }
        return m92466(new C13105ea(abstractC13103dz, strM92525, listM92439, m92455(list, m92468((char) (TypedValue.complexToFraction(0, 0.0f, 0.0f) > 0.0f ? 1 : (TypedValue.complexToFraction(0, 0.0f, 0.0f) == 0.0f ? 0 : -1)), 1 - (PointF.length(0.0f, 0.0f) > 0.0f ? 1 : (PointF.length(0.0f, 0.0f) == 0.0f ? 0 : -1)), TextUtils.indexOf("", "", 0, 0) + 151).intern()), C13090dm.m92485(strM92525, c13097dtM92438.m92521())));
    }

    /* JADX INFO: renamed from: ﾒ */
    private static AbstractC13149fr m92472(AbstractC13149fr abstractC13149fr) {
        int i3 = f97887 + 31;
        f97888 = i3 % 128;
        if (i3 % 2 != 0) {
            f97890.get(abstractC13149fr);
            throw null;
        }
        AbstractC13149fr abstractC13149fr2 = f97890.get(abstractC13149fr);
        if (abstractC13149fr2 != null) {
            return abstractC13149fr2;
        }
        f97890.put(abstractC13149fr, abstractC13149fr);
        f97888 = (f97887 + 121) % 128;
        return abstractC13149fr;
    }

    /* JADX INFO: renamed from: ﾒ */
    private AbstractC13149fr m92473(List<C13097dt> list) {
        m92465(list, m92468((char) (45632 - View.MeasureSpec.getMode(0)), (AudioTrack.getMaxVolume() > 0.0f ? 1 : (AudioTrack.getMaxVolume() == 0.0f ? 0 : -1)), AndroidCharacter.getMirror('0') + '>').intern(), m92468((char) ((ViewConfiguration.getLongPressTimeout() >> 16) + 29213), 41 - (ViewConfiguration.getTouchSlop() >> 8), ExpandableListView.getPackedPositionType(0L) + 200).intern());
        AbstractC13103dz abstractC13103dzM92457 = m92457(list, m92468((char) Color.alpha(0), (ViewConfiguration.getMaximumFlingVelocity() >> 16) + 1, 42 - TextUtils.lastIndexOf("", '0', 0, 0)).intern());
        AbstractC13103dz abstractC13103dzM92478 = m92478(list);
        m92456(list, m92468((char) TextUtils.getOffsetBefore("", 0), '1' - AndroidCharacter.getMirror('0'), TextUtils.indexOf((CharSequence) "", '0', 0, 0) + 44).intern(), abstractC13103dzM92478, m92468((char) Color.argb(0, 0, 0, 0), (ViewConfiguration.getFadingEdgeLength() >> 16) + 33, (ExpandableListView.getPackedPositionForGroup(0) > 0L ? 1 : (ExpandableListView.getPackedPositionForGroup(0) == 0L ? 0 : -1)) + 241).intern());
        AbstractC13149fr abstractC13149frM92472 = m92472(new C13144fm(abstractC13103dzM92457, abstractC13103dzM92478, m92457(list, m92468((char) (KeyEvent.getMaxKeyCode() >> 16), (ViewConfiguration.getMaximumFlingVelocity() >> 16) + 1, Process.getGidForName("") + 152).intern()), m92467(list)));
        f97888 = (f97887 + 81) % 128;
        return abstractC13149frM92472;
    }

    /* JADX INFO: renamed from: ﾒ */
    private static String m92474(String str, String str2, Object obj, String str3) {
        String string;
        f97888 = (f97887 + 85) % 128;
        String string2 = "";
        if (obj != null) {
            StringBuilder sb = new StringBuilder();
            sb.append(m92468((char) (TextUtils.indexOf((CharSequence) "", '0', 0) + 30374), ExpandableListView.getPackedPositionGroup(0L) + 7, 1238 - Process.getGidForName("")).intern());
            sb.append(obj);
            string = sb.toString();
            f97887 = (f97888 + 45) % 128;
        } else {
            string = "";
        }
        StringBuilder sb2 = new StringBuilder();
        sb2.append(m92468((char) (TypedValue.complexToFloat(0) > 0.0f ? 1 : (TypedValue.complexToFloat(0) == 0.0f ? 0 : -1)), 9 - (ViewConfiguration.getFadingEdgeLength() >> 16), 1245 - TextUtils.lastIndexOf("", '0')).intern());
        sb2.append(str);
        sb2.append(string);
        sb2.append(m92468((char) ((ViewConfiguration.getMaximumDrawingCacheSize() >> 24) + 61434), (ViewConfiguration.getScrollBarSize() >> 8) + 14, Color.argb(0, 0, 0, 0) + 1255).intern());
        sb2.append(str2);
        if (str3 != null) {
            StringBuilder sb3 = new StringBuilder();
            sb3.append(m92468((char) TextUtils.indexOf("", "", 0, 0), (ViewConfiguration.getScrollFriction() > 0.0f ? 1 : (ViewConfiguration.getScrollFriction() == 0.0f ? 0 : -1)) + 2, View.MeasureSpec.getMode(0) + 1269).intern());
            sb3.append(str3);
            string2 = sb3.toString();
        }
        sb2.append(string2);
        return sb2.toString();
    }

    /* JADX INFO: renamed from: ﾒ */
    static /* synthetic */ void m92475(C13089dl c13089dl, String str) {
        int i3 = f97888 + 63;
        f97887 = i3 % 128;
        int i4 = i3 % 2;
        c13089dl.m92460(str);
        if (i4 == 0) {
            throw null;
        }
        f97887 = (f97888 + 107) % 128;
    }

    /* JADX INFO: renamed from: ﾒ */
    private void m92476(C13097dt c13097dt, C13097dt.b bVar, Object obj, String str) {
        f97888 = (f97887 + 125) % 128;
        if (c13097dt.m92522().equals(bVar)) {
            return;
        }
        int i3 = f97887 + 57;
        f97888 = i3 % 128;
        int i4 = i3 % 2;
        m92460(m92474(bVar.toString(), c13097dt.m92522().toString(), obj, str));
        if (i4 != 0) {
            int i5 = 18 / 0;
        }
    }

    /* JADX INFO: renamed from: ﻐ */
    public final C13142fk m92477(List<C13097dt> list) {
        f97888 = (f97887 + 13) % 128;
        this.f97894 = 0;
        m92465(list, m92468((char) (55105 - TextUtils.lastIndexOf("", '0', 0, 0)), View.MeasureSpec.getSize(0) + 1, Color.argb(0, 0, 0, 0)).intern(), m92468((char) (1 - (Process.getElapsedCpuTime() > 0L ? 1 : (Process.getElapsedCpuTime() == 0L ? 0 : -1))), (Process.myPid() >> 22) + 42, (Process.getElapsedCpuTime() > 0L ? 1 : (Process.getElapsedCpuTime() == 0L ? 0 : -1))).intern());
        C13142fk c13142fkM92444 = m92444(list);
        f97887 = (f97888 + 53) % 128;
        return c13142fkM92444;
    }

    /* JADX WARN: Code duplicated, block: B:10:0x003f  */
    /* JADX INFO: renamed from: ﻛ */
    public final AbstractC13103dz m92478(List<C13097dt> list) {
        f97888 = (f97887 + 25) % 128;
        AbstractC13103dz abstractC13103dzM92445 = m92445(list);
        if (!m92435(list)) {
            return abstractC13103dzM92445;
        }
        int i3 = f97887 + 69;
        f97888 = i3 % 128;
        if (i3 % 2 != 0) {
            C13090dm.m92485(this.f97892, abstractC13103dzM92445.m92551());
            m92437(list).m92525().hashCode();
            throw null;
        }
        C13090dm c13090dmM92485 = C13090dm.m92485(this.f97892, abstractC13103dzM92445.m92551());
        String strM92525 = m92437(list).m92525();
        int iHashCode = strM92525.hashCode();
        byte b3 = 0;
        if (iHashCode != 1216) {
            if (iHashCode == 3968 && strM92525.equals(m92468((char) ((-1) - TextUtils.lastIndexOf("", '0', 0)), 2 - (ViewConfiguration.getLongPressTimeout() >> 16), TextUtils.indexOf((CharSequence) "", '0') + 768).intern())) {
                f97887 = (f97888 + 3) % 128;
                b3 = 1;
            } else {
                b3 = -1;
            }
        } else if (!strM92525.equals(m92468((char) KeyEvent.normalizeMetaState(0), 2 - View.MeasureSpec.getSize(0), (SystemClock.currentThreadTimeMillis() > (-1L) ? 1 : (SystemClock.currentThreadTimeMillis() == (-1L) ? 0 : -1)) + 764).intern())) {
            b3 = -1;
        }
        if (b3 == 0) {
            return m92466(new C13114ej(abstractC13103dzM92445, m92478(list), c13090dmM92485));
        }
        if (b3 == 1) {
            return m92466(new C13133fb(abstractC13103dzM92445, m92478(list), c13090dmM92485));
        }
        this.f97894--;
        return abstractC13103dzM92445;
    }
}
