package com.mbridge.msdk.newreward.function.command.receiver.concretereceiver;

import android.text.TextUtils;
import com.mbridge.msdk.foundation.p249c.C16309b;
import com.mbridge.msdk.foundation.same.report.p270d.C16456c;
import com.mbridge.msdk.foundation.tools.C16489af;
import com.mbridge.msdk.newreward.function.command.C16727c;
import com.mbridge.msdk.newreward.function.command.receiver.InterfaceC16752e;
import com.mbridge.msdk.newreward.function.p293a.C16682b;
import com.mbridge.msdk.newreward.function.p295b.C16684a;
import com.mbridge.msdk.newreward.p288a.C16673e;
import java.util.Map;

/* JADX INFO: renamed from: com.mbridge.msdk.newreward.function.command.receiver.concretereceiver.a */
/* JADX INFO: loaded from: classes11.dex */
public final class C16740a implements InterfaceC16752e {

    /* JADX INFO: renamed from: a */
    private C16684a f124735a;

    /* JADX INFO: renamed from: a */
    public final Object m114063a(Object obj) {
        if (obj == null) {
            return null;
        }
        Map map = (Map) obj;
        C16309b c16309b = map.get("reason") != null ? (C16309b) map.get("reason") : null;
        C16673e c16673e = map.get("adapter_model") != null ? (C16673e) map.get("adapter_model") : null;
        C16727c c16727c = map.get("command_manager") != null ? (C16727c) map.get("command_manager") : null;
        if (c16673e != null && c16727c != null) {
            int iIntValue = map.get("candidate_type") != null ? ((Integer) map.get("candidate_type")).intValue() : 0;
            if (this.f124735a == null) {
                this.f124735a = new C16684a(c16673e.m113663H(), c16673e.m113738h() == 287, c16727c);
            }
            C16456c c16456c = new C16456c();
            c16456c.m112698c(c16673e.m113662G());
            if (iIntValue == 0) {
                String strM113665J = c16673e.m113665J();
                if (TextUtils.isEmpty(strM113665J)) {
                    return null;
                }
                try {
                    C16682b c16682bM113831a = this.f124735a.m113831a(c16456c, c16309b, c16673e, 1);
                    this.f124735a.m113832a(c16456c, strM113665J, c16682bM113831a, null, null, c16673e, 3);
                    return c16682bM113831a;
                } catch (Exception e3) {
                    C16489af.m112967b("CandidateReceiver", "load error" + e3.getMessage());
                    return null;
                }
            }
            if (iIntValue == 1) {
                String strM113665J2 = c16673e.m113665J();
                if (TextUtils.isEmpty(strM113665J2)) {
                    return Boolean.FALSE;
                }
                try {
                    return Boolean.valueOf(this.f124735a.m113833a(strM113665J2));
                } catch (Exception e4) {
                    C16489af.m112967b("CandidateReceiver", "loadCallBack error" + e4.getMessage());
                    return Boolean.FALSE;
                }
            }
            if (iIntValue == 2) {
                String strM113665J3 = c16673e.m113665J();
                if (TextUtils.isEmpty(strM113665J3)) {
                    return null;
                }
                try {
                    C16682b c16682bM113831a2 = this.f124735a.m113831a(c16456c, c16309b, c16673e, 2);
                    C16684a c16684a = this.f124735a;
                    if (c16684a != null) {
                        c16684a.m113832a(c16456c, strM113665J3, c16682bM113831a2, null, null, c16673e, 1);
                    }
                    return c16682bM113831a2;
                } catch (Exception e5) {
                    C16489af.m112967b("CandidateReceiver", "loadCallBack error" + e5.getMessage());
                    return null;
                }
            }
            if (TextUtils.isEmpty(c16673e.m113665J())) {
                return null;
            }
            try {
                return this.f124735a.m113831a(c16456c, c16309b, c16673e, 2);
            } catch (Exception e6) {
                C16489af.m112967b("CandidateReceiver", "load error" + e6.getMessage());
            }
        }
        return null;
    }
}
