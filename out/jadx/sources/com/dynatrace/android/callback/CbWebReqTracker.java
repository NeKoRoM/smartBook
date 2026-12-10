package com.dynatrace.android.callback;

import com.dynatrace.android.agent.CustomSegment;
import com.dynatrace.android.agent.DTXAutoAction;
import com.dynatrace.android.agent.Global;
import com.dynatrace.android.agent.WebReqTag;
import com.dynatrace.android.agent.data.Session;

/* JADX INFO: loaded from: classes3.dex */
final class CbWebReqTracker {

    /* JADX INFO: renamed from: m */
    private static final String f68953m = Global.f68522a + "CbWebReqTracker";

    /* JADX INFO: renamed from: a */
    DTXAutoAction f68954a;

    /* JADX INFO: renamed from: b */
    Session f68955b;

    /* JADX INFO: renamed from: c */
    boolean f68956c;

    /* JADX INFO: renamed from: d */
    WebReqStateParms f68957d;

    /* JADX INFO: renamed from: e */
    WebReqTag f68958e;

    /* JADX INFO: renamed from: f */
    long f68959f;

    /* JADX INFO: renamed from: g */
    private long f68960g;

    /* JADX INFO: renamed from: h */
    private String f68961h;

    /* JADX INFO: renamed from: i */
    private long f68962i = -1;

    /* JADX INFO: renamed from: j */
    private long f68963j = -1;

    /* JADX INFO: renamed from: k */
    private CustomSegment f68964k;

    /* JADX INFO: renamed from: l */
    private String f68965l;

    /* JADX INFO: renamed from: com.dynatrace.android.callback.CbWebReqTracker$1 */
    /* JADX INFO: loaded from: classes5.dex */
    static /* synthetic */ class C70371 {

        /* JADX INFO: renamed from: a */
        static final /* synthetic */ int[] f68966a;

        static {
            int[] iArr = new int[CbConstants.WrStates.values().length];
            f68966a = iArr;
            try {
                iArr[CbConstants.WrStates.PRE_EXEC.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f68966a[CbConstants.WrStates.POST_EXEC_ERR.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f68966a[CbConstants.WrStates.POST_EXEC_OK.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f68966a[CbConstants.WrStates.POST_EXEC_FINALIZE.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
        }
    }

    CbWebReqTracker(DTXAutoAction dTXAutoAction, Session session) {
        this.f68954a = dTXAutoAction;
        this.f68955b = session;
    }

    /* JADX INFO: renamed from: a */
    void m61523a(WebReqTag webReqTag) {
        this.f68958e = webReqTag;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(String.valueOf(this.f68956c));
        sb.append('&');
        sb.append('&');
        sb.append(String.valueOf(this.f68959f));
        sb.append('&');
        sb.append('&');
        sb.append(String.valueOf(this.f68960g));
        sb.append('&');
        sb.append('&');
        sb.append(String.valueOf(this.f68961h));
        sb.append('&');
        sb.append('&');
        WebReqTag webReqTag = this.f68958e;
        if (webReqTag != null) {
            sb.append(webReqTag.toString());
            sb.append('&');
            sb.append('&');
        } else {
            sb.append("NA");
            sb.append('&');
            sb.append('&');
        }
        DTXAutoAction dTXAutoAction = this.f68954a;
        if (dTXAutoAction != null) {
            sb.append(dTXAutoAction.mo60969e().toString());
            sb.append('&');
            sb.append('&');
        } else {
            sb.append("NA");
            sb.append('&');
            sb.append('&');
        }
        if (this.f68964k != null) {
            sb.append(this.f68965l);
        } else {
            sb.append("NA");
        }
        return sb.toString();
    }
}
