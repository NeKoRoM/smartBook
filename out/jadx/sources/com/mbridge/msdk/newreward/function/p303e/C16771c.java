package com.mbridge.msdk.newreward.function.p303e;

import android.text.TextUtils;
import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.foundation.entity.AbstractC16378b;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.foundation.p249c.C16309b;
import com.mbridge.msdk.foundation.same.report.p270d.C16456c;
import com.mbridge.msdk.foundation.same.report.p270d.C16457d;
import com.mbridge.msdk.foundation.same.report.p270d.C16458e;
import com.mbridge.msdk.foundation.same.report.p270d.p271a.InterfaceC16454a;
import com.mbridge.msdk.newreward.function.command.EnumC16730f;
import com.mbridge.msdk.newreward.function.p296c.p297a.C16686b;
import com.mbridge.msdk.newreward.p288a.C16673e;
import com.mbridge.msdk.newreward.p292b.C16677b;
import com.mbridge.msdk.videocommon.p342d.C17517a;
import com.mbridge.msdk.videocommon.p342d.C17519c;
import java.util.List;
import java.util.Map;

/* JADX INFO: renamed from: com.mbridge.msdk.newreward.function.e.c */
/* JADX INFO: loaded from: classes2.dex */
public final class C16771c {

    /* JADX INFO: renamed from: com.mbridge.msdk.newreward.function.e.c$1, reason: invalid class name */
    /* JADX INFO: loaded from: classes5.dex */
    static /* synthetic */ class AnonymousClass1 {

        /* JADX INFO: renamed from: a */
        static final /* synthetic */ int[] f124902a;

        static {
            int[] iArr = new int[EnumC16730f.values().length];
            f124902a = iArr;
            try {
                iArr[EnumC16730f.REPORT_LOAD_V3_START.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f124902a[EnumC16730f.REPORT_LOAD_V3_RES_SUCCESS.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f124902a[EnumC16730f.REPORT_LOAD_V3_RES_FAIL.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f124902a[EnumC16730f.REPORT_V3_RETRY_START.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f124902a[EnumC16730f.REPORT_V3_RETRY_END.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f124902a[EnumC16730f.REPORT_LOAD_V3_CAMPAIGN_SUCCESS.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f124902a[EnumC16730f.REPORT_LOAD_VIDEO_CAMPAIGN_SUCCESS.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                f124902a[EnumC16730f.REPORT_LOAD_FAILED.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                f124902a[EnumC16730f.REPORT_SHOW_START.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                f124902a[EnumC16730f.REPORT_DOWNLOAD_START.ordinal()] = 10;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                f124902a[EnumC16730f.REPORT_DOWNLOAD_END.ordinal()] = 11;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                f124902a[EnumC16730f.METRICS_KEY_M_CANDIDATE_DATE.ordinal()] = 12;
            } catch (NoSuchFieldError unused12) {
            }
            try {
                f124902a[EnumC16730f.METRICS_KEY_M_CANDIDATE_DB.ordinal()] = 13;
            } catch (NoSuchFieldError unused13) {
            }
            try {
                f124902a[EnumC16730f.REPORT_LOAD_CHECK.ordinal()] = 14;
            } catch (NoSuchFieldError unused14) {
            }
            try {
                f124902a[EnumC16730f.REPORT_IS_READY_CHECK.ordinal()] = 15;
            } catch (NoSuchFieldError unused15) {
            }
            try {
                f124902a[EnumC16730f.REPORT_SHOW_FAIL.ordinal()] = 16;
            } catch (NoSuchFieldError unused16) {
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m114150a(C16673e c16673e, Map map, EnumC16730f enumC16730f) {
        Object obj;
        Object obj2;
        C16309b c16309b;
        int iM113863a;
        int iM113871b;
        List<CampaignEx> listM113856E;
        if (c16673e == null) {
            return;
        }
        try {
            String str = (c16673e.m113659D() == null || c16673e.m113659D().m114137b() == null) ? "" : c16673e.m113659D().m114137b().m113863a() + "";
            C16456c c16456cM112736a = C16457d.m112733a().m112736a(c16673e.m113662G(), str);
            if (c16456cM112736a == null) {
                c16456cM112736a = C16457d.m112733a().m112736a(c16673e.m113662G(), "");
                if (c16456cM112736a != null) {
                    C16457d.m112733a().m112750b().put(c16673e.m113662G() + str, c16456cM112736a);
                } else {
                    c16456cM112736a = new C16456c();
                    c16456cM112736a.m112698c(c16673e.m113662G());
                    c16456cM112736a.m112692b(c16673e.m113738h());
                }
            }
            c16456cM112736a.m112702d(c16673e.m113663H());
            c16456cM112736a.m112706e(c16673e.m113665J());
            c16456cM112736a.m112716i(c16673e.m113673R() ? "1" : "0");
            if (c16673e.m113659D() != null) {
                c16456cM112736a.m112694b(c16673e.m113659D().m114133a());
            }
            if (c16673e.m113764x() != null) {
                C17517a c17517aM114169a = c16673e.m113764x().m114169a();
                if (c17517aM114169a != null) {
                    c16456cM112736a.m112714h(c17517aM114169a.m115765b());
                    c16456cM112736a.m112709f(c17517aM114169a.m115768c());
                }
                C17519c c17519cM114171b = c16673e.m113764x().m114171b();
                if (c17519cM114171b != null) {
                    c16456cM112736a.m112712g(c17519cM114171b.m115844l());
                    c16456cM112736a.m112726n(c17519cM114171b.m115842k());
                }
            }
            if (map == null || !map.containsKey("metrics_data")) {
                obj = null;
                obj2 = null;
            } else {
                obj = map.get("metrics_data");
                obj2 = map.get("resource_type");
            }
            int filterCallBackState = 0;
            switch (AnonymousClass1.f124902a[enumC16730f.ordinal()]) {
                case 1:
                    c16456cM112736a.m112685a("2000125");
                    C16458e c16458e = new C16458e();
                    c16458e.m112759a(map);
                    c16456cM112736a.m112686a("2000125", c16458e);
                    break;
                case 2:
                    c16456cM112736a.m112685a("2000126");
                    if (obj instanceof C16686b) {
                        c16456cM112736a.m112694b(((C16686b) obj).m113856E());
                    }
                    if (map != null) {
                        map.remove("metrics_data");
                    }
                    C16458e c16458e2 = new C16458e();
                    c16458e2.m112759a(map);
                    c16456cM112736a.m112686a("2000126", c16458e2);
                    break;
                case 3:
                    c16456cM112736a.m112685a("2000126");
                    C16458e c16458e3 = new C16458e();
                    c16458e3.m112759a(map);
                    c16456cM112736a.m112686a("2000126", c16458e3);
                    break;
                case 4:
                    c16456cM112736a.m112685a("m_v3_req_retry_start");
                    C16458e c16458e4 = new C16458e();
                    c16458e4.m112759a(map);
                    c16456cM112736a.m112686a("m_v3_req_retry_start", c16458e4);
                    break;
                case 5:
                    c16456cM112736a.m112685a("m_v3_req_retry_end");
                    C16458e c16458e5 = new C16458e();
                    c16458e5.m112759a(map);
                    c16456cM112736a.m112686a("m_v3_req_retry_end", c16458e5);
                    break;
                case 6:
                    c16456cM112736a.m112685a("2000127");
                    if (obj instanceof C16686b) {
                        c16456cM112736a.m112694b(((C16686b) obj).m113856E());
                    }
                    if (map != null) {
                        map.remove("metrics_data");
                    }
                    C16458e c16458e6 = new C16458e();
                    c16458e6.m112759a(map);
                    c16456cM112736a.m112686a("2000127", c16458e6);
                    break;
                case 7:
                    c16456cM112736a.m112685a("2000048");
                    if (obj instanceof C16686b) {
                        c16456cM112736a.m112694b(((C16686b) obj).m113856E());
                    }
                    if (map != null) {
                        map.remove("metrics_data");
                    }
                    C16458e c16458e7 = new C16458e();
                    c16458e7.m112759a(map);
                    c16456cM112736a.m112686a("2000048", c16458e7);
                    break;
                case 8:
                    c16456cM112736a.m112685a("2000047");
                    if (map != null) {
                        map.remove("metrics_data");
                    }
                    C16458e c16458e8 = new C16458e();
                    c16458e8.m112759a(map);
                    c16456cM112736a.m112686a("2000047", c16458e8);
                    if ((obj instanceof C16309b) && (c16309b = (C16309b) obj) != null) {
                        c16456cM112736a.m112683a(c16309b);
                    }
                    break;
                case 9:
                    C16458e c16458e9 = new C16458e();
                    if (c16673e.m113659D() == null || c16673e.m113659D().m114137b() == null) {
                        iM113863a = 0;
                        iM113871b = 0;
                    } else {
                        C16686b c16686bM114137b = c16673e.m113659D().m114137b();
                        iM113863a = c16686bM114137b.m113863a();
                        iM113871b = c16686bM114137b.m113871b();
                        if (c16686bM114137b.m113856E() != null && !c16686bM114137b.m113856E().isEmpty()) {
                            filterCallBackState = c16686bM114137b.m113856E().get(0).getFilterCallBackState();
                        }
                    }
                    c16458e9.m112758a("m_load_check", Integer.valueOf(c16673e.m113725d() ? 1 : 0));
                    c16458e9.m112758a(CampaignEx.KEY_SECOND_REQUEST_CALLBACK_STATE, Integer.valueOf(filterCallBackState));
                    c16458e9.m112758a(AbstractC16378b.JSON_KEY_SECOND_REQUEST_INDEX, Integer.valueOf(iM113863a));
                    c16458e9.m112758a(AbstractC16378b.JSON_KEY_SECOND_SHOW_INDEX, Integer.valueOf(iM113871b));
                    c16456cM112736a.m112686a("2000128", c16458e9);
                    c16456cM112736a.m112685a("2000128");
                    break;
                case 10:
                    c16456cM112736a.m112685a("m_download_start");
                    C16458e c16458e10 = new C16458e();
                    c16458e10.m112759a(map);
                    if (map != null && (obj2 instanceof Integer)) {
                        filterCallBackState = ((Integer) obj2).intValue();
                    }
                    c16456cM112736a.m112687a("m_download_start", c16458e10, filterCallBackState);
                    c16456cM112736a.m112682a(filterCallBackState);
                    break;
                case 11:
                    c16456cM112736a.m112685a("m_download_end");
                    C16458e c16458e11 = new C16458e();
                    c16458e11.m112759a(map);
                    if (map != null && (obj2 instanceof Integer)) {
                        filterCallBackState = ((Integer) obj2).intValue();
                    }
                    c16456cM112736a.m112687a("m_download_end", c16458e11, filterCallBackState);
                    c16456cM112736a.m112682a(filterCallBackState);
                    break;
                case 12:
                    c16456cM112736a.m112685a("m_candidate_data");
                    c16456cM112736a.m112686a("m_candidate_data", (C16458e) (map != null ? map.get("metrics_data") : new C16458e()));
                    break;
                case 13:
                    c16456cM112736a.m112685a("m_candidate_db");
                    c16456cM112736a.m112686a("m_candidate_db", (C16458e) (map != null ? map.get("metrics_data") : new C16458e()));
                    break;
                case 14:
                    c16456cM112736a.m112685a("m_load_check");
                    C16686b c16686b = (map == null || !map.containsKey("campaign")) ? null : (C16686b) map.remove("campaign");
                    if (c16686b != null && (listM113856E = c16686b.m113856E()) != null) {
                        c16456cM112736a.m112694b(listM113856E);
                    }
                    C16458e c16458e12 = new C16458e();
                    if (map != null) {
                        c16458e12.m112759a(map);
                    }
                    c16456cM112736a.m112686a("m_load_check", c16458e12);
                    break;
                case 15:
                    c16456cM112736a.m112685a("m_offer_ready");
                    C16458e c16458e13 = new C16458e();
                    if (map != null) {
                        c16458e13.m112759a(map);
                    }
                    c16456cM112736a.m112686a("m_offer_ready", c16458e13);
                    break;
            }
            C16457d.m112733a().m112740a(c16456cM112736a);
            C16457d.m112733a().m112745a(c16456cM112736a.m112696c(), c16456cM112736a, (InterfaceC16454a) null);
        } catch (Exception e3) {
            if (MBridgeConstans.DEBUG) {
                e3.printStackTrace();
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m114151a(C16673e c16673e, Map<String, String> map, String str) {
        int filterCallBackState;
        int iM113871b;
        C16686b c16686bM114137b;
        try {
            String str2 = "";
            if (c16673e.m113659D() != null && c16673e.m113659D().m114137b() != null) {
                str2 = c16673e.m113659D().m114137b().m113863a() + "";
            }
            C16456c c16456cM112736a = C16457d.m112733a().m112736a(c16673e.m113662G(), str2);
            if (c16456cM112736a == null) {
                c16456cM112736a = new C16456c();
                c16456cM112736a.m112698c(c16673e.m113662G());
                c16456cM112736a.m112692b(c16673e.m113738h());
            }
            c16456cM112736a.m112702d(c16673e.m113663H());
            c16456cM112736a.m112706e(c16673e.m113665J());
            c16456cM112736a.m112716i(c16673e.m113673R() ? "1" : "0");
            if (c16673e.m113659D() != null) {
                c16456cM112736a.m112694b(c16673e.m113659D().m114133a());
            }
            if (c16673e.m113764x() != null) {
                C17517a c17517aM114169a = c16673e.m113764x().m114169a();
                if (c17517aM114169a != null) {
                    c16456cM112736a.m112714h(c17517aM114169a.m115765b());
                    c16456cM112736a.m112709f(c17517aM114169a.m115768c());
                }
                C17519c c17519cM114171b = c16673e.m113764x().m114171b();
                if (c17519cM114171b != null) {
                    c16456cM112736a.m112712g(c17519cM114171b.m115844l());
                    c16456cM112736a.m112726n(c17519cM114171b.m115842k());
                }
            }
            c16456cM112736a.m112685a(str);
            C16458e c16458e = new C16458e();
            if (!TextUtils.isEmpty(str) && str.equals("2000130")) {
                int i3 = 0;
                if (c16673e.m113659D() == null || c16673e.m113659D().m114137b() == null || (c16686bM114137b = c16673e.m113659D().m114137b()) == null) {
                    filterCallBackState = 0;
                    iM113871b = 0;
                } else {
                    int iM113863a = c16686bM114137b.m113863a();
                    iM113871b = c16686bM114137b.m113871b();
                    if (c16686bM114137b.m113856E() == null || c16686bM114137b.m113856E().isEmpty()) {
                        i3 = iM113863a;
                        filterCallBackState = 0;
                    } else {
                        filterCallBackState = c16686bM114137b.m113856E().get(0).getFilterCallBackState();
                        i3 = iM113863a;
                    }
                }
                c16458e.m112758a(AbstractC16378b.JSON_KEY_SECOND_REQUEST_INDEX, Integer.valueOf(i3));
                c16458e.m112758a(AbstractC16378b.JSON_KEY_SECOND_SHOW_INDEX, Integer.valueOf(iM113871b));
                c16458e.m112758a(CampaignEx.KEY_SECOND_REQUEST_CALLBACK_STATE, Integer.valueOf(filterCallBackState));
            }
            c16458e.m112759a(map);
            c16456cM112736a.m112686a(str, c16458e);
            C16457d.m112733a().m112740a(c16456cM112736a);
            C16457d.m112733a().m112745a(c16456cM112736a.m112696c(), c16456cM112736a, (InterfaceC16454a) null);
        } catch (Exception e3) {
            if (MBridgeConstans.DEBUG) {
                e3.printStackTrace();
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m114152a(C16677b c16677b, Map map, EnumC16730f enumC16730f) {
        if (c16677b == null) {
            return;
        }
        try {
            C16456c c16456c = new C16456c();
            c16456c.m112698c(c16677b.m113776b());
            c16456c.m112692b(c16677b.m113779e());
            c16456c.m112702d(c16677b.m113777c());
            c16456c.m112716i(c16677b.m113780f() ? "1" : "0");
            if (c16677b.m113781g() != null) {
                C17517a c17517aM114169a = c16677b.m113781g().m114169a();
                if (c17517aM114169a != null) {
                    c16456c.m112714h(c17517aM114169a.m115765b());
                    c16456c.m112709f(c17517aM114169a.m115768c());
                }
                C17519c c17519cM114171b = c16677b.m113781g().m114171b();
                if (c17519cM114171b != null) {
                    c16456c.m112712g(c17519cM114171b.m115844l());
                    c16456c.m112726n(c17519cM114171b.m115842k());
                }
            }
            int i3 = AnonymousClass1.f124902a[enumC16730f.ordinal()];
            if (i3 == 9) {
                c16456c.m112685a("2000128");
            } else if (i3 == 15) {
                c16456c.m112685a("m_offer_ready");
                C16458e c16458e = new C16458e();
                if (map != null) {
                    c16458e.m112759a(map);
                }
                c16456c.m112686a("m_offer_ready", c16458e);
            } else if (i3 == 16) {
                c16456c.m112685a("2000131");
                C16458e c16458e2 = new C16458e();
                c16458e2.m112759a(map);
                c16456c.m112686a("2000131", c16458e2);
            }
            C16457d.m112733a().m112740a(c16456c);
            C16457d.m112733a().m112745a(c16456c.m112696c(), c16456c, (InterfaceC16454a) null);
        } catch (Exception e3) {
            if (MBridgeConstans.DEBUG) {
                e3.printStackTrace();
            }
        }
    }
}
