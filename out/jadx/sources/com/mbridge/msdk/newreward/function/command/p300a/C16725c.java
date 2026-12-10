package com.mbridge.msdk.newreward.function.command.p300a;

import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.foundation.p249c.C16308a;
import com.mbridge.msdk.foundation.tools.C16489af;
import com.mbridge.msdk.newreward.function.command.AbstractC16722a;
import com.mbridge.msdk.newreward.function.command.C16726b;
import com.mbridge.msdk.newreward.function.command.C16729e;
import com.mbridge.msdk.newreward.function.command.EnumC16730f;
import com.mbridge.msdk.newreward.function.command.receiver.C16738c;
import com.mbridge.msdk.newreward.function.command.receiver.C16751d;
import com.mbridge.msdk.newreward.function.command.receiver.InterfaceC16737b;
import com.mbridge.msdk.newreward.function.command.receiver.concretereceiver.ReportReceiver;
import com.mbridge.msdk.newreward.function.command.receiver.showreceiver.C16756c;
import com.mbridge.msdk.newreward.function.command.receiver.showreceiver.C16757d;
import com.mbridge.msdk.newreward.function.command.receiver.showreceiver.C16758e;
import com.mbridge.msdk.newreward.function.command.receiver.showreceiver.C16759f;
import com.mbridge.msdk.newreward.function.command.receiver.showreceiver.MoreOfferPreSendTrackingReceiver;
import com.mbridge.msdk.newreward.function.command.receiver.tagreceiver.DoReceiver;
import com.mbridge.msdk.newreward.function.command.receiver.tagreceiver.NewShowReceiver;
import com.mbridge.msdk.newreward.function.command.receiver.tagreceiver.OMSDKReceiver;
import com.mbridge.msdk.newreward.function.command.receiver.tagreceiver.PlayFrequenceReceiver;
import com.mbridge.msdk.newreward.function.command.receiver.tagreceiver.SharePreReceiver;
import com.mbridge.msdk.newreward.function.p304f.C16777c;
import com.mbridge.msdk.newreward.p288a.C16673e;
import com.mbridge.msdk.newreward.p288a.p290b.InterfaceC16657b;
import java.util.Map;

/* JADX INFO: renamed from: com.mbridge.msdk.newreward.function.command.a.c */
/* JADX INFO: loaded from: classes5.dex */
public final class C16725c extends AbstractC16722a {

    /* JADX INFO: renamed from: a */
    private final String f124623a = "ShowCommand";

    /* JADX INFO: renamed from: b */
    private C16738c f124624b = new C16738c();

