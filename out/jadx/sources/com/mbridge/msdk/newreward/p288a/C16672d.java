package com.mbridge.msdk.newreward.p288a;

import android.os.SystemClock;
import android.text.TextUtils;
import androidx.annotation.Nullable;
import androidx.core.app.NotificationCompat;
import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.foundation.controller.C16315c;
import com.mbridge.msdk.foundation.entity.AbstractC16378b;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.foundation.p249c.C16308a;
import com.mbridge.msdk.foundation.p249c.C16309b;
import com.mbridge.msdk.foundation.same.report.p270d.C16457d;
import com.mbridge.msdk.foundation.same.report.p270d.C16458e;
import com.mbridge.msdk.foundation.tools.C16489af;
import com.mbridge.msdk.foundation.tools.C16491ah;
import com.mbridge.msdk.foundation.tools.C16494ak;
import com.mbridge.msdk.newout.RewardVideoListener;
import com.mbridge.msdk.newreward.function.command.C16727c;
import com.mbridge.msdk.newreward.function.command.C16728d;
import com.mbridge.msdk.newreward.function.command.EnumC16730f;
import com.mbridge.msdk.newreward.function.common.MBridgeCommon;
import com.mbridge.msdk.newreward.function.common.MBridgeDailyPlayModel;
import com.mbridge.msdk.newreward.function.common.MBridgeGlobalCommon;
import com.mbridge.msdk.newreward.function.common.MBridgeSharedPreferenceModel;
import com.mbridge.msdk.newreward.function.p293a.C16682b;
import com.mbridge.msdk.newreward.function.p296c.p297a.C16686b;
import com.mbridge.msdk.newreward.function.p302d.C16768c;
import com.mbridge.msdk.newreward.function.p303e.C16769a;
import com.mbridge.msdk.newreward.function.p303e.C16774f;
import com.mbridge.msdk.newreward.function.p305g.C16780a;
import com.mbridge.msdk.newreward.function.p305g.C16782c;
import com.mbridge.msdk.newreward.function.p306h.C16787c;
import com.mbridge.msdk.newreward.function.p306h.C16788d;
import com.mbridge.msdk.newreward.p288a.p290b.InterfaceC16657b;
import com.mbridge.msdk.newreward.p292b.C16677b;
import com.mbridge.msdk.out.MBridgeIds;
import java.util.ArrayList;
import java.util.Deque;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentLinkedDeque;

/* JADX INFO: renamed from: com.mbridge.msdk.newreward.a.d */
/* JADX INFO: loaded from: classes14.dex */
public final class C16672d implements InterfaceC16670c {

    /* JADX INFO: renamed from: a */
    private Deque<C16673e> f124355a;

    /* JADX INFO: renamed from: c */
    private RewardVideoListener f124357c;

    /* JADX INFO: renamed from: d */
    private C16774f f124358d;

    /* JADX INFO: renamed from: e */
    private C16727c f124359e;

    /* JADX INFO: renamed from: f */
    private MBridgeIds f124360f;

    /* JADX INFO: renamed from: g */
    private Map f124361g;

    /* JADX INFO: renamed from: h */
    private C16677b f124362h;

    /* JADX INFO: renamed from: k */
    private C16782c f124365k;

    /* JADX INFO: renamed from: b */
    private final Object f124356b = new Object();

    /* JADX INFO: renamed from: i */
    private int f124363i = 1;

    /* JADX INFO: renamed from: j */
    private int f124364j = 1;

    public C16672d() {
        if (this.f124355a == null) {
            this.f124355a = new ConcurrentLinkedDeque();
        }
    }

    /* JADX INFO: renamed from: a */
    private int m113639a(int i3) {
        int i4 = 0;
        if (this.f124355a.size() == 0) {
            return 0;
        }
        for (C16673e c16673e : this.f124355a) {
            if (i3 != 1) {
                if (i3 == 2 && c16673e.m113659D().m114139c()) {
                    i4++;
                }
            } else if (c16673e.m113765y() == 1) {
                i4++;
            }
        }
        return i4;
    }

    /* JADX INFO: renamed from: a */
    private void m113643a(C16673e c16673e, C16309b c16309b) {
        int filterCallBackState;
        int iM113863a;
        int iM113871b;
        c16673e.m113718c(2);
        c16673e.m113739h(true);
        if (c16673e.m113659D() == null || c16673e.m113659D().m114137b() == null) {
            filterCallBackState = 0;
            iM113863a = 0;
            iM113871b = 0;
        } else {
            C16686b c16686bM114137b = c16673e.m113659D().m114137b();
            iM113863a = c16686bM114137b.m113863a();
            iM113871b = c16686bM114137b.m113871b();
            filterCallBackState = (c16686bM114137b.m113856E() == null || c16686bM114137b.m113856E().isEmpty()) ? 0 : c16686bM114137b.m113856E().get(0).getFilterCallBackState();
        }
        C16727c c16727c = this.f124359e;
        c16727c.m114000a(c16673e, EnumC16730f.REPORT_LOAD_FAILED, c16727c.m113995a("metrics_data", c16309b, AbstractC16378b.JSON_KEY_SECOND_REQUEST_INDEX, Integer.valueOf(iM113863a), AbstractC16378b.JSON_KEY_SECOND_SHOW_INDEX, Integer.valueOf(iM113871b), CampaignEx.KEY_SECOND_REQUEST_CALLBACK_STATE, Integer.valueOf(filterCallBackState)));
    }

