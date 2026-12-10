package com.mbridge.msdk.newreward.function.command.receiver.concretereceiver;

import android.text.TextUtils;
import com.mbridge.apt_anotation.ReceiverAction;
import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.foundation.same.report.p270d.C16456c;
import com.mbridge.msdk.foundation.same.report.p270d.C16457d;
import com.mbridge.msdk.foundation.same.report.p270d.p271a.InterfaceC16454a;
import com.mbridge.msdk.newreward.function.command.C16726b;
import com.mbridge.msdk.newreward.function.command.EnumC16730f;
import com.mbridge.msdk.newreward.function.command.receiver.InterfaceC16737b;
import com.mbridge.msdk.newreward.function.p303e.C16771c;
import com.mbridge.msdk.newreward.p288a.C16673e;
import com.mbridge.msdk.newreward.p292b.C16677b;
import com.mbridge.msdk.videocommon.p342d.C17517a;
import com.mbridge.msdk.videocommon.p342d.C17519c;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
@ReceiverAction(m111215id = "ReportReceiver", type = InterfaceC16737b.class)
public class ReportReceiver implements InterfaceC16737b {

    /* JADX INFO: renamed from: a */
    private C16673e f124732a;

    /* JADX INFO: renamed from: b */
    private C16677b f124733b;

    /* JADX INFO: renamed from: com.mbridge.msdk.newreward.function.command.receiver.concretereceiver.ReportReceiver$1 */
    /* JADX INFO: loaded from: classes11.dex */
    static /* synthetic */ class C167391 {

        /* JADX INFO: renamed from: a */
        static final /* synthetic */ int[] f124734a;

        static {
            int[] iArr = new int[EnumC16730f.values().length];
            f124734a = iArr;
            try {
                iArr[EnumC16730f.REPORT_LOAD_START.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
        }
    }

    public ReportReceiver() {
    }

    public ReportReceiver(Object obj) {
        if (obj instanceof C16673e) {
            this.f124732a = (C16673e) obj;
        }
        if (obj instanceof C16677b) {
            this.f124733b = (C16677b) obj;
        }
    }

    @Override // com.mbridge.msdk.newreward.function.command.receiver.InterfaceC16737b
    /* JADX INFO: renamed from: a */
    public final void mo114062a(Object obj) {
        C16673e c16673e;
        String str = "";
        if (!(obj instanceof C16726b)) {
            if (obj instanceof Map) {
                try {
                    Map map = (Map) obj;
                    if (map.get("adapter_model") instanceof C16673e) {
                        this.f124732a = (C16673e) map.get("adapter_model");
                    }
                    Map<String, String> map2 = map.get("metrics_data") instanceof Map ? (Map) map.get("metrics_data") : null;
                    str = map.get("metrics_report_key") instanceof String ? (String) map.get("metrics_report_key") : "";
                    if (TextUtils.isEmpty(str) || (c16673e = this.f124732a) == null) {
                        return;
                    }
                    c16673e.m113766z().m114151a(this.f124732a, map2, str);
                    return;
                } catch (Exception e3) {
                    if (MBridgeConstans.DEBUG) {
                        e3.printStackTrace();
                        return;
                    }
                    return;
                }
            }
            return;
        }
        C16726b c16726b = (C16726b) obj;
        try {
            Map map3 = c16726b.m113993b() instanceof Map ? (Map) c16726b.m113993b() : null;
            C16673e c16673e2 = this.f124732a;
            if (c16673e2 == null || c16673e2.m113766z() == null) {
                if (this.f124733b != null) {
                    C16771c c16771c = new C16771c();
                    C16677b c16677b = this.f124733b;
                    if (map3 == null) {
                        map3 = new HashMap();
                    }
                    c16771c.m114152a(c16677b, map3, c16726b.m113989a());
                    return;
                }
                return;
            }
            if (C167391.f124734a[c16726b.m113989a().ordinal()] != 1) {
                C16771c c16771cM113766z = this.f124732a.m113766z();
                C16673e c16673e3 = this.f124732a;
                if (map3 == null) {
                    map3 = new HashMap();
                }
                c16771cM113766z.m114150a(c16673e3, map3, c16726b.m113989a());
                return;
            }
            this.f124732a.m113766z();
            C16673e c16673e4 = this.f124732a;
            if (c16673e4 == null) {
                return;
            }
            try {
                if (c16673e4.m113659D() != null && c16673e4.m113659D().m114137b() != null) {
                    str = c16673e4.m113659D().m114137b().m113863a() + "";
                }
                C16456c c16456cM112736a = C16457d.m112733a().m112736a(c16673e4.m113662G(), str);
                if (c16456cM112736a == null) {
                    c16456cM112736a = new C16456c();
                    c16456cM112736a.m112698c(c16673e4.m113662G());
                    c16456cM112736a.m112692b(c16673e4.m113738h());
                    C16457d.m112733a().m112750b().put(c16673e4.m113662G() + str, c16456cM112736a);
                }
                c16456cM112736a.m112702d(c16673e4.m113663H());
                c16456cM112736a.m112706e(c16673e4.m113665J());
                c16456cM112736a.m112716i(c16673e4.m113673R() ? "1" : "0");
                C17517a c17517aM114169a = c16673e4.m113764x().m114169a();
                if (c17517aM114169a != null) {
                    c16456cM112736a.m112714h(c17517aM114169a.m115765b());
                    c16456cM112736a.m112709f(c17517aM114169a.m115768c());
                }
                C17519c c17519cM114171b = c16673e4.m113764x().m114171b();
                if (c17519cM114171b != null) {
                    c16456cM112736a.m112712g(c17519cM114171b.m115844l());
                    c16456cM112736a.m112726n(c17519cM114171b.m115842k());
                }
                c16456cM112736a.m112685a("2000123");
                C16457d.m112733a().m112740a(c16456cM112736a);
                C16457d.m112733a().m112745a(c16456cM112736a.m112696c(), c16456cM112736a, (InterfaceC16454a) null);
            } catch (Exception e4) {
                if (MBridgeConstans.DEBUG) {
                    e4.printStackTrace();
                }
            }
        } catch (Exception e5) {
            if (MBridgeConstans.DEBUG) {
                e5.printStackTrace();
            }
        }
    }
}
