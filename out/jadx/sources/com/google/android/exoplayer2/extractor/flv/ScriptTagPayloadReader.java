package com.google.android.exoplayer2.extractor.flv;

import com.google.android.exoplayer2.extractor.DummyTrackOutput;
import com.google.android.exoplayer2.util.ParsableByteArray;
import com.json.mediationsdk.utils.IronSourceConstants;
import com.mbridge.msdk.playercommon.exoplayer2.C16907C;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes9.dex */
@Deprecated
final class ScriptTagPayloadReader extends TagPayloadReader {

    /* JADX INFO: renamed from: b */
    private long f75461b;

    /* JADX INFO: renamed from: c */
    private long[] f75462c;

    /* JADX INFO: renamed from: d */
    private long[] f75463d;

    public ScriptTagPayloadReader() {
        super(new DummyTrackOutput());
        this.f75461b = C16907C.TIME_UNSET;
        this.f75462c = new long[0];
        this.f75463d = new long[0];
    }

    /* JADX INFO: renamed from: g */
    private static Boolean m69484g(ParsableByteArray parsableByteArray) {
        return Boolean.valueOf(parsableByteArray.m73840H() == 1);
    }

    /* JADX INFO: renamed from: h */
    private static Object m69485h(ParsableByteArray parsableByteArray, int i3) {
        if (i3 == 0) {
            return m69487j(parsableByteArray);
        }
        if (i3 == 1) {
            return m69484g(parsableByteArray);
        }
        if (i3 == 2) {
            return m69491n(parsableByteArray);
        }
        if (i3 == 3) {
            return m69489l(parsableByteArray);
        }
        if (i3 == 8) {
            return m69488k(parsableByteArray);
        }
        if (i3 == 10) {
            return m69490m(parsableByteArray);
        }
        if (i3 != 11) {
            return null;
        }
        return m69486i(parsableByteArray);
    }

    /* JADX INFO: renamed from: i */
    private static Date m69486i(ParsableByteArray parsableByteArray) {
        Date date = new Date((long) m69487j(parsableByteArray).doubleValue());
        parsableByteArray.m73854V(2);
        return date;
    }

    /* JADX INFO: renamed from: j */
    private static Double m69487j(ParsableByteArray parsableByteArray) {
        return Double.valueOf(Double.longBitsToDouble(parsableByteArray.m73833A()));
    }

    /* JADX INFO: renamed from: k */
    private static HashMap m69488k(ParsableByteArray parsableByteArray) {
        int iM73844L = parsableByteArray.m73844L();
        HashMap map = new HashMap(iM73844L);
        for (int i3 = 0; i3 < iM73844L; i3++) {
            String strM69491n = m69491n(parsableByteArray);
            Object objM69485h = m69485h(parsableByteArray, m69492o(parsableByteArray));
            if (objM69485h != null) {
                map.put(strM69491n, objM69485h);
            }
        }
        return map;
    }

    /* JADX INFO: renamed from: l */
    private static HashMap m69489l(ParsableByteArray parsableByteArray) {
        HashMap map = new HashMap();
        while (true) {
            String strM69491n = m69491n(parsableByteArray);
            int iM69492o = m69492o(parsableByteArray);
            if (iM69492o == 9) {
                return map;
            }
            Object objM69485h = m69485h(parsableByteArray, iM69492o);
            if (objM69485h != null) {
                map.put(strM69491n, objM69485h);
            }
        }
    }

    /* JADX INFO: renamed from: m */
    private static ArrayList m69490m(ParsableByteArray parsableByteArray) {
        int iM73844L = parsableByteArray.m73844L();
        ArrayList arrayList = new ArrayList(iM73844L);
        for (int i3 = 0; i3 < iM73844L; i3++) {
            Object objM69485h = m69485h(parsableByteArray, m69492o(parsableByteArray));
            if (objM69485h != null) {
                arrayList.add(objM69485h);
            }
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: n */
    private static String m69491n(ParsableByteArray parsableByteArray) {
        int iM73846N = parsableByteArray.m73846N();
        int iM73859f = parsableByteArray.m73859f();
        parsableByteArray.m73854V(iM73846N);
        return new String(parsableByteArray.m73858e(), iM73859f, iM73846N);
    }

    /* JADX INFO: renamed from: o */
    private static int m69492o(ParsableByteArray parsableByteArray) {
        return parsableByteArray.m73840H();
    }

    @Override // com.google.android.exoplayer2.extractor.flv.TagPayloadReader
    /* JADX INFO: renamed from: b */
    protected boolean mo69473b(ParsableByteArray parsableByteArray) {
        return true;
    }

    @Override // com.google.android.exoplayer2.extractor.flv.TagPayloadReader
    /* JADX INFO: renamed from: c */
    protected boolean mo69474c(ParsableByteArray parsableByteArray, long j3) {
        if (m69492o(parsableByteArray) != 2 || !"onMetaData".equals(m69491n(parsableByteArray)) || parsableByteArray.m73855a() == 0 || m69492o(parsableByteArray) != 8) {
            return false;
        }
        HashMap mapM69488k = m69488k(parsableByteArray);
        Object obj = mapM69488k.get(IronSourceConstants.EVENTS_DURATION);
        if (obj instanceof Double) {
            double dDoubleValue = ((Double) obj).doubleValue();
            if (dDoubleValue > 0.0d) {
                this.f75461b = (long) (dDoubleValue * 1000000.0d);
            }
        }
        Object obj2 = mapM69488k.get("keyframes");
        if (obj2 instanceof Map) {
            Map map = (Map) obj2;
            Object obj3 = map.get("filepositions");
            Object obj4 = map.get("times");
            if ((obj3 instanceof List) && (obj4 instanceof List)) {
                List list = (List) obj3;
                List list2 = (List) obj4;
                int size = list2.size();
                this.f75462c = new long[size];
                this.f75463d = new long[size];
                for (int i3 = 0; i3 < size; i3++) {
                    Object obj5 = list.get(i3);
                    Object obj6 = list2.get(i3);
                    if (!(obj6 instanceof Double) || !(obj5 instanceof Double)) {
                        this.f75462c = new long[0];
                        this.f75463d = new long[0];
                        break;
                    }
                    this.f75462c[i3] = (long) (((Double) obj6).doubleValue() * 1000000.0d);
                    this.f75463d[i3] = ((Double) obj5).longValue();
                }
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: d */
    public long m69493d() {
        return this.f75461b;
    }

    /* JADX INFO: renamed from: e */
    public long[] m69494e() {
        return this.f75463d;
    }

    /* JADX INFO: renamed from: f */
    public long[] m69495f() {
        return this.f75462c;
    }
}
