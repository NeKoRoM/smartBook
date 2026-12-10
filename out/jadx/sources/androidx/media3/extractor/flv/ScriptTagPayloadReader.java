package androidx.media3.extractor.flv;

import androidx.media3.common.util.ParsableByteArray;
import androidx.media3.extractor.DummyTrackOutput;
import com.json.mediationsdk.utils.IronSourceConstants;
import com.mbridge.msdk.playercommon.exoplayer2.C16907C;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes7.dex */
final class ScriptTagPayloadReader extends TagPayloadReader {

    /* JADX INFO: renamed from: b */
    private long f44240b;

    /* JADX INFO: renamed from: c */
    private long[] f44241c;

    /* JADX INFO: renamed from: d */
    private long[] f44242d;

    public ScriptTagPayloadReader() {
        super(new DummyTrackOutput());
        this.f44240b = C16907C.TIME_UNSET;
        this.f44241c = new long[0];
        this.f44242d = new long[0];
    }

    /* JADX INFO: renamed from: g */
    private static Boolean m37432g(ParsableByteArray parsableByteArray) {
        return Boolean.valueOf(parsableByteArray.m32839H() == 1);
    }

    /* JADX INFO: renamed from: h */
    private static Object m37433h(ParsableByteArray parsableByteArray, int i3) {
        if (i3 == 0) {
            return m37435j(parsableByteArray);
        }
        if (i3 == 1) {
            return m37432g(parsableByteArray);
        }
        if (i3 == 2) {
            return m37439n(parsableByteArray);
        }
        if (i3 == 3) {
            return m37437l(parsableByteArray);
        }
        if (i3 == 8) {
            return m37436k(parsableByteArray);
        }
        if (i3 == 10) {
            return m37438m(parsableByteArray);
        }
        if (i3 != 11) {
            return null;
        }
        return m37434i(parsableByteArray);
    }

    /* JADX INFO: renamed from: i */
    private static Date m37434i(ParsableByteArray parsableByteArray) {
        Date date = new Date((long) m37435j(parsableByteArray).doubleValue());
        parsableByteArray.m32853V(2);
        return date;
    }

    /* JADX INFO: renamed from: j */
    private static Double m37435j(ParsableByteArray parsableByteArray) {
        return Double.valueOf(Double.longBitsToDouble(parsableByteArray.m32832A()));
    }

    /* JADX INFO: renamed from: k */
    private static HashMap m37436k(ParsableByteArray parsableByteArray) {
        int iM32843L = parsableByteArray.m32843L();
        HashMap map = new HashMap(iM32843L);
        for (int i3 = 0; i3 < iM32843L; i3++) {
            String strM37439n = m37439n(parsableByteArray);
            Object objM37433h = m37433h(parsableByteArray, m37440o(parsableByteArray));
            if (objM37433h != null) {
                map.put(strM37439n, objM37433h);
            }
        }
        return map;
    }

    /* JADX INFO: renamed from: l */
    private static HashMap m37437l(ParsableByteArray parsableByteArray) {
        HashMap map = new HashMap();
        while (true) {
            String strM37439n = m37439n(parsableByteArray);
            int iM37440o = m37440o(parsableByteArray);
            if (iM37440o == 9) {
                return map;
            }
            Object objM37433h = m37433h(parsableByteArray, iM37440o);
            if (objM37433h != null) {
                map.put(strM37439n, objM37433h);
            }
        }
    }

    /* JADX INFO: renamed from: m */
    private static ArrayList m37438m(ParsableByteArray parsableByteArray) {
        int iM32843L = parsableByteArray.m32843L();
        ArrayList arrayList = new ArrayList(iM32843L);
        for (int i3 = 0; i3 < iM32843L; i3++) {
            Object objM37433h = m37433h(parsableByteArray, m37440o(parsableByteArray));
            if (objM37433h != null) {
                arrayList.add(objM37433h);
            }
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: n */
    private static String m37439n(ParsableByteArray parsableByteArray) {
        int iM32845N = parsableByteArray.m32845N();
        int iM32858f = parsableByteArray.m32858f();
        parsableByteArray.m32853V(iM32845N);
        return new String(parsableByteArray.m32857e(), iM32858f, iM32845N);
    }

    /* JADX INFO: renamed from: o */
    private static int m37440o(ParsableByteArray parsableByteArray) {
        return parsableByteArray.m32839H();
    }

    @Override // androidx.media3.extractor.flv.TagPayloadReader
    /* JADX INFO: renamed from: b */
    protected boolean mo37421b(ParsableByteArray parsableByteArray) {
        return true;
    }

    @Override // androidx.media3.extractor.flv.TagPayloadReader
    /* JADX INFO: renamed from: c */
    protected boolean mo37422c(ParsableByteArray parsableByteArray, long j3) {
        if (m37440o(parsableByteArray) != 2 || !"onMetaData".equals(m37439n(parsableByteArray)) || parsableByteArray.m32854a() == 0 || m37440o(parsableByteArray) != 8) {
            return false;
        }
        HashMap mapM37436k = m37436k(parsableByteArray);
        Object obj = mapM37436k.get(IronSourceConstants.EVENTS_DURATION);
        if (obj instanceof Double) {
            double dDoubleValue = ((Double) obj).doubleValue();
            if (dDoubleValue > 0.0d) {
                this.f44240b = (long) (dDoubleValue * 1000000.0d);
            }
        }
        Object obj2 = mapM37436k.get("keyframes");
        if (obj2 instanceof Map) {
            Map map = (Map) obj2;
            Object obj3 = map.get("filepositions");
            Object obj4 = map.get("times");
            if ((obj3 instanceof List) && (obj4 instanceof List)) {
                List list = (List) obj3;
                List list2 = (List) obj4;
                int size = list2.size();
                this.f44241c = new long[size];
                this.f44242d = new long[size];
                for (int i3 = 0; i3 < size; i3++) {
                    Object obj5 = list.get(i3);
                    Object obj6 = list2.get(i3);
                    if (!(obj6 instanceof Double) || !(obj5 instanceof Double)) {
                        this.f44241c = new long[0];
                        this.f44242d = new long[0];
                        break;
                    }
                    this.f44241c[i3] = (long) (((Double) obj6).doubleValue() * 1000000.0d);
                    this.f44242d[i3] = ((Double) obj5).longValue();
                }
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: d */
    public long m37441d() {
        return this.f44240b;
    }

    /* JADX INFO: renamed from: e */
    public long[] m37442e() {
        return this.f44242d;
    }

    /* JADX INFO: renamed from: f */
    public long[] m37443f() {
        return this.f44241c;
    }
}
