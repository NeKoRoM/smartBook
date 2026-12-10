package com.mbridge.msdk.newreward.function.command.p300a;

import android.text.TextUtils;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.newreward.function.command.AbstractC16722a;
import com.mbridge.msdk.newreward.function.command.C16726b;
import com.mbridge.msdk.newreward.function.command.C16729e;
import com.mbridge.msdk.newreward.function.command.EnumC16730f;
import com.mbridge.msdk.newreward.function.command.receiver.C16751d;
import com.mbridge.msdk.newreward.function.command.receiver.concretereceiver.C16740a;
import com.mbridge.msdk.newreward.function.command.receiver.concretereceiver.C16741b;
import com.mbridge.msdk.newreward.function.command.receiver.concretereceiver.C16742c;
import com.mbridge.msdk.newreward.function.command.receiver.concretereceiver.C16743d;
import com.mbridge.msdk.newreward.function.command.receiver.concretereceiver.C16745f;
import com.mbridge.msdk.newreward.function.command.receiver.concretereceiver.C16747h;
import com.mbridge.msdk.newreward.function.command.receiver.concretereceiver.C16750k;
import com.mbridge.msdk.newreward.function.common.MBridgeError;
import com.mbridge.msdk.newreward.function.p296c.p297a.C16686b;
import com.mbridge.msdk.newreward.function.p303e.C16769a;
import com.mbridge.msdk.newreward.function.p303e.C16774f;
import com.mbridge.msdk.newreward.function.p304f.C16777c;
import com.mbridge.msdk.newreward.p288a.C16673e;
import com.mbridge.msdk.newreward.p288a.p290b.InterfaceC16657b;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: renamed from: com.mbridge.msdk.newreward.function.command.a.a */
/* JADX INFO: loaded from: classes8.dex */
public final class C16723a extends AbstractC16722a {

    /* JADX INFO: renamed from: a */
    private Map<String, Object> f124620a = new HashMap();