    /* JADX INFO: renamed from: a */
    private void m113644a(C16673e c16673e, EnumC16730f enumC16730f) {
        int iM113871b;
        int iM113863a;
        if (c16673e == null) {
            return;
        }
        List<CampaignEx> listM114133a = c16673e.m113659D() != null ? c16673e.m113659D().m114133a() : null;
        try {
            if (c16673e.m113659D() == null || c16673e.m113659D().m114137b() == null) {
                iM113871b = 0;
                iM113863a = 0;
            } else {
                C16686b c16686bM114137b = c16673e.m113659D().m114137b();
                iM113863a = c16686bM114137b.m113863a();
                iM113871b = c16686bM114137b.m113871b();
            }
            int filterCallBackState = (listM114133a == null || listM114133a.isEmpty()) ? 0 : listM114133a.get(0).getFilterCallBackState();
            C16727c c16727c = this.f124359e;
            c16727c.m114000a(c16673e, enumC16730f, c16727c.m113995a("metrics_data", listM114133a, "auto_load", Integer.valueOf(c16673e.m113664I() ? 2 : 1), "cache", 1, AbstractC16378b.JSON_KEY_SECOND_REQUEST_INDEX, Integer.valueOf(iM113863a), AbstractC16378b.JSON_KEY_SECOND_SHOW_INDEX, Integer.valueOf(iM113871b), CampaignEx.KEY_SECOND_REQUEST_CALLBACK_STATE, Integer.valueOf(filterCallBackState)));
        } catch (Exception e3) {
            if (MBridgeConstans.DEBUG) {
                e3.printStackTrace();
            }
        }
    }

    /* JADX INFO: renamed from: a */
    private void m113645a(C16673e c16673e, String str) {
        int iM113863a;
        int iM113871b;
        if (c16673e == null) {
            return;
        }
        try {
            int filterCallBackState = 0;
            CampaignEx campaignEx = (c16673e.m113659D() == null || c16673e.m113659D().m114133a() == null || c16673e.m113659D().m114133a().isEmpty()) ? null : c16673e.m113659D().m114133a().get(0);
            if (campaignEx == null) {
                m113646a(str);
                return;
            }
            C16458e c16458e = new C16458e();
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
            c16458e.m112758a(CampaignEx.KEY_SECOND_REQUEST_CALLBACK_STATE, Integer.valueOf(filterCallBackState));
            c16458e.m112758a(AbstractC16378b.JSON_KEY_SECOND_REQUEST_INDEX, Integer.valueOf(iM113863a));
            c16458e.m112758a(AbstractC16378b.JSON_KEY_SECOND_SHOW_INDEX, Integer.valueOf(iM113871b));
            c16458e.m112758a("reason", str);
            C16457d.m112733a().m112742a("2000131", campaignEx, c16458e);
        } catch (Exception e3) {
            if (MBridgeConstans.DEBUG) {
                e3.printStackTrace();
            }
        }
    }

    /* JADX INFO: renamed from: a */
    private void m113646a(String str) {
        try {
            C16677b c16677b = this.f124362h;
            if (c16677b == null) {
                return;
            }
            C16727c c16727c = this.f124359e;
            c16727c.m114000a(c16677b, EnumC16730f.REPORT_SHOW_FAIL, c16727c.m113995a("reason", str));
        } catch (Exception e3) {
            if (MBridgeConstans.DEBUG) {
                e3.printStackTrace();
            }
        }
    }

    /* JADX INFO: renamed from: a */
    private void m113647a(boolean z2, Object obj, C16686b c16686b) {
        if (this.f124359e == null || obj == null) {
            return;
        }
        try {
            String strValueOf = z2 ? String.valueOf(1) : String.valueOf(2);
            String isReadyNotReadyReasonType = MBridgeGlobalCommon.getIsReadyNotReadyReasonType(c16686b);
            if (z2) {
                C16727c c16727c = this.f124359e;
                c16727c.m114000a(obj, EnumC16730f.REPORT_IS_READY_CHECK, c16727c.m113995a("result", strValueOf));
            } else {
                C16727c c16727c2 = this.f124359e;
                c16727c2.m114000a(obj, EnumC16730f.REPORT_IS_READY_CHECK, c16727c2.m113995a("result", strValueOf, "type", isReadyNotReadyReasonType));
            }
        } catch (Throwable th) {
            C16489af.m112964a("reportReadyCheck", th.getMessage());
        }
    }

