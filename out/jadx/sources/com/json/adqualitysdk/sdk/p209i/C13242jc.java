package com.json.adqualitysdk.sdk.p209i;

import android.R;
import android.app.Activity;
import android.graphics.Color;
import android.media.AudioTrack;
import android.os.Handler;
import android.os.Looper;
import android.os.Process;
import android.text.AndroidCharacter;
import android.text.TextUtils;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.ExpandableListView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import java.util.Map;
import java.util.WeakHashMap;

/* JADX INFO: renamed from: com.ironsource.adqualitysdk.sdk.i.jc */
/* JADX INFO: loaded from: classes7.dex */
public final class C13242jc {

    /* JADX INFO: renamed from: ﱡ */
    private static int f98804 = 1;

    /* JADX INFO: renamed from: ﺙ */
    private static int f98805 = 0;

    /* JADX INFO: renamed from: ﻐ */
    private static C13242jc f98806 = null;

    /* JADX INFO: renamed from: ﾇ */
    private static long f98807 = 4887148152970834367L;

    /* JADX INFO: renamed from: ﻛ */
    private Map<RelativeLayout, Object> f98808 = new WeakHashMap();

    /* JADX INFO: renamed from: ｋ */
    private C13220ih f98809 = new C13220ih(-1, -1, -1, -1);

    /* JADX INFO: renamed from: ﾒ */
    private InterfaceC13246jg f98810;

    private C13242jc() {
    }

    /* JADX INFO: renamed from: ﻐ */
    static /* synthetic */ View.OnLayoutChangeListener m93030(C13242jc c13242jc, ViewGroup viewGroup) {
        int i3 = f98804 + 17;
        f98805 = i3 % 128;
        if (i3 % 2 == 0) {
            return c13242jc.m93045(viewGroup);
        }
        c13242jc.m93045(viewGroup);
        throw null;
    }

    /* JADX WARN: Code restructure failed: missing block: B:11:0x0020, code lost:
    
        r0 = com.json.adqualitysdk.sdk.p209i.C13269kd.m93279(r3);
     */
    /* JADX WARN: Code restructure failed: missing block: B:12:0x002c, code lost:
    
        if (com.json.adqualitysdk.sdk.p209i.C13247jh.m93087().m93089(r0) == false) goto L21;
     */
    /* JADX WARN: Code restructure failed: missing block: B:13:0x002e, code lost:
    
        r0 = com.json.adqualitysdk.sdk.p209i.C13242jc.f98804 + 25;
        com.json.adqualitysdk.sdk.p209i.C13242jc.f98805 = r0 % 128;
     */
    /* JADX WARN: Code restructure failed: missing block: B:14:0x003b, code lost:
    
        if ((r0 % 2) != 0) goto L19;
     */
    /* JADX WARN: Code restructure failed: missing block: B:16:0x0041, code lost:
    
        if (r3.findViewById(160766228) != null) goto L27;
     */
    /* JADX WARN: Code restructure failed: missing block: B:17:0x0043, code lost:
    
        m93043(r3, r4);
     */
    /* JADX WARN: Code restructure failed: missing block: B:18:0x0046, code lost:
    
        return;
     */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x0047, code lost:
    
        r3.findViewById(160766228);
     */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x004b, code lost:
    
        throw null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x0054, code lost:
    
        if (com.json.adqualitysdk.sdk.p209i.C13247jh.m93087().m93091(r0) == false) goto L28;
     */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x0056, code lost:
    
        m93046(r3, r4);
     */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x0059, code lost:
    
        return;
     */
    /* JADX WARN: Code restructure failed: missing block: B:27:?, code lost:
    
        return;
     */
    /* JADX WARN: Code restructure failed: missing block: B:28:?, code lost:
    
        return;
     */
    /* JADX WARN: Code restructure failed: missing block: B:6:0x0016, code lost:
    
        if (m93044(r3) != false) goto L25;
     */
    /* JADX WARN: Code restructure failed: missing block: B:9:0x001d, code lost:
    
        if (m93044(r3) != false) goto L25;
     */
    /* JADX INFO: renamed from: ﻐ */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private void m93031(ViewGroup viewGroup, View.OnLayoutChangeListener onLayoutChangeListener) {
        if (viewGroup != null) {
            int i3 = f98804 + 107;
            f98805 = i3 % 128;
            if (i3 % 2 != 0) {
                int i4 = 28 / 0;
            }
        }
        f98805 = (f98804 + 47) % 128;
    }