    /* JADX INFO: renamed from: com.mbridge.msdk.newreward.function.command.a.a$1, reason: invalid class name */
    static /* synthetic */ class AnonymousClass1 {

        /* JADX INFO: renamed from: a */
        static final /* synthetic */ int[] f124621a;

        static {
            int[] iArr = new int[EnumC16730f.values().length];
            f124621a = iArr;
            try {
                iArr[EnumC16730f.CHECK_IS_READY.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f124621a[EnumC16730f.CHECK_CAMPAIGN.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f124621a[EnumC16730f.CHECK_CAMPAIGN_EXCLUDE_INS.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f124621a[EnumC16730f.HANDLER_ALREADY_INSTALL_CAMPAIGN.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f124621a[EnumC16730f.CREATE_OFFSET.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f124621a[EnumC16730f.CREATE_DAILY.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f124621a[EnumC16730f.CREATE_BIDS.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                f124621a[EnumC16730f.SHOW.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                f124621a[EnumC16730f.CHECK_IS_REQUEST_CONTROL.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                f124621a[EnumC16730f.UPDATE_CAM_TOKEN_RULE.ordinal()] = 10;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                f124621a[EnumC16730f.START_LOAD_CHECK.ordinal()] = 11;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                f124621a[EnumC16730f.CANDIDATE_LOAD_ACTION.ordinal()] = 12;
            } catch (NoSuchFieldError unused12) {
            }
            try {
                f124621a[EnumC16730f.REQ_SETTING.ordinal()] = 13;
            } catch (NoSuchFieldError unused13) {
            }
            try {
                f124621a[EnumC16730f.REQ_CAMPAIGN.ordinal()] = 14;
            } catch (NoSuchFieldError unused14) {
            }
            try {
                f124621a[EnumC16730f.REQ_DOWN_CAMPAIGN.ordinal()] = 15;
            } catch (NoSuchFieldError unused15) {
            }
            try {
                f124621a[EnumC16730f.RESTORE_DB.ordinal()] = 16;
            } catch (NoSuchFieldError unused16) {
            }
            try {
                f124621a[EnumC16730f.SMART_LOAD.ordinal()] = 17;
            } catch (NoSuchFieldError unused17) {
            }
            try {
                f124621a[EnumC16730f.NORMAL_LOAD.ordinal()] = 18;
            } catch (NoSuchFieldError unused18) {
            }
            try {
                f124621a[EnumC16730f.PRE_HANDLE_LOAD.ordinal()] = 19;
            } catch (NoSuchFieldError unused19) {
            }
            try {
                f124621a[EnumC16730f.UNIT_INIT.ordinal()] = 20;
            } catch (NoSuchFieldError unused20) {
            }
        }
    }

    /* JADX INFO: renamed from: a */
    private void m113988a(C16726b c16726b, C16729e c16729e, String str) {
        if (c16726b == null) {
            return;
        }
        C16741b c16741b = new C16741b();
        Map map = (Map) c16726b.m113993b();
        if (map == null) {
            map = new HashMap();
        }
        map.put("obj_map", this.f124620a);
        map.put("result", c16729e);
        map.put("type", str);
        c16741b.mo114062a(map);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    @Override // com.mbridge.msdk.newreward.function.command.AbstractC16722a
    /* JADX INFO: renamed from: a */
    public final C16729e mo113985a(C16726b c16726b) {
        List<CampaignEx> listM114133a;
        C16769a c16769aM113659D;
        C16729e c16729e = new C16729e();
        switch (AnonymousClass1.f124621a[c16726b.m113989a().ordinal()]) {
            case 1:
                c16729e.m114028a(((C16673e) c16726b.m113993b()).m113659D().m114139c());
                return c16729e;
            case 2:
                Map map = (Map) c16726b.m113993b();
                try {
                    ((C16673e) map.get("adapter_model")).m113659D().m114136a((C16686b) map.get("campaign"), false);
                    c16729e.m114028a(true);
                    break;
                } catch (MBridgeError e3) {
                    c16729e.m114028a(false);
                    c16729e.m114027a(e3);
                }
                return c16729e;
            case 3:
                Map map2 = (Map) c16726b.m113993b();
                try {
                    ((C16673e) map2.get("adapter_model")).m113659D().m114136a((C16686b) map2.get("campaign"), true);
                    c16729e.m114028a(true);
                    break;
                } catch (MBridgeError e4) {
                    c16729e.m114028a(false);
                    c16729e.m114027a(e4);
                }
                return c16729e;
            case 4:
                Map map3 = (Map) c16726b.m113993b();
                ((C16673e) map3.get("adapter_model")).m113659D().m114138b((C16686b) map3.get("campaign"));
                return c16729e;
            case 5:
                m113988a(c16726b, c16729e, "offset");
                return c16729e;
            case 6:
                m113988a(c16726b, c16729e, "daily");
                return c16729e;
            case 7:
                m113988a(c16726b, c16729e, "bridge_ids");
                return c16729e;
            case 8:
                new C16747h().mo114062a(c16726b);
                return c16729e;
            case 9:
                C16745f c16745f = (C16745f) C16751d.m114091a().m114096c(EnumC16730f.CHECK_IS_REQUEST_CONTROL);
                if (c16745f != null) {
                    try {
                        c16729e.m114027a(c16745f.m114079a(c16726b.m113993b()));
                    } catch (Exception e5) {
                        e5.printStackTrace();
                    }
                    break;
                }
                return c16729e;
            case 10:
                if (((C16750k) C16751d.m114091a().m114096c(EnumC16730f.UPDATE_CAM_TOKEN_RULE)) != null) {
                    try {
                        Object objM113993b = c16726b.m113993b();
                        Object obj = null;
                        Map map4 = objM113993b instanceof Map ? (Map) objM113993b : null;
                        if (map4 != null) {
                            C16673e c16673e = (C16673e) map4.get("adapter_model");
                            C16769a c16769aM113659D2 = ((C16673e) map4.get("queue_first_adapter_model")).m113659D();
                            if (c16769aM113659D2 != null && (listM114133a = c16769aM113659D2.m114133a()) != null && listM114133a.size() != 0) {
                                String encryptPrice = listM114133a.get(0).getEncryptPrice();
                                if (!TextUtils.isEmpty(encryptPrice) && (c16769aM113659D = c16673e.m113659D()) != null && c16769aM113659D.m114133a() != null && c16769aM113659D.m114133a().size() != 0) {
                                    List<CampaignEx> listM114133a2 = c16673e.m113659D().m114133a();
                                    HashMap map5 = new HashMap();
                                    map5.put("encrypt_p=", "encrypt_p=" + encryptPrice);
                                    map5.put("irlfa=", "irlfa=1");
                                    for (CampaignEx campaignEx : listM114133a2) {
                                        for (Map.Entry entry : map5.entrySet()) {
                                            String str = (String) entry.getKey();
                                            String str2 = (String) entry.getValue();
                                            if (campaignEx != null) {
                                                campaignEx.setImpressionURL(campaignEx.getImpressionURL().replaceAll(str, str2));
                                                campaignEx.setOnlyImpressionURL(campaignEx.getOnlyImpressionURL().replaceAll(str, str2));
                                            }
                                        }
                                    }
                                    obj = map4;
                                }
                            }
                        }
                        c16729e.m114027a(obj);
                    } catch (Exception e6) {
                        e6.printStackTrace();
                    }
                    break;
                }
                return c16729e;
            case 11:
                ((C16742c) C16751d.m114091a().m114096c(EnumC16730f.START_LOAD_CHECK)).m114065a(c16726b.m113993b());
                return c16729e;
            case 12:
                c16729e.m114027a(((C16740a) C16751d.m114091a().m114096c(EnumC16730f.CANDIDATE_LOAD_ACTION)).m114063a(c16726b.m113993b()));
                return c16729e;
            default:
                return c16729e;
        }
    }

    @Override // com.mbridge.msdk.newreward.function.command.AbstractC16722a
    /* JADX INFO: renamed from: a */
    public final void mo113986a(C16726b c16726b, InterfaceC16657b interfaceC16657b) {
        C16673e c16673e = c16726b.m113993b() instanceof C16673e ? (C16673e) c16726b.m113993b() : null;
        switch (AnonymousClass1.f124621a[c16726b.m113989a().ordinal()]) {
            case 13:
                if (c16673e != null) {
                    c16673e.m113764x().m114170a(C16777c.m114175a().m114176a(c16726b, c16726b.m113989a()), interfaceC16657b);
                } else {
                    new C16774f().m114170a(C16777c.m114175a().m114176a(c16726b, c16726b.m113989a()), interfaceC16657b);
                }
                break;
            case 14:
                C16673e c16673e2 = (C16673e) ((Map) c16726b.m113993b()).get("adapter_model");
                c16673e2.m113659D().m114134a(c16673e2, C16777c.m114175a().m114176a(c16726b.m113993b(), c16726b.m113989a()), interfaceC16657b);
                break;
            case 15:
                Map<? extends String, ? extends Object> map = (Map) c16726b.m113993b();
                C16673e c16673e3 = (C16673e) map.get("adapter_model");
                C16686b c16686b = (C16686b) map.get("campaign");
                c16686b.m113859H().putAll(map);
                c16673e3.m113661F().m114159a(c16686b, interfaceC16657b);
                break;
            case 16:
                C16751d.m114091a().m114095b(EnumC16730f.RESTORE_DB).mo114030a(c16726b, interfaceC16657b);
                break;
            case 17:
                c16726b.m113993b();
                C16751d.m114091a().m114095b(EnumC16730f.SMART_LOAD).mo114030a(c16726b, interfaceC16657b);
                break;
            case 18:
                C16743d c16743d = (C16743d) C16751d.m114091a().m114095b(EnumC16730f.NORMAL_LOAD);
                c16743d.m114077a(this);
                c16743d.mo114030a(c16726b, interfaceC16657b);
                break;
            case 19:
                C16751d.m114091a().m114095b(EnumC16730f.PRE_HANDLE_LOAD).mo114030a(c16726b, interfaceC16657b);
                break;
            case 20:
                C16751d.m114091a().m114095b(EnumC16730f.UNIT_INIT).mo114030a(c16726b, interfaceC16657b);
                break;
        }
    }
}