    /* JADX INFO: renamed from: b */
    private void m113649b(C16673e c16673e) {
        try {
            List<String> listM114127e = C16768c.m114128a().m114130b().m114127e(c16673e.m113738h(), c16673e.m113658C(), c16673e.m113663H());
            if (listM114127e == null || listM114127e.size() <= 0) {
                return;
            }
            String str = "";
            if (c16673e.m113659D() != null && c16673e.m113659D().m114137b() != null) {
                str = c16673e.m113659D().m114137b().m113863a() + "";
            }
            Iterator<String> it = listM114127e.iterator();
            while (it.hasNext()) {
                C16457d.m112733a().m112753b(it.next(), str);
            }
        } catch (Exception e3) {
            if (MBridgeConstans.DEBUG) {
                e3.printStackTrace();
            }
        }
    }

    /* JADX INFO: renamed from: c */
    private void m113651c() {
        try {
            C16677b c16677b = this.f124362h;
            if (c16677b != null) {
                if (c16677b.m113772a() != null) {
                    this.f124359e.m114000a(this.f124362h.m113772a(), EnumC16730f.REPORT_SHOW_START, (Object) null);
                } else {
                    this.f124359e.m114000a(this.f124362h, EnumC16730f.REPORT_SHOW_START, (Object) null);
                }
            }
        } catch (Exception e3) {
            if (MBridgeConstans.DEBUG) {
                e3.printStackTrace();
            }
        }
    }

