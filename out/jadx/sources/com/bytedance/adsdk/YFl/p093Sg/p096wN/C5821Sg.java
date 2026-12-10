package com.bytedance.adsdk.YFl.p093Sg.p096wN;

import com.bytedance.adsdk.YFl.p093Sg.AlY.EnumC5798tN;
import com.bytedance.adsdk.YFl.p093Sg.p094Sg.YFl;
import com.bytedance.adsdk.YFl.p093Sg.p094Sg.YFl.AbstractC5808lG;
import com.bytedance.adsdk.YFl.p093Sg.p094Sg.YFl.AlY;
import com.bytedance.adsdk.YFl.p093Sg.p094Sg.YFl.C5803GA;
import com.bytedance.adsdk.YFl.p093Sg.p094Sg.YFl.C5805Sg;
import com.bytedance.adsdk.YFl.p093Sg.p094Sg.YFl.C5807eT;
import com.bytedance.adsdk.YFl.p093Sg.p094Sg.YFl.C5810qO;
import com.bytedance.adsdk.YFl.p093Sg.p094Sg.YFl.C5811tN;
import com.bytedance.adsdk.YFl.p093Sg.p094Sg.YFl.C5812vc;
import com.bytedance.adsdk.YFl.p093Sg.p094Sg.YFl.C5813wN;
import com.bytedance.adsdk.YFl.p093Sg.p094Sg.YFl.NjR;
import com.bytedance.adsdk.YFl.p093Sg.p094Sg.YFl.Wwa;
import com.bytedance.adsdk.YFl.p093Sg.p094Sg.YFl.YoT;
import com.bytedance.adsdk.YFl.p093Sg.p094Sg.YFl.pDU;
import com.bytedance.adsdk.YFl.p093Sg.p094Sg.YFl.qsH;
import java.util.Deque;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;

/* JADX INFO: renamed from: com.bytedance.adsdk.YFl.Sg.wN.Sg */
/* JADX INFO: loaded from: classes11.dex */
public class C5821Sg {

    /* JADX INFO: renamed from: com.bytedance.adsdk.YFl.Sg.wN.Sg$1, reason: invalid class name */
    /* JADX INFO: loaded from: classes3.dex */
    static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] YFl;

        static {
            int[] iArr = new int[EnumC5798tN.values().length];
            YFl = iArr;
            try {
                iArr[EnumC5798tN.MINUS.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                YFl[EnumC5798tN.PLUS.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                YFl[EnumC5798tN.DIVISION.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                YFl[EnumC5798tN.MULTI.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                YFl[EnumC5798tN.MOD.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                YFl[EnumC5798tN.EQ.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                YFl[EnumC5798tN.NOT_EQ.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                YFl[EnumC5798tN.GT.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                YFl[EnumC5798tN.LT.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                YFl[EnumC5798tN.GT_EQ.ordinal()] = 10;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                YFl[EnumC5798tN.LT_EQ.ordinal()] = 11;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                YFl[EnumC5798tN.DOUBLE_AMP.ordinal()] = 12;
            } catch (NoSuchFieldError unused12) {
            }
            try {
                YFl[EnumC5798tN.DOUBLE_BAR.ordinal()] = 13;
            } catch (NoSuchFieldError unused13) {
            }
        }
    }

    /* JADX INFO: renamed from: Sg */
    private static Deque<YFl> m56455Sg(List<YFl> list, String str, int i3) {
        LinkedList<YFl> linkedList = new LinkedList(list);
        int i4 = 5;
        while (i4 > 0) {
            LinkedList linkedList2 = new LinkedList();
            for (YFl yFl : linkedList) {
                if (!linkedList2.isEmpty() && EnumC5798tN.YFl(((YFl) linkedList2.peekLast()).YFl()) && ((EnumC5798tN) ((YFl) linkedList2.peekLast()).YFl()).m56448Sg() == i4) {
                    YFl yFl2 = (YFl) linkedList2.pollLast();
                    YFl yFl3 = (YFl) linkedList2.pollLast();
                    if (EnumC5798tN.YFl(yFl3.YFl()) || EnumC5798tN.YFl(yFl.YFl())) {
                        throw new IllegalArgumentException(str.substring(0, i3));
                    }
                    linkedList2.addLast(YFl(yFl3, yFl2, yFl));
                } else {
                    linkedList2.addLast(yFl);
                }
            }
            i4--;
            linkedList = linkedList2;
        }
        return linkedList;
    }

    private static YFl YFl(YFl yFl, YFl yFl2, YFl yFl3) {
        AbstractC5808lG c5807eT;
        switch (AnonymousClass1.YFl[((EnumC5798tN) yFl2.YFl()).ordinal()]) {
            case 1:
                c5807eT = new C5807eT();
                break;
            case 2:
                c5807eT = new Wwa();
                break;
            case 3:
                c5807eT = new com.bytedance.adsdk.YFl.p093Sg.p094Sg.YFl.YFl();
                break;
            case 4:
                c5807eT = new C5803GA();
                break;
            case 5:
                c5807eT = new YoT();
                break;
            case 6:
                c5807eT = new AlY();
                break;
            case 7:
                c5807eT = new pDU();
                break;
            case 8:
                c5807eT = new C5812vc();
                break;
            case 9:
                c5807eT = new NjR();
                break;
            case 10:
                c5807eT = new C5813wN();
                break;
            case 11:
                c5807eT = new qsH();
                break;
            case 12:
                c5807eT = new C5805Sg();
                break;
            case 13:
                c5807eT = new C5811tN();
                break;
            default:
                throw new UnsupportedOperationException(yFl2.YFl().toString());
        }
        c5807eT.YFl(yFl);
        c5807eT.m56452Sg(yFl3);
        return c5807eT;
    }

    public static YFl YFl(List<YFl> list, String str, int i3) {
        m56456tN(list, str, i3);
        Deque<YFl> dequeYFl = YFl(m56455Sg(list, str, i3));
        if (dequeYFl.size() == 1) {
            return dequeYFl.getFirst();
        }
        throw new IllegalStateException();
    }

    private static Deque<YFl> YFl(Deque<YFl> deque) {
        LinkedList linkedList = new LinkedList();
        for (YFl yFl : deque) {
            if (linkedList.isEmpty() || ((YFl) linkedList.peekLast()).YFl() != EnumC5798tN.COLON) {
                linkedList.addLast(yFl);
            } else {
                linkedList.pollLast();
                YFl yFl2 = (YFl) linkedList.pollLast();
                if (((YFl) linkedList.pollLast()).YFl() != EnumC5798tN.QUESTION) {
                    throw new IllegalStateException();
                }
                YFl yFl3 = (YFl) linkedList.pollLast();
                C5810qO c5810qO = new C5810qO();
                c5810qO.YFl(yFl3);
                c5810qO.mo56449Sg(yFl2);
                c5810qO.mo56450tN(yFl);
                linkedList.addLast(c5810qO);
            }
        }
        return linkedList;
    }

    public static boolean YFl(Object obj) {
        if (obj == null) {
            return false;
        }
        if (!(obj instanceof Boolean) || ((Boolean) obj).booleanValue()) {
            return !(obj instanceof Number) || ((Number) obj).floatValue() >= 0.0f;
        }
        return false;
    }

    /* JADX INFO: renamed from: tN */
    private static void m56456tN(List<YFl> list, String str, int i3) {
        Iterator<YFl> it = list.iterator();
        while (it.hasNext()) {
            if (com.bytedance.adsdk.YFl.p093Sg.AlY.AlY.YFl(it.next().YFl())) {
                throw new IllegalArgumentException(str.substring(0, i3));
            }
        }
    }
}
