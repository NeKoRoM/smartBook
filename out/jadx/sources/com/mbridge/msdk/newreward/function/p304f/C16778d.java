package com.mbridge.msdk.newreward.function.p304f;

import android.text.TextUtils;
import com.json.C14170v8;
import com.mbridge.msdk.foundation.controller.C16315c;
import com.mbridge.msdk.foundation.same.net.C16418Aa;
import com.mbridge.msdk.foundation.same.net.p266f.C16436e;
import com.mbridge.msdk.foundation.same.net.p266f.C16437f;
import com.mbridge.msdk.foundation.tools.C16489af;
import com.mbridge.msdk.newreward.function.p296c.p298b.C16694h;
import com.mbridge.msdk.p229c.p230a.C16172d;
import com.mbridge.msdk.p244e.C16299b;
import com.mbridge.msdk.playercommon.exoplayer2.C16907C;
import java.net.URLEncoder;
import java.util.Map;

/* JADX INFO: renamed from: com.mbridge.msdk.newreward.function.f.d */
/* JADX INFO: loaded from: classes9.dex */
public final class C16778d extends AbstractC16775a {

    /* JADX INFO: renamed from: a */
    private String f124932a;

    /* JADX INFO: renamed from: b */
    private int f124933b;

    /* JADX INFO: renamed from: c */
    private String f124934c;

    /* JADX INFO: renamed from: d */
    private int f124935d;

    /* JADX INFO: renamed from: a */
    public final void m114177a(int i3) {
        this.f124933b = i3;
    }

    /* JADX INFO: renamed from: a */
    public final void m114178a(String str) {
        this.f124932a = str;
    }

    /* JADX INFO: renamed from: b */
    public final String m114179b() {
        return this.f124932a;
    }

    /* JADX INFO: renamed from: b */
    public final void m114180b(int i3) {
        this.f124935d = i3;
    }

    /* JADX INFO: renamed from: b */
    public final void m114181b(String str) {
        this.f124934c = str;
    }

    /* JADX INFO: renamed from: c */
    public final Map<String, String> m114182c() {
        C16436e c16436e = new C16436e(m114172a());
        if (this.f124935d == C16694h.f124559b && !TextUtils.isEmpty(this.f124932a)) {
            c16436e.m112603a("unit_ids", String.format("[%s]", this.f124932a));
        }
        c16436e.m112603a("vtag", TextUtils.isEmpty(this.f124934c) ? "" : this.f124934c);
        if (C16299b.m111872a()) {
            String strM112560b = C16418Aa.m112560b();
            if (!TextUtils.isEmpty(strM112560b)) {
                c16436e.m112603a("keyword", strM112560b);
            }
        }
        C16172d.m111257a(C16315c.m112030m().m111984c(), c16436e);
        C16437f.m112611d(c16436e);
        C16437f.m112613f(c16436e);
        return c16436e.m112601a();
    }

    /* JADX INFO: renamed from: d */
    public final String m114183d() {
        StringBuilder sb = new StringBuilder();
        try {
            for (Map.Entry<String, String> entry : m114182c().entrySet()) {
                if (sb.length() > 0) {
                    sb.append('&');
                }
                sb.append(URLEncoder.encode(entry.getKey(), C16907C.UTF8_NAME));
                sb.append(C14170v8.i.f104242b);
                sb.append(URLEncoder.encode(entry.getValue(), C16907C.UTF8_NAME));
            }
        } catch (Throwable th) {
            C16489af.m112967b("RewardSettingReqParameters", th.getMessage());
        }
        return sb.toString();
    }
}