    /* JADX INFO: renamed from: ﻐ */
    static /* synthetic */ void m93032(C13242jc c13242jc, MotionEvent motionEvent) {
        int i3 = f98805 + 119;
        f98804 = i3 % 128;
        int i4 = i3 % 2;
        c13242jc.m93034(motionEvent);
        if (i4 == 0) {
            throw null;
        }
        int i5 = f98805 + 23;
        f98804 = i5 % 128;
        if (i5 % 2 == 0) {
            int i6 = 12 / 0;
        }
    }

    /* JADX INFO: renamed from: ﻛ */
    static /* synthetic */ ViewGroup m93033(ViewGroup viewGroup, ViewGroup viewGroup2) {
        int i3 = f98805 + 67;
        f98804 = i3 % 128;
        if (i3 % 2 == 0) {
            m93037(viewGroup, viewGroup2);
            throw null;
        }
        ViewGroup viewGroupM93037 = m93037(viewGroup, viewGroup2);
        int i4 = f98805 + 37;
        f98804 = i4 % 128;
        if (i4 % 2 != 0) {
            return viewGroupM93037;
        }
        throw null;
    }

    /* JADX INFO: renamed from: ﻛ */
    private void m93034(MotionEvent motionEvent) {
        try {
            final MotionEvent motionEventObtain = MotionEvent.obtain(motionEvent);
            C13278t.m93387(new AbstractRunnableC13227io() { // from class: com.ironsource.adqualitysdk.sdk.i.jc.6

                /* JADX INFO: renamed from: ﻏ */
                private static int f98825 = 1;

                /* JADX INFO: renamed from: ﻛ */
                private static char[] f98826 = {'G', 35958, 6235, 42028, 12297, 48366, 18632, 54489, 24741, 60553, 31084, 1362, 37201, 7457, 43288, 13795, 49614, 19935, 55718, 26045, 62061, 32336, 2634, 38463, 8723, 44783, 'T', 35957, 6209, 42029, 12288, 48290, 18681, 54464, 24757, 60548, 31088, 1342, 37194, 7479, 43279, 13795, 49609, 19916, 55729, 25994, 61992, 32333, 2633, 38434, 8784, 44773, 15042, 50846, 21178, 56989, 27513, 63304, 33572, 3881, 39764, 10221, 46023, 16301, 52142, 22418, 58489, 28740, 64549, 34858, 5149, 41185, 11414, 47334, 17563, ',', 35898, '}', 'E', 35944, 6214, 42017, 12314, 48290, 18677, 54488, 24816, 60549, 31082, 1354, 37207, 7463, 43279, 13806};

                /* JADX INFO: renamed from: ｋ */
                private static long f98827 = -8687369146991932390L;

                /* JADX INFO: renamed from: ﾇ */
                private static int f98828;

                /* JADX INFO: renamed from: ﾒ */
                private static String m93052(char c3, int i3, int i4) {
                    String str;
                    synchronized (C13077d.f97765) {
                        try {
                            char[] cArr = new char[i3];
                            C13077d.f97764 = 0;
                            while (true) {
                                int i5 = C13077d.f97764;
                                if (i5 < i3) {
                                    cArr[i5] = (char) ((((long) f98826[i4 + i5]) ^ (((long) i5) * f98827)) ^ ((long) c3));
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

                @Override // com.json.adqualitysdk.sdk.p209i.AbstractRunnableC13227io
                /* JADX INFO: renamed from: ｋ */
                public final void mo90808() {
                    int i3 = f98825 + 91;
                    f98828 = i3 % 128;
                    try {
                        if (i3 % 2 != 0) {
                            C13260ju.m93179(Math.round(motionEventObtain.getRawX()), Math.round(motionEventObtain.getRawY()));
                            throw null;
                        }
                        int iRound = Math.round(motionEventObtain.getRawX());
                        int iRound2 = Math.round(motionEventObtain.getRawY());
                        if (C13260ju.m93179(iRound, iRound2)) {
                            C13242jc.m93036(C13242jc.this, new C13220ih(iRound, iRound2, C13255jp.m93128(), C13255jp.m93129()));
                            return;
                        }
                        String strIntern = m93052((char) (AndroidCharacter.getMirror('0') - '0'), 25 - Process.getGidForName(""), (-16777216) - Color.rgb(0, 0, 0)).intern();
                        StringBuilder sb = new StringBuilder();
                        sb.append(m93052((char) (ViewConfiguration.getTouchSlop() >> 8), 48 - (ExpandableListView.getPackedPositionForChild(0, 0) > 0L ? 1 : (ExpandableListView.getPackedPositionForChild(0, 0) == 0L ? 0 : -1)), (ViewConfiguration.getLongPressTimeout() >> 16) + 26).intern());
                        sb.append(iRound);
                        sb.append(m93052((char) TextUtils.getOffsetBefore("", 0), TextUtils.indexOf((CharSequence) "", '0', 0, 0) + 3, View.combineMeasuredStates(0, 0) + 75).intern());
                        sb.append(iRound2);
                        sb.append(m93052((char) ((AudioTrack.getMaxVolume() > 0.0f ? 1 : (AudioTrack.getMaxVolume() == 0.0f ? 0 : -1)) - 1), 1 - (ViewConfiguration.getKeyRepeatDelay() >> 16), Color.green(0) + 77).intern());
                        C13270l.m93301(strIntern, sb.toString());
                        f98825 = (f98828 + 67) % 128;
                    } catch (Throwable th) {
                        C13262jw.m93190(m93052((char) ((AudioTrack.getMaxVolume() > 0.0f ? 1 : (AudioTrack.getMaxVolume() == 0.0f ? 0 : -1)) - 1), 26 - TextUtils.indexOf("", "", 0), View.MeasureSpec.getMode(0)).intern(), m93052((char) (ViewConfiguration.getLongPressTimeout() >> 16), 16 - (ViewConfiguration.getScrollBarFadeDuration() >> 16), (ViewConfiguration.getScrollBarFadeDuration() >> 16) + 78).intern(), th, false);
                    }
                }
            });
            f98805 = (f98804 + 5) % 128;
        } catch (Throwable th) {
            C13262jw.m93190(m93038("ଉ\ue746ﵑ䁙\u0b4e隕Ṁᔆ추\udf91坿小蚄ᢒ豏ꌠ徔ↆ앗\uea0d႗檌ɍㄧ\ue980뎟㭍砙ꊂﲄ", 1 - TextUtils.indexOf("", "")).intern(), m93038("퀂菖嘧ಡ큇\uf21b딫姳ᚌ뭍ﰺჽ嶎簕✸\ueffa蒑䕅渡\ua6ff쮇บꤡ綬㊜휜逺㓐秊頞\udb33\uf3a4ꂔ愔Ȳ쫙", 1 - (ExpandableListView.getPackedPositionForGroup(0) > 0L ? 1 : (ExpandableListView.getPackedPositionForGroup(0) == 0L ? 0 : -1))).intern(), th, false);
        }
    }

    /* JADX INFO: renamed from: ﻛ */
    private static void m93035(View view, ViewOnTouchListenerC13189hd.e eVar) {
        f98805 = (f98804 + 53) % 128;
        C13257jr.m93138(view, eVar);
        int i3 = f98804 + 9;
        f98805 = i3 % 128;
        if (i3 % 2 != 0) {
            throw null;
        }
    }

    /* JADX INFO: renamed from: ﻛ */
    static /* synthetic */ void m93036(C13242jc c13242jc, C13220ih c13220ih) {
        f98805 = (f98804 + 123) % 128;
        c13242jc.m93039(c13220ih);
        int i3 = f98805 + 75;
        f98804 = i3 % 128;
        if (i3 % 2 == 0) {
            throw null;
        }
    }

    /* JADX INFO: renamed from: ｋ */
    private static ViewGroup m93037(ViewGroup viewGroup, ViewGroup viewGroup2) {
        if (viewGroup2 == null) {
            return viewGroup;
        }
        ViewGroup viewGroup3 = viewGroup2;
        while (viewGroup2 != null) {
            f98804 = (f98805 + 47) % 128;
            ViewParent parent = viewGroup2.getParent();
            if (parent != viewGroup) {
                if (!(parent instanceof ViewGroup)) {
                    break;
                }
                f98805 = (f98804 + 69) % 128;
                viewGroup3 = viewGroup2;
                viewGroup2 = (ViewGroup) parent;
            } else {
                f98804 = (f98805 + 121) % 128;
                return viewGroup3 == viewGroup2 ? viewGroup2 : viewGroup3;
            }
        }
        return viewGroup2;
    }

    /* JADX INFO: renamed from: ｋ */
    private static String m93038(String str, int i3) {
        String str2;
        Object charArray = str;
        if (str != null) {
            charArray = str.toCharArray();
        }
        char[] cArr = (char[]) charArray;
        synchronized (C13212i.f98522) {
            try {
                char[] cArrM92874 = C13212i.m92874(f98807, cArr, i3);
                C13212i.f98521 = 4;
                while (true) {
                    int i4 = C13212i.f98521;
                    if (i4 < cArrM92874.length) {
                        C13212i.f98520 = i4 - 4;
                        int i5 = C13212i.f98521;
                        cArrM92874[i5] = (char) (((long) (cArrM92874[i5] ^ cArrM92874[i5 % 4])) ^ (((long) C13212i.f98520) * f98807));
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

    /* JADX INFO: renamed from: ｋ */
    private synchronized void m93039(C13220ih c13220ih) {
        int i3 = f98804 + 75;
        f98805 = i3 % 128;
        if (i3 % 2 != 0) {
            this.f98809 = c13220ih;
            throw null;
        }
        this.f98809 = c13220ih;
    }

    /* JADX INFO: renamed from: ｋ */
    static /* synthetic */ void m93040(C13242jc c13242jc, ViewGroup viewGroup, View.OnLayoutChangeListener onLayoutChangeListener) {
        f98804 = (f98805 + 93) % 128;
        c13242jc.m93046(viewGroup, onLayoutChangeListener);
        int i3 = f98805 + 11;
        f98804 = i3 % 128;
        if (i3 % 2 == 0) {
            int i4 = 27 / 0;
        }
    }

    /* JADX INFO: renamed from: ﾇ */
    public static synchronized C13242jc m93041() {
        try {
            f98804 = (f98805 + 71) % 128;
            if (f98806 == null) {
                f98806 = new C13242jc();
                f98805 = (f98804 + 29) % 128;
            }
        } catch (Throwable th) {
            throw th;
        }
        return f98806;
    }

    /* JADX INFO: renamed from: ﾇ */
    static /* synthetic */ void m93042(View view, ViewOnTouchListenerC13189hd.e eVar) {
        f98805 = (f98804 + 5) % 128;
        m93035(view, eVar);
        int i3 = f98805 + 73;
        f98804 = i3 % 128;
        if (i3 % 2 == 0) {
            throw null;
        }
    }

    /* JADX INFO: renamed from: ﾇ */
    private void m93043(final ViewGroup viewGroup, final View.OnLayoutChangeListener onLayoutChangeListener) {
        final RelativeLayout relativeLayout = new RelativeLayout(viewGroup.getContext()) { // from class: com.ironsource.adqualitysdk.sdk.i.jc.5
            @Override // android.view.ViewGroup
            public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
                C13242jc.m93032(C13242jc.this, motionEvent);
                return super.onInterceptTouchEvent(motionEvent);
            }
        };
        relativeLayout.setAlpha(0.0f);
        synchronized (this) {
            this.f98808.put(relativeLayout, new Object());
        }
        relativeLayout.setId(160766228);
        new Handler(Looper.getMainLooper()).post(new AbstractRunnableC13227io() { // from class: com.ironsource.adqualitysdk.sdk.i.jc.3
            @Override // com.json.adqualitysdk.sdk.p209i.AbstractRunnableC13227io
            /* JADX INFO: renamed from: ｋ */
            public final void mo90808() {
                viewGroup.addView(relativeLayout, new ViewGroup.LayoutParams(-1, -1));
                viewGroup.removeOnLayoutChangeListener(onLayoutChangeListener);
                viewGroup.addOnLayoutChangeListener(onLayoutChangeListener);
            }
        });
    }

    /* JADX INFO: renamed from: ﾇ */
    private static boolean m93044(ViewGroup viewGroup) {
        try {
            if (viewGroup.getChildCount() == 0) {
                int i3 = f98805 + 47;
                f98804 = i3 % 128;
                return i3 % 2 == 0;
            }
            for (int i4 = 0; i4 < viewGroup.getChildCount(); i4++) {
                if (!(viewGroup.getChildAt(i4) instanceof TextView)) {
                    f98804 = (f98805 + 53) % 128;
                    return false;
                }
            }
            return true;
        } catch (Throwable th) {
            C13270l.m93303(m93038("ଉ\ue746ﵑ䁙\u0b4e隕Ṁᔆ추\udf91坿小蚄ᢒ豏ꌠ徔ↆ앗\uea0d႗檌ɍㄧ\ue980뎟㭍砙ꊂﲄ", (ViewConfiguration.getGlobalActionKeyTimeout() > 0L ? 1 : (ViewConfiguration.getGlobalActionKeyTimeout() == 0L ? 0 : -1))).intern(), m93038("꽡ꢨ텵嶃꼤\ud965㉹࣑槯逳筬䇒⋼坼ꁨ뻟ﯻ湼\ue927\uf7db듷┧⹍ⳇ䷨ﱴ\u1758旘ۦ덺屣ꊆ\udfe6䩤蕹鯖飠Ş쩅탭冝\ud85c㍁৶櫀鼟硷䛳⏍噏ꅱ뿻ﳔ浐\ue648", 1 - (ViewConfiguration.getMaximumDrawingCacheSize() >> 24)).intern(), th);
            return false;
        }
    }

    /* JADX INFO: renamed from: ﾒ */
    private View.OnLayoutChangeListener m93045(final ViewGroup viewGroup) {
        View.OnLayoutChangeListener onLayoutChangeListener = new View.OnLayoutChangeListener() { // from class: com.ironsource.adqualitysdk.sdk.i.jc.1

            /* JADX INFO: renamed from: ﮐ */
            private static char f98811 = 4342;

            /* JADX INFO: renamed from: ﺙ */
            private static int f98812 = 1;

            /* JADX INFO: renamed from: ﻏ */
            private static int f98813 = 0;

            /* JADX INFO: renamed from: ﻛ */
            private static char f98814 = 41972;

            /* JADX INFO: renamed from: ﾇ */
            private static char f98815 = 63009;

            /* JADX INFO: renamed from: ﾒ */
            private static char f98816 = 12178;

            /* JADX INFO: renamed from: ﻐ */
            private static String m93051(String str, int i3) {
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
                                    char c5 = (char) (c3 - (((c4 + i5) ^ ((c4 << 4) + f98816)) ^ ((c4 >>> 5) + f98811)));
                                    cArr3[1] = c5;
                                    cArr3[0] = (char) (c4 - (((c5 >>> 5) + f98815) ^ ((c5 + i5) ^ ((c5 << 4) + f98814))));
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

            @Override // android.view.View.OnLayoutChangeListener
            public final void onLayoutChange(View view, int i3, int i4, int i5, int i6, int i7, int i8, int i9, int i10) {
                int i11 = f98812 + 21;
                f98813 = i11 % 128;
                if (i11 % 2 != 0) {
                    C13276r.m93362().m93372();
                    throw null;
                }
                if (!C13276r.m93362().m93372()) {
                    try {
                        C13242jc.m93047(C13242jc.this, viewGroup, this);
                        return;
                    } catch (Throwable th) {
                        C13262jw.m93190(m93051("ꑻ\udfd2뒅怦催鐕\udef4氾쯝君韚Հ牐밥퓯趮멗矁涟빣멢Ͻ䴾較ꨆ䰼", 26 - (ViewConfiguration.getPressedStateDuration() >> 16)).intern(), m93051("뚬迤璶\uf56c꽀ꁻ做薞᳀\uefc6곬\ue697贅潯\ue1ed䫢㢝쉈\uf01d촖⻂농⦲\ue747", (ViewConfiguration.getScrollFriction() > 0.0f ? 1 : (ViewConfiguration.getScrollFriction() == 0.0f ? 0 : -1)) + 22).intern(), th, false);
                    }
                }
                f98812 = (f98813 + 91) % 128;
            }
        };
        f98805 = (f98804 + 13) % 128;
        return onLayoutChangeListener;
    }

    /* JADX INFO: renamed from: ﾒ */
    private void m93046(final ViewGroup viewGroup, final View.OnLayoutChangeListener onLayoutChangeListener) {
        final ViewOnTouchListenerC13189hd.e eVar = new ViewOnTouchListenerC13189hd.e() { // from class: com.ironsource.adqualitysdk.sdk.i.jc.4
            @Override // com.json.adqualitysdk.sdk.p209i.ViewOnTouchListenerC13189hd.e
            /* JADX INFO: renamed from: ｋ */
            public final boolean mo92245(ViewOnTouchListenerC13189hd viewOnTouchListenerC13189hd, View view, MotionEvent motionEvent) {
                C13242jc.m93032(C13242jc.this, motionEvent);
                return true;
            }
        };
        new Handler(Looper.getMainLooper()).post(new AbstractRunnableC13227io() { // from class: com.ironsource.adqualitysdk.sdk.i.jc.9
            @Override // com.json.adqualitysdk.sdk.p209i.AbstractRunnableC13227io
            /* JADX INFO: renamed from: ｋ */
            public final void mo90808() {
                C13242jc.m93042(viewGroup, eVar);
                for (int i3 = 0; i3 < viewGroup.getChildCount(); i3++) {
                    View childAt = viewGroup.getChildAt(i3);
                    if (childAt instanceof ViewGroup) {
                        C13242jc.m93040(C13242jc.this, (ViewGroup) childAt, onLayoutChangeListener);
                    } else {
                        C13242jc.m93042(childAt, eVar);
                    }
                }
                viewGroup.removeOnLayoutChangeListener(onLayoutChangeListener);
                viewGroup.addOnLayoutChangeListener(onLayoutChangeListener);
            }
        });
        int i3 = f98804 + 119;
        f98805 = i3 % 128;
        if (i3 % 2 != 0) {
            throw null;
        }
    }

    /* JADX INFO: renamed from: ﾒ */
    static /* synthetic */ void m93047(C13242jc c13242jc, ViewGroup viewGroup, View.OnLayoutChangeListener onLayoutChangeListener) {
        int i3 = f98804 + 47;
        f98805 = i3 % 128;
        int i4 = i3 % 2;
        c13242jc.m93031(viewGroup, onLayoutChangeListener);
        if (i4 != 0) {
            int i5 = 92 / 0;
        }
    }

    /* JADX INFO: renamed from: ﻐ */
    public final synchronized void m93048() {
        try {
            int i3 = f98805 + 29;
            f98804 = i3 % 128;
            if (i3 % 2 == 0) {
                throw null;
            }
            if (this.f98810 == null) {
                this.f98810 = new InterfaceC13246jg() { // from class: com.ironsource.adqualitysdk.sdk.i.jc.2
                    @Override // com.json.adqualitysdk.sdk.p209i.InterfaceC13246jg
                    /* JADX INFO: renamed from: ﻐ */
                    public final void mo90751(View view) {
                        if (C13276r.m93362().m93372()) {
                            C13242jc.this.m93050();
                            return;
                        }
                        if (view instanceof ViewGroup) {
                            ViewGroup viewGroupM93033 = (ViewGroup) view;
                            if (viewGroupM93033.getContext() instanceof Activity) {
                                viewGroupM93033 = C13242jc.m93033(viewGroupM93033, (ViewGroup) ((Activity) viewGroupM93033.getContext()).findViewById(R.id.content));
                            }
                            C13242jc c13242jc = C13242jc.this;
                            C13242jc.m93047(c13242jc, viewGroupM93033, C13242jc.m93030(c13242jc, viewGroupM93033));
                        }
                    }

                    @Override // com.json.adqualitysdk.sdk.p209i.InterfaceC13246jg
                    /* JADX INFO: renamed from: ﻛ */
                    public final void mo90753(View view) {
                    }
                };
                C13241jb.m93026().m93028(this.f98810);
            }
            int i4 = f98804 + 65;
            f98805 = i4 % 128;
            if (i4 % 2 != 0) {
                int i5 = 96 / 0;
                return;
            }
            return;
        } catch (Throwable th) {
            throw th;
        }
        throw th;
    }

    /* JADX INFO: renamed from: ｋ */
    public final synchronized C13220ih m93049() {
        C13220ih c13220ih;
        try {
            int i3 = f98804 + 123;
            f98805 = i3 % 128;
            if (i3 % 2 != 0) {
                c13220ih = this.f98809;
                int i4 = 68 / 0;
            } else {
                c13220ih = this.f98809;
            }
        } catch (Throwable th) {
            throw th;
        }
        return c13220ih;
    }

    /* JADX INFO: renamed from: ﾒ */
    public final synchronized void m93050() {
        try {
            int i3 = f98805;
            f98804 = (i3 + 101) % 128;
            if (this.f98810 != null) {
                f98804 = (i3 + 121) % 128;
                for (RelativeLayout relativeLayout : this.f98808.keySet()) {
                    ViewParent parent = relativeLayout.getParent();
                    if (parent instanceof ViewGroup) {
                        ((ViewGroup) parent).removeView(relativeLayout);
                    }
                }
                this.f98808.clear();
                C13241jb.m93026().m93029(this.f98810);
                this.f98810 = null;
            }
        } catch (Throwable th) {
            throw th;
        }
    }
}