    /* JADX INFO: renamed from: c */
    private void m113652c(C16673e c16673e) {
        C16673e next;
        if (c16673e == null || TextUtils.isEmpty(c16673e.m113744k())) {
            return;
        }
        try {
            Deque<C16673e> deque = this.f124355a;
            if (deque == null) {
                next = null;
                break;
            }
            Iterator<C16673e> it = deque.iterator();
            while (true) {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
                if (next != null && next.m113743j() && (next.m113659D() == null || !next.m113659D().m114139c())) {
                    if (c16673e.m113744k().equals(next.m113662G())) {
                        break;
                    }
                }
            }
            if (next != null) {
                C16727c c16727c = this.f124359e;
                c16727c.m114006c(c16727c.m113995a("adapter_model", c16673e, "queue_first_adapter_model", next), EnumC16730f.UPDATE_CAM_TOKEN_RULE);
            }
        } catch (Exception e3) {
            if (MBridgeConstans.DEBUG) {
                e3.printStackTrace();
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:14:0x002b  */
    /* JADX INFO: renamed from: d */
    private boolean m113653d(C16673e c16673e) {
        long jM113734g;
        C16673e c16673ePeek;
        boolean z2 = true;
        try {
            Deque<C16673e> deque = this.f124355a;
            if (deque == null || (c16673ePeek = deque.peek()) == null) {
                jM113734g = 0;
            } else {
                String strM113740i = c16673ePeek.m113740i();
                if (TextUtils.isEmpty(strM113740i) || !strM113740i.equals("-1")) {
                    jM113734g = 0;
                } else {
                    jM113734g = c16673ePeek.m113734g();
                }
            }
            C16727c c16727c = this.f124359e;
            Map map = (Map) c16727c.m114003b(c16727c.m113995a("adapter_model", c16673e, "last_response_empty_time", Long.valueOf(jM113734g)), EnumC16730f.CHECK_IS_REQUEST_CONTROL);
            if (map == null || map.size() <= 0) {
                z2 = false;
            } else {
                try {
                    RewardVideoListener rewardVideoListener = this.f124357c;
                    if (rewardVideoListener != null) {
                        rewardVideoListener.onVideoLoadFail(new MBridgeIds(), (String) map.get(NotificationCompat.CATEGORY_MESSAGE));
                    }
                    int i3 = TextUtils.isEmpty((CharSequence) map.get("error_code")) ? 0 : Integer.parseInt((String) map.get("error_code"));
                    m113643a(c16673e, C16308a.m111938a(i3, i3 == -1 ? 880018 : 880002, (String) map.get(NotificationCompat.CATEGORY_MESSAGE)));
                } catch (Exception e3) {
                    e = e3;
                    if (MBridgeConstans.DEBUG) {
                        e.printStackTrace();
                    }
                }
            }
            if (z2) {
                String str = "";
                if (c16673e.m113659D() != null && c16673e.m113659D().m114137b() != null) {
                    str = c16673e.m113659D().m114137b().m113863a() + "";
                }
                C16457d.m112733a().m112753b(c16673e.m113662G(), str);
            }
        } catch (Exception e4) {
            e = e4;
            z2 = false;
        }
        return z2;
    }

    @Override // com.mbridge.msdk.newreward.p288a.InterfaceC16670c
    /* JADX INFO: renamed from: a */
    public final List<C16673e> mo113623a() {
        ArrayList arrayList = new ArrayList();
        Deque<C16673e> deque = this.f124355a;
        if (deque != null && deque.size() != 0) {
            Iterator<C16673e> it = this.f124355a.iterator();
            while (it.hasNext()) {
                arrayList.add(it.next());
            }
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: a */
    public final void m113654a(C16673e c16673e) {
        Deque<C16673e> deque;
        if (c16673e == null || (deque = this.f124355a) == null) {
            return;
        }
        deque.addLast(c16673e);
    }

    /* JADX WARN: Code duplicated, block: B:102:0x0173 A[ADDED_TO_REGION, REMOVE, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:41:0x0111 A[Catch: all -> 0x0066, TryCatch #1 {all -> 0x0066, blocks: (B:19:0x005e, B:21:0x0064, B:25:0x0069, B:27:0x006f, B:30:0x0077, B:32:0x0081, B:34:0x008b, B:36:0x00c4, B:38:0x00fc, B:40:0x0104, B:63:0x0199, B:41:0x0111, B:43:0x012f, B:46:0x0139, B:48:0x0143, B:50:0x014d, B:52:0x0153, B:54:0x015d, B:55:0x016d, B:56:0x0173, B:58:0x0179, B:60:0x0189, B:62:0x018f, B:64:0x01b7, B:65:0x01bd, B:67:0x01c3, B:69:0x01d3, B:71:0x01d9, B:73:0x01e6, B:75:0x01f0, B:76:0x020d, B:77:0x0219, B:78:0x021c, B:80:0x0224, B:81:0x022a, B:82:0x023b), top: B:97:0x005e, outer: #0 }] */
    /* JADX WARN: Code duplicated, block: B:43:0x012f A[Catch: all -> 0x0066, TryCatch #1 {all -> 0x0066, blocks: (B:19:0x005e, B:21:0x0064, B:25:0x0069, B:27:0x006f, B:30:0x0077, B:32:0x0081, B:34:0x008b, B:36:0x00c4, B:38:0x00fc, B:40:0x0104, B:63:0x0199, B:41:0x0111, B:43:0x012f, B:46:0x0139, B:48:0x0143, B:50:0x014d, B:52:0x0153, B:54:0x015d, B:55:0x016d, B:56:0x0173, B:58:0x0179, B:60:0x0189, B:62:0x018f, B:64:0x01b7, B:65:0x01bd, B:67:0x01c3, B:69:0x01d3, B:71:0x01d9, B:73:0x01e6, B:75:0x01f0, B:76:0x020d, B:77:0x0219, B:78:0x021c, B:80:0x0224, B:81:0x022a, B:82:0x023b), top: B:97:0x005e, outer: #0 }] */
    /* JADX WARN: Code duplicated, block: B:48:0x0143 A[Catch: all -> 0x0066, TryCatch #1 {all -> 0x0066, blocks: (B:19:0x005e, B:21:0x0064, B:25:0x0069, B:27:0x006f, B:30:0x0077, B:32:0x0081, B:34:0x008b, B:36:0x00c4, B:38:0x00fc, B:40:0x0104, B:63:0x0199, B:41:0x0111, B:43:0x012f, B:46:0x0139, B:48:0x0143, B:50:0x014d, B:52:0x0153, B:54:0x015d, B:55:0x016d, B:56:0x0173, B:58:0x0179, B:60:0x0189, B:62:0x018f, B:64:0x01b7, B:65:0x01bd, B:67:0x01c3, B:69:0x01d3, B:71:0x01d9, B:73:0x01e6, B:75:0x01f0, B:76:0x020d, B:77:0x0219, B:78:0x021c, B:80:0x0224, B:81:0x022a, B:82:0x023b), top: B:97:0x005e, outer: #0 }] */
    /* JADX WARN: Code duplicated, block: B:55:0x016d A[Catch: all -> 0x0066, TryCatch #1 {all -> 0x0066, blocks: (B:19:0x005e, B:21:0x0064, B:25:0x0069, B:27:0x006f, B:30:0x0077, B:32:0x0081, B:34:0x008b, B:36:0x00c4, B:38:0x00fc, B:40:0x0104, B:63:0x0199, B:41:0x0111, B:43:0x012f, B:46:0x0139, B:48:0x0143, B:50:0x014d, B:52:0x0153, B:54:0x015d, B:55:0x016d, B:56:0x0173, B:58:0x0179, B:60:0x0189, B:62:0x018f, B:64:0x01b7, B:65:0x01bd, B:67:0x01c3, B:69:0x01d3, B:71:0x01d9, B:73:0x01e6, B:75:0x01f0, B:76:0x020d, B:77:0x0219, B:78:0x021c, B:80:0x0224, B:81:0x022a, B:82:0x023b), top: B:97:0x005e, outer: #0 }] */
    /* JADX WARN: Code duplicated, block: B:58:0x0179 A[Catch: all -> 0x0066, TryCatch #1 {all -> 0x0066, blocks: (B:19:0x005e, B:21:0x0064, B:25:0x0069, B:27:0x006f, B:30:0x0077, B:32:0x0081, B:34:0x008b, B:36:0x00c4, B:38:0x00fc, B:40:0x0104, B:63:0x0199, B:41:0x0111, B:43:0x012f, B:46:0x0139, B:48:0x0143, B:50:0x014d, B:52:0x0153, B:54:0x015d, B:55:0x016d, B:56:0x0173, B:58:0x0179, B:60:0x0189, B:62:0x018f, B:64:0x01b7, B:65:0x01bd, B:67:0x01c3, B:69:0x01d3, B:71:0x01d9, B:73:0x01e6, B:75:0x01f0, B:76:0x020d, B:77:0x0219, B:78:0x021c, B:80:0x0224, B:81:0x022a, B:82:0x023b), top: B:97:0x005e, outer: #0 }] */
    /* JADX WARN: Code duplicated, block: B:99:0x0189 A[SYNTHETIC] */
    @Override // com.mbridge.msdk.newreward.p288a.InterfaceC16670c
    /* JADX INFO: renamed from: a */
    public final void mo113624a(C16673e c16673e, InterfaceC16655b interfaceC16655b) {
        C16686b c16686bM114137b;
        C16673e c16673ePeek;
        if (c16673e == null || interfaceC16655b == null) {
            return;
        }
        c16673e.m113694a(this.f124358d);
        c16673e.m113691a(this.f124357c);
        c16673e.m113696a(this.f124360f);
        C16782c c16782c = this.f124365k;
        if (c16782c != null) {
            c16673e.m113695a(c16782c);
        }
        C16727c c16727c = this.f124359e;
        if (c16727c != null) {
            c16727c.m114000a(c16673e, EnumC16730f.REPORT_LOAD_START, (Object) null);
        }
        int integer = MBridgeSharedPreferenceModel.getInstance().getInteger(String.format(MBridgeCommon.SharedPreference.KEY_VCN, this.f124362h.m113777c()), 1);
        this.f124363i = integer;
        if (integer <= 0) {
            this.f124363i = 1;
        }
        if (m113639a(1) >= this.f124364j) {
            RewardVideoListener rewardVideoListener = this.f124357c;
            if (rewardVideoListener != null) {
                rewardVideoListener.onVideoLoadFail(new MBridgeIds(), "current unit is loading");
            }
            m113643a(c16673e, C16308a.m111942b(880016, "errorCode: 3501 errorMessage: current unit is loading"));
            return;
        }
        try {
            synchronized (this.f124356b) {
                try {
                    if (m113653d(c16673e)) {
                        return;
                    }
                    if (mo113628a(false) && !c16673e.m113725d()) {
                        if (TextUtils.isEmpty(c16673e.m113665J()) || !C16787c.m114222c(c16673e.m113665J())) {
                            int integer2 = MBridgeSharedPreferenceModel.getInstance().getInteger(String.format(MBridgeCommon.SharedPreference.KEY_VCN, c16673e.m113663H()), 1);
                            if (this.f124355a.size() != 0 && this.f124355a.size() >= integer2) {
                                if (TextUtils.isEmpty(c16673e.m113665J()) || (c16673ePeek = this.f124355a.peek()) == null || c16673ePeek.m113659D() == null || c16673ePeek.m113659D().m114137b() == null) {
                                    for (C16673e c16673e2 : this.f124355a) {
                                        c16686bM114137b = c16673e2.m113659D().m114137b();
                                        if (c16686bM114137b == null && c16686bM114137b.m113858G() == 1) {
                                            c16673e2.m113720c(c16673e.m113662G());
                                            c16673e.m113724d(true);
                                        }
                                    }
                                } else {
                                    c16673e.m113659D().m114135a(c16673ePeek.m113659D().m114137b());
                                }
                                m113644a(c16673e, EnumC16730f.REPORT_LOAD_V3_CAMPAIGN_SUCCESS);
                                this.f124357c.onLoadSuccess(this.f124360f);
                                c16673e.m113732f(true);
                                m113644a(c16673e, EnumC16730f.REPORT_LOAD_VIDEO_CAMPAIGN_SUCCESS);
                                this.f124357c.onVideoLoadSuccess(this.f124360f);
                                c16673e.m113739h(true);
                                break;
                            }
                        } else {
                            C16727c c16727c2 = this.f124359e;
                            if (((Boolean) c16727c2.m114002b(c16727c2.m113995a("adapter_model", c16673e, "command_manager", c16727c2, "candidate_type", 1, "reason", new C16309b(880038)))).booleanValue()) {
                                c16673e.m113721c(true);
                                C16727c c16727c3 = this.f124359e;
                                C16682b c16682b = (C16682b) c16727c3.m114002b(c16727c3.m113995a("adapter_model", c16673e, "command_manager", c16727c3, "candidate_type", 2, "reason", new C16309b(880038)));
                                if (c16682b == null || c16682b.m113827h() != C16682b.f124465d) {
                                    int integer3 = MBridgeSharedPreferenceModel.getInstance().getInteger(String.format(MBridgeCommon.SharedPreference.KEY_VCN, c16673e.m113663H()), 1);
                                    if (this.f124355a.size() != 0) {
                                        if (TextUtils.isEmpty(c16673e.m113665J())) {
                                            while (r3.hasNext()) {
                                                c16686bM114137b = c16673e2.m113659D().m114137b();
                                                if (c16686bM114137b == null) {
                                                }
                                            }
                                        } else {
                                            while (r3.hasNext()) {
                                                c16686bM114137b = c16673e2.m113659D().m114137b();
                                                if (c16686bM114137b == null) {
                                                }
                                            }
                                        }
                                    }
                                } else {
                                    c16673e.m113659D().m114135a(c16682b.m113814a());
                                }
                                m113644a(c16673e, EnumC16730f.REPORT_LOAD_V3_CAMPAIGN_SUCCESS);
                                this.f124357c.onLoadSuccess(this.f124360f);
                                c16673e.m113732f(true);
                                m113644a(c16673e, EnumC16730f.REPORT_LOAD_VIDEO_CAMPAIGN_SUCCESS);
                                this.f124357c.onVideoLoadSuccess(this.f124360f);
                                c16673e.m113739h(true);
                                break;
                            }
                            int integer4 = MBridgeSharedPreferenceModel.getInstance().getInteger(String.format(MBridgeCommon.SharedPreference.KEY_VCN, c16673e.m113663H()), 1);
                            if (this.f124355a.size() != 0) {
                                if (TextUtils.isEmpty(c16673e.m113665J())) {
                                    while (r3.hasNext()) {
                                        c16686bM114137b = c16673e2.m113659D().m114137b();
                                        if (c16686bM114137b == null) {
                                        }
                                    }
                                } else {
                                    while (r3.hasNext()) {
                                        c16686bM114137b = c16673e2.m113659D().m114137b();
                                        if (c16686bM114137b == null) {
                                        }
                                    }
                                }
                            }
                        }
                    }
                    for (C16673e c16673e3 : this.f124355a) {
                        if (!c16673e3.m113659D().m114139c() && c16673e3.m113765y() == 2) {
                            this.f124355a.remove(c16673e3);
                            String str = "";
                            if (c16673e3.m113659D() != null && c16673e3.m113659D().m114137b() != null) {
                                str = c16673e3.m113659D().m114137b().m113863a() + "";
                            }
                            C16457d.m112733a().m112753b(c16673e3.m113662G(), str);
                        }
                    }
                    m113649b(c16673e);
                    while (m113639a(2) > this.f124363i) {
                        this.f124355a.pollFirst();
                    }
                    this.f124355a.add(c16673e);
                    c16673e.f124396a = interfaceC16655b;
                    c16673e.m113714b(SystemClock.elapsedRealtime());
                    interfaceC16655b.mo113590a(c16673e);
                } catch (Throwable th) {
                    throw th;
                }
            }
        } catch (Exception e3) {
            RewardVideoListener rewardVideoListener2 = this.f124357c;
            if (rewardVideoListener2 != null) {
                rewardVideoListener2.onVideoLoadFail(new MBridgeIds(), e3.getMessage());
            }
            m113643a(c16673e, C16308a.m111942b(880020, "errorCode: 3501 errorMessage: " + e3.getMessage()));
            C16768c.m114128a().m114130b().m114115a(c16673e.m113738h(), c16673e.m113658C(), c16673e.m113663H(), c16673e.m113662G(), 406);
        }
    }

    @Override // com.mbridge.msdk.newreward.p288a.InterfaceC16670c
    /* JADX INFO: renamed from: a */
    public final void mo113625a(C16674f c16674f) {
        synchronized (this.f124356b) {
            try {
                try {
                    if (this.f124355a.isEmpty()) {
                        this.f124362h.m113775a(C16788d.m114224a(""));
                        RewardVideoListener rewardVideoListener = this.f124357c;
                        if (rewardVideoListener != null) {
                            rewardVideoListener.onShowFail(this.f124360f, C16308a.m111939a(890005));
                        }
                        m113651c();
                        m113646a(C16308a.m111939a(890005));
                        return;
                    }
                    while (m113639a(2) > this.f124363i) {
                        this.f124355a.pollFirst();
                    }
                    ConcurrentLinkedDeque concurrentLinkedDeque = new ConcurrentLinkedDeque();
                    while (!this.f124355a.isEmpty()) {
                        try {
                            C16673e c16673ePeek = this.f124355a.peek();
                            if (c16673ePeek != null && c16673ePeek.m113659D() != null && c16673ePeek.m113659D().m114139c()) {
                                if (c16673ePeek.m113738h() != 287 || !C16491ah.m112977a().m112988a("s_a_w_n_c", true) || C16494ak.m113083l(C16315c.m112030m().m111984c())) {
                                    m113652c(c16673ePeek);
                                    InterfaceC16655b interfaceC16655b = c16673ePeek.f124396a;
                                    c16673ePeek.m113692a(c16674f);
                                    this.f124362h.m113773a(c16673ePeek);
                                    C16728d.m114020a().m114022a(c16673ePeek);
                                    interfaceC16655b.mo113591b(c16673ePeek);
                                    this.f124355a.poll();
                                    break;
                                }
                                RewardVideoListener rewardVideoListener2 = this.f124357c;
                                if (rewardVideoListener2 != null) {
                                    rewardVideoListener2.onShowFail(this.f124360f, C16308a.m111939a(890011));
                                }
                                m113645a(c16673ePeek, C16308a.m111939a(890011));
                                this.f124355a.poll();
                                break;
                            }
                            if (c16673ePeek == null || c16673ePeek.m113765y() != 2 || c16673ePeek.m113659D().m114139c()) {
                                if (this.f124355a.size() == 1) {
                                    RewardVideoListener rewardVideoListener3 = this.f124357c;
                                    if (rewardVideoListener3 != null) {
                                        rewardVideoListener3.onShowFail(this.f124360f, C16308a.m111939a(890007));
                                    }
                                    m113645a(c16673ePeek, C16308a.m111939a(890007));
                                }
                                concurrentLinkedDeque.push(this.f124355a.poll());
                            } else {
                                if (this.f124355a.size() == 1) {
                                    this.f124362h.m113773a(c16673ePeek);
                                    RewardVideoListener rewardVideoListener4 = this.f124357c;
                                    if (rewardVideoListener4 != null) {
                                        rewardVideoListener4.onShowFail(this.f124360f, C16308a.m111939a(890006));
                                    }
                                    m113645a(c16673ePeek, C16308a.m111939a(890006));
                                }
                                this.f124355a.poll();
                            }
                        } catch (Exception e3) {
                            if (this.f124355a.size() == 1) {
                                this.f124362h.m113775a(C16788d.m114224a(""));
                                RewardVideoListener rewardVideoListener5 = this.f124357c;
                                if (rewardVideoListener5 != null) {
                                    rewardVideoListener5.onShowFail(this.f124360f, e3.getMessage());
                                }
                                m113646a("show failed, exception is " + e3.getMessage());
                                break;
                            }
                        }
                    }
                    while (!concurrentLinkedDeque.isEmpty()) {
                        this.f124355a.push((C16673e) concurrentLinkedDeque.poll());
                    }
                    m113651c();
                } catch (Throwable th) {
                    m113651c();
                    m113646a("show exception: " + th.getMessage());
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // com.mbridge.msdk.newreward.p288a.InterfaceC16670c
    /* JADX INFO: renamed from: a */
    public final void mo113626a(Object obj) {
        try {
            this.f124357c = (RewardVideoListener) obj;
        } catch (Throwable unused) {
            this.f124357c = null;
        }
    }

    @Override // com.mbridge.msdk.newreward.p288a.InterfaceC16670c
    /* JADX INFO: renamed from: a */
    public final void mo113627a(Object... objArr) {
        this.f124359e = (C16727c) objArr[0];
        this.f124362h = (C16677b) objArr[1];
        C16728d.m114020a().m114023a(this.f124359e);
        final Map mapM113995a = this.f124359e.m113995a("mb_ad_type", Integer.valueOf(this.f124362h.m113779e()), "mb_ad_is_header_bidding", Boolean.valueOf(this.f124362h.m113780f()), "mb_ad_pid", this.f124362h.m113778d(), "mb_ad_unit_id", this.f124362h.m113777c());
        this.f124361g = mapM113995a;
        this.f124360f = (MBridgeIds) this.f124359e.m113994a(mapM113995a, EnumC16730f.CREATE_BIDS);
        C16727c c16727c = this.f124359e;
        c16727c.m114008c(c16727c.m113995a("mb_ad_unit_id", this.f124362h.m113777c(), "command_type", EnumC16730f.UNIT_INIT), new InterfaceC16657b() { // from class: com.mbridge.msdk.newreward.a.d.1
            @Override // com.mbridge.msdk.newreward.p288a.p290b.InterfaceC16657b
            public final void reqFailed(C16309b c16309b) {
            }

            @Override // com.mbridge.msdk.newreward.p288a.p290b.InterfaceC16657b
            public final void reqSuccessful(Object obj) {
            }
        });
        C16768c.m114128a().m114130b().m114114a(this.f124362h.m113779e(), this.f124362h.m113778d(), this.f124362h.m113777c());
        this.f124359e.m113999a((Object) mapM113995a, EnumC16730f.REQ_SETTING, new InterfaceC16657b() { // from class: com.mbridge.msdk.newreward.a.d.2
            @Override // com.mbridge.msdk.newreward.p288a.p290b.InterfaceC16657b
            public final void reqFailed(C16309b c16309b) {
            }

            @Override // com.mbridge.msdk.newreward.p288a.p290b.InterfaceC16657b
            public final void reqSuccessful(Object obj) {
                C16672d.this.f124358d = (C16774f) obj;
                C16672d.this.f124361g = mapM113995a;
                if (C16672d.this.f124362h != null) {
                    C16672d.this.f124362h.m113774a(C16672d.this.f124358d);
                }
                ((MBridgeDailyPlayModel) C16672d.this.f124359e.m113994a(mapM113995a, EnumC16730f.CREATE_DAILY)).setMaxPlayCount(C16672d.this.f124358d.m114171b() == null ? 0 : C16672d.this.f124358d.m114171b().m115828d());
            }
        });
        Map map = this.f124361g;
        map.put("command_type", EnumC16730f.RESTORE_DB);
        this.f124359e.m114008c(map, new InterfaceC16657b() { // from class: com.mbridge.msdk.newreward.a.d.3
            @Override // com.mbridge.msdk.newreward.p288a.p290b.InterfaceC16657b
            public final void reqFailed(C16309b c16309b) {
            }

            @Override // com.mbridge.msdk.newreward.p288a.p290b.InterfaceC16657b
            public final void reqSuccessful(Object obj) {
                C16672d.this.m113655b(obj);
            }
        });
        C16727c c16727c2 = this.f124359e;
        c16727c2.m114016f(c16727c2.m113995a("controller_model", this.f124362h, "command_manager", c16727c2, "adapter_manager", this));
        int iM112986a = C16491ah.m112977a().m112986a(MBridgeCommon.SharedPreference.KEY_LOADING_CAPACITY, 1);
        this.f124364j = iM112986a;
        if (iM112986a <= 0) {
            this.f124364j = 1;
        }
        this.f124365k = C16780a.m114199a();
    }

    @Override // com.mbridge.msdk.newreward.p288a.InterfaceC16670c
    /* JADX INFO: renamed from: a */
    public final boolean mo113628a(boolean z2) {
        C16686b c16686bM114137b;
        Object obj = null;
        C16686b c16686b = null;
        for (C16673e c16673e : this.f124355a) {
            if (c16673e != null) {
                C16769a c16769aM113659D = c16673e.m113659D();
                if (c16769aM113659D == null || (c16686bM114137b = c16769aM113659D.m114137b()) == null) {
                    obj = c16673e;
                } else {
                    if (c16769aM113659D.m114139c()) {
                        if (z2) {
                            m113647a(true, c16673e, c16686bM114137b);
                        }
                        return true;
                    }
                    obj = c16673e;
                    c16686b = c16686bM114137b;
                }
            }
        }
        if (z2) {
            if (obj == null) {
                obj = this.f124362h;
            }
            m113647a(false, obj, c16686b);
        }
        return false;
    }

    @Override // com.mbridge.msdk.newreward.p288a.InterfaceC16670c
    @Nullable
    /* JADX INFO: renamed from: b */
    public final C16673e mo113629b() {
        C16673e c16673ePeek;
        Deque<C16673e> deque = this.f124355a;
        if (deque == null || deque.size() == 0 || (c16673ePeek = this.f124355a.peek()) == null) {
            return null;
        }
        return c16673ePeek;
    }

    /* JADX INFO: renamed from: b */
    public final void m113655b(Object obj) {
        for (C16686b c16686b : (List) obj) {
            C16673e c16673e = new C16673e(false, ((Integer) this.f124361g.get("mb_ad_type")).intValue(), c16686b.m113895h(), c16686b.m113885e(), c16686b.m113900i());
            C16769a c16769a = new C16769a();
            c16769a.m114135a(c16686b);
            c16673e.m113693a(c16769a);
            c16673e.m113694a(this.f124358d);
            c16673e.m113731f(c16686b.m113892g());
            c16673e.m113718c(2);
            c16673e.m113696a(this.f124360f);
            c16673e.f124396a = new C16675g(this.f124359e);
            c16673e.m113691a(this.f124357c);
            this.f124355a.add(c16673e);
        }
    }
}