    /* JADX INFO: renamed from: com.mbridge.msdk.newreward.function.command.a.c$1, reason: invalid class name */
    static /* synthetic */ class AnonymousClass1 {

        /* JADX INFO: renamed from: a */
        static final /* synthetic */ int[] f124625a;

        static {
            int[] iArr = new int[EnumC16730f.values().length];
            f124625a = iArr;
            try {
                iArr[EnumC16730f.TEMP_PLAYER_INIT.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f124625a[EnumC16730f.TEMP_PLAY_START_COUNT_DOWN.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f124625a[EnumC16730f.TEMP_PLAY_PROGRESS_COUNT_DOWN.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f124625a[EnumC16730f.CAMPAIGN_REDIRECT.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f124625a[EnumC16730f.SHOW_ADD_TEMPLE.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f124625a[EnumC16730f.SHOW_LIFE_CYCLE.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f124625a[EnumC16730f.SHOW_OR_PRELOAD_WEB_EC.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                f124625a[EnumC16730f.SHOW_OR_PRELOAD_WEB_TEMPLATE.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                f124625a[EnumC16730f.ADD_SHAKE_VIEW.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                f124625a[EnumC16730f.ADD_BAIT_CLICK.ordinal()] = 10;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                f124625a[EnumC16730f.REQ_MORE_OFFER_CAMPAIGN.ordinal()] = 11;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                f124625a[EnumC16730f.BUILD_MORE_OFFER.ordinal()] = 12;
            } catch (NoSuchFieldError unused12) {
            }
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    @Override // com.mbridge.msdk.newreward.function.command.AbstractC16722a
    /* JADX INFO: renamed from: a */
    public final <T extends C16729e> T mo113985a(C16726b c16726b) {
        Map map;
        T t2 = (T) new C16729e();
        switch (AnonymousClass1.f124625a[c16726b.m113989a().ordinal()]) {
            case 1:
            case 2:
            case 3:
                C16759f c16759f = (C16759f) C16751d.m114091a().m114096c(c16726b.m113989a());
                if (c16759f != null) {
                    try {
                        t2.m114027a(c16759f.m114104a(c16726b.m113993b()));
                    } catch (Exception e3) {
                        e3.printStackTrace();
                    }
                    break;
                }
                return t2;
            case 4:
                C16751d.m114091a().m114092a(EnumC16730f.CAMPAIGN_REDIRECT).mo114062a(c16726b.m113993b());
                return t2;
            case 5:
                C16751d.m114091a().m114092a(EnumC16730f.SHOW_ADD_TEMPLE).mo114062a(c16726b.m113993b());
                return t2;
            case 6:
                C16751d.m114091a().m114092a(EnumC16730f.SHOW_LIFE_CYCLE).mo114062a(c16726b.m113993b());
                return t2;
            case 7:
                C16751d.m114091a().m114092a(EnumC16730f.SHOW_OR_PRELOAD_WEB_EC).mo114062a(c16726b.m113993b());
                return t2;
            case 8:
                try {
                    if ((c16726b.m113993b() instanceof Map) && (map = (Map) c16726b.m113993b()) != null && !map.isEmpty()) {
                        Object obj = map.get(CampaignEx.JSON_KEY_LOCAL_REQUEST_ID);
                        if (obj instanceof String) {
                            C16751d.m114091a().m114093a(EnumC16730f.SHOW_OR_PRELOAD_WEB_TEMPLATE, (String) obj).mo114062a(c16726b.m113993b());
                        }
                    }
                    break;
                } catch (Throwable th) {
                    C16489af.m112967b("ShowCommand", th.getMessage());
                }
                return t2;
            case 9:
            case 10:
                C16756c c16756c = (C16756c) C16751d.m114091a().m114096c(c16726b.m113989a());
                if (c16756c != null) {
                    try {
                        t2.m114027a(c16756c.m114101a(c16726b.m113993b()));
                    } catch (Exception e4) {
                        C16489af.m112967b("ShowCommand", e4.getMessage());
                    }
                    break;
                }
                return t2;
            default:
                return t2;
        }
    }

    @Override // com.mbridge.msdk.newreward.function.command.AbstractC16722a
    /* JADX INFO: renamed from: a */
    public final void mo113986a(C16726b c16726b, InterfaceC16657b interfaceC16657b) {
        C16758e c16758e;
        int i3 = AnonymousClass1.f124625a[c16726b.m113989a().ordinal()];
        if (i3 == 5) {
            C16757d c16757d = (C16757d) C16751d.m114091a().m114095b(c16726b.m113989a());
            if (c16757d != null) {
                c16757d.mo114030a(c16726b, interfaceC16657b);
                return;
            }
            return;
        }
        if (i3 != 11) {
            if (i3 == 12 && (c16758e = (C16758e) C16751d.m114091a().m114095b(c16726b.m113989a())) != null) {
                c16758e.mo114030a(c16726b, interfaceC16657b);
                return;
            }
            return;
        }
        Object objM113993b = c16726b.m113993b();
        if (!(objM113993b instanceof Map)) {
            if (interfaceC16657b != null) {
                interfaceC16657b.reqFailed(C16308a.m111942b(990001, C16308a.m111939a(990001)));
            }
        } else {
            Map map = (Map) objM113993b;
            C16673e c16673e = (C16673e) map.get("adapter_model");
            c16673e.m113660E().m114154a(((Integer) map.get("more_offer_type")).intValue(), c16673e, (CampaignEx) map.get("campaign"), C16777c.m114175a().m114176a(c16726b.m113993b(), c16726b.m113989a()), interfaceC16657b);
        }
    }

    @Override // com.mbridge.msdk.newreward.function.command.AbstractC16722a
    /* JADX INFO: renamed from: a */
    public final void mo113987a(C16726b c16726b, String str) {
        InterfaceC16737b reportReceiver;
        super.mo113987a(c16726b, str);
        if (str == null) {
            throw new IllegalArgumentException("id is null!");
        }
        if ("SharePreReceiver".equals(str)) {
            reportReceiver = new SharePreReceiver();
        } else if ("NewShowReceiver".equals(str)) {
            reportReceiver = new NewShowReceiver();
        } else if ("PlayFrequenceReceiver".equals(str)) {
            reportReceiver = new PlayFrequenceReceiver();
        } else if ("DoReceiver".equals(str)) {
            reportReceiver = new DoReceiver();
        } else if ("OMSDKReceiver".equals(str)) {
            reportReceiver = new OMSDKReceiver();
        } else if ("MoreOfferPreSendTrackingReceiver".equals(str)) {
            reportReceiver = new MoreOfferPreSendTrackingReceiver();
        } else {
            if (!"ReportReceiver".equals(str)) {
                throw new IllegalArgumentException("Unknown id = " + str);
            }
            reportReceiver = new ReportReceiver();
        }
        reportReceiver.mo114062a(c16726b.m113993b());
    }
}
