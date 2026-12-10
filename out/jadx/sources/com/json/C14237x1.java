package com.json;

import com.json.mediationsdk.IronSource;
import com.json.mediationsdk.logger.IronLog;
import com.json.mediationsdk.utils.IronSourceConstants;
import java.util.Calendar;
import java.util.HashMap;
import java.util.Map;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.ironsource.x1 */
/* JADX INFO: loaded from: classes13.dex */
public class C14237x1 {

    /* JADX INFO: renamed from: a */
    private final int f104507a;

    /* JADX INFO: renamed from: b */
    private final IronSource.AD_UNIT f104508b;

    /* JADX INFO: renamed from: c */
    private final b f104509c;

    /* JADX INFO: renamed from: d */
    private InterfaceC14200w1 f104510d;

    /* JADX INFO: renamed from: e */
    private final AbstractC13734m7 f104511e;

    /* JADX INFO: renamed from: f */
    public C14141ug f104512f;

    /* JADX INFO: renamed from: g */
    public C14071sk f104513g;

    /* JADX INFO: renamed from: h */
    public C13924pt f104514h;

    /* JADX INFO: renamed from: i */
    public C13650k4 f104515i;

    /* JADX INFO: renamed from: j */
    public C13609j0 f104516j;

    /* JADX INFO: renamed from: k */
    public C14154ut f104517k;

    /* JADX INFO: renamed from: l */
    private Map<EnumC14126u1, a> f104518l;

    /* JADX INFO: renamed from: m */
    private Map<EnumC14126u1, a> f104519m;

    /* JADX INFO: renamed from: n */
    private Map<EnumC14126u1, a> f104520n;

    /* JADX INFO: renamed from: o */
    private Map<EnumC14126u1, a> f104521o;

    /* JADX INFO: renamed from: com.ironsource.x1$a */
    /* JADX INFO: loaded from: classes9.dex */
    private static class a {

        /* JADX INFO: renamed from: a */
        private final int f104522a;

        /* JADX INFO: renamed from: b */
        private final int f104523b;

        public a(int i3, int i4) {
            this.f104522a = i3;
            this.f104523b = i4;
        }

        /* JADX INFO: renamed from: a */
        int m98889a(b bVar) {
            return b.MEDIATION.equals(bVar) ? this.f104522a : this.f104523b;
        }
    }

    /* JADX INFO: renamed from: com.ironsource.x1$b */
    /* JADX INFO: loaded from: classes11.dex */
    public enum b {
        MEDIATION,
        PROVIDER
    }

    public C14237x1(IronSource.AD_UNIT ad_unit, b bVar, InterfaceC14200w1 interfaceC14200w1) {
        this(ad_unit, bVar, interfaceC14200w1, m98880a(ad_unit));
    }

    public C14237x1(IronSource.AD_UNIT ad_unit, b bVar, InterfaceC14200w1 interfaceC14200w1, AbstractC13734m7 abstractC13734m7) {
        this.f104507a = -1;
        this.f104508b = ad_unit;
        this.f104509c = bVar;
        this.f104510d = interfaceC14200w1;
        this.f104511e = abstractC13734m7 == null ? m98880a(ad_unit) : abstractC13734m7;
        m98885b();
        this.f104512f = new C14141ug(this);
        this.f104513g = new C14071sk(this);
        this.f104514h = new C13924pt(this);
        this.f104515i = new C13650k4(this);
        this.f104516j = new C13609j0(this);
        this.f104517k = new C14154ut(this);
    }

    /* JADX INFO: renamed from: a */
    private int m98879a(EnumC14126u1 enumC14126u1) {
        try {
            if (IronSource.AD_UNIT.INTERSTITIAL.equals(this.f104508b) && this.f104518l.containsKey(enumC14126u1)) {
                return this.f104518l.get(enumC14126u1).m98889a(this.f104509c);
            }
            if (IronSource.AD_UNIT.REWARDED_VIDEO.equals(this.f104508b) && this.f104519m.containsKey(enumC14126u1)) {
                return this.f104519m.get(enumC14126u1).m98889a(this.f104509c);
            }
            if (IronSource.AD_UNIT.BANNER.equals(this.f104508b) && this.f104520n.containsKey(enumC14126u1)) {
                return this.f104520n.get(enumC14126u1).m98889a(this.f104509c);
            }
            if (IronSource.AD_UNIT.NATIVE_AD.equals(this.f104508b) && this.f104521o.containsKey(enumC14126u1)) {
                return this.f104521o.get(enumC14126u1).m98889a(this.f104509c);
            }
            return -1;
        } catch (Exception e3) {
            C13582i9.m95343d().m95345a(e3);
            IronLog.INTERNAL.error(e3.toString());
            return -1;
        }
    }

    /* JADX INFO: renamed from: a */
    private static AbstractC13734m7 m98880a(IronSource.AD_UNIT ad_unit) {
        return ad_unit.equals(IronSource.AD_UNIT.REWARDED_VIDEO) ? C13994rp.m97779i() : C13627ji.m95518i();
    }

    /* JADX INFO: renamed from: d */
    private void m98881d() {
        HashMap map = new HashMap();
        this.f104521o = map;
        map.put(EnumC14126u1.INIT_STARTED, new a(IronSourceConstants.NT_MANAGER_INIT_STARTED, -1));
        this.f104521o.put(EnumC14126u1.INIT_ENDED, new a(IronSourceConstants.NT_MANAGER_INIT_ENDED, -1));
        this.f104521o.put(EnumC14126u1.PLACEMENT_CAPPED, new a(IronSourceConstants.NT_PLACEMENT_CAPPED, -1));
        this.f104521o.put(EnumC14126u1.AUCTION_REQUEST, new a(IronSourceConstants.NT_AUCTION_REQUEST, -1));
        this.f104521o.put(EnumC14126u1.AUCTION_SUCCESS, new a(IronSourceConstants.NT_AUCTION_SUCCESS, -1));
        this.f104521o.put(EnumC14126u1.AUCTION_FAILED, new a(IronSourceConstants.NT_AUCTION_FAILED, -1));
        this.f104521o.put(EnumC14126u1.AUCTION_FAILED_NO_CANDIDATES, new a(IronSourceConstants.NT_AUCTION_FAILED, -1));
        this.f104521o.put(EnumC14126u1.AUCTION_REQUEST_WATERFALL, new a(IronSourceConstants.NT_AUCTION_REQUEST_WATERFALL, -1));
        this.f104521o.put(EnumC14126u1.AUCTION_RESULT_WATERFALL, new a(IronSourceConstants.NT_AUCTION_RESPONSE_WATERFALL, -1));
        this.f104521o.put(EnumC14126u1.INIT_SUCCESS, new a(-1, -1));
        this.f104521o.put(EnumC14126u1.INIT_FAILED, new a(-1, -1));
        this.f104521o.put(EnumC14126u1.AD_OPENED, new a(IronSourceConstants.NT_CALLBACK_SHOW, IronSourceConstants.NT_INSTANCE_SHOW));
        this.f104521o.put(EnumC14126u1.AD_CLICKED, new a(IronSourceConstants.NT_CALLBACK_CLICK, IronSourceConstants.NT_INSTANCE_CLICK));
        this.f104521o.put(EnumC14126u1.LOAD_AD, new a(4001, 4002));
        this.f104521o.put(EnumC14126u1.LOAD_AD_SUCCESS, new a(IronSourceConstants.NT_CALLBACK_LOAD_SUCCESS, 4005));
        this.f104521o.put(EnumC14126u1.LOAD_AD_FAILED_WITH_REASON, new a(IronSourceConstants.NT_CALLBACK_LOAD_ERROR, IronSourceConstants.NT_INSTANCE_LOAD_ERROR));
        this.f104521o.put(EnumC14126u1.LOAD_AD_NO_FILL, new a(-1, IronSourceConstants.NT_INSTANCE_LOAD_NO_FILL));
        this.f104521o.put(EnumC14126u1.AD_FORMAT_CAPPED, new a(IronSourceConstants.NT_AD_UNIT_CAPPED, -1));
        this.f104521o.put(EnumC14126u1.COLLECT_TOKEN, new a(IronSourceConstants.NT_COLLECT_TOKENS, IronSourceConstants.NT_INSTANCE_COLLECT_TOKEN));
        this.f104521o.put(EnumC14126u1.COLLECT_TOKENS_COMPLETED, new a(IronSourceConstants.NT_COLLECT_TOKENS_COMPLETED, -1));
        this.f104521o.put(EnumC14126u1.COLLECT_TOKENS_FAILED, new a(IronSourceConstants.NT_COLLECT_TOKENS_FAILED, -1));
        this.f104521o.put(EnumC14126u1.INSTANCE_COLLECT_TOKEN, new a(IronSourceConstants.NT_INSTANCE_COLLECT_TOKEN, -1));
        this.f104521o.put(EnumC14126u1.INSTANCE_COLLECT_TOKEN_SUCCESS, new a(IronSourceConstants.NT_INSTANCE_COLLECT_TOKEN_SUCCESS, IronSourceConstants.NT_INSTANCE_COLLECT_TOKEN_SUCCESS));
        this.f104521o.put(EnumC14126u1.INSTANCE_COLLECT_TOKEN_FAILED, new a(IronSourceConstants.NT_INSTANCE_COLLECT_TOKEN_FAILED, IronSourceConstants.NT_INSTANCE_COLLECT_TOKEN_FAILED));
        this.f104521o.put(EnumC14126u1.INSTANCE_COLLECT_TOKEN_TIMED_OUT, new a(IronSourceConstants.NT_INSTANCE_COLLECT_TOKEN_TIMED_OUT, IronSourceConstants.NT_INSTANCE_COLLECT_TOKEN_TIMED_OUT));
        this.f104521o.put(EnumC14126u1.DESTROY_AD, new a(IronSourceConstants.NT_DESTROY, IronSourceConstants.NT_INSTANCE_DESTROY));
        this.f104521o.put(EnumC14126u1.TROUBLESHOOT_PROVIDER_SETTINGS_MISSING, new a(IronSourceConstants.TROUBLESHOOTING_NT_PROVIDER_SETTINGS_MISSING, IronSourceConstants.TROUBLESHOOTING_NT_PROVIDER_SETTINGS_MISSING));
        this.f104521o.put(EnumC14126u1.TROUBLESHOOT_BIDDING_DATA_MISSING, new a(IronSourceConstants.TROUBLESHOOTING_NT_BIDDING_DATA_MISSING, IronSourceConstants.TROUBLESHOOTING_NT_BIDDING_DATA_MISSING));
        this.f104521o.put(EnumC14126u1.TROUBLESHOOT_UNEXPECTED_INIT_SUCCESS, new a(IronSourceConstants.TROUBLESHOOTING_NT_UNEXPECTED_INIT_SUCCESS, IronSourceConstants.TROUBLESHOOTING_NT_UNEXPECTED_INIT_SUCCESS));
        this.f104521o.put(EnumC14126u1.TROUBLESHOOT_UNEXPECTED_INIT_FAILED, new a(IronSourceConstants.TROUBLESHOOTING_NT_UNEXPECTED_INIT_FAILED, IronSourceConstants.TROUBLESHOOTING_NT_UNEXPECTED_INIT_FAILED));
        this.f104521o.put(EnumC14126u1.TROUBLESHOOT_UNEXPECTED_AUCTION_SUCCESS, new a(IronSourceConstants.TROUBLESHOOTING_NT_UNEXPECTED_AUCTION_SUCCESS, IronSourceConstants.TROUBLESHOOTING_NT_UNEXPECTED_AUCTION_SUCCESS));
        this.f104521o.put(EnumC14126u1.TROUBLESHOOT_UNEXPECTED_AUCTION_FAILED, new a(IronSourceConstants.TROUBLESHOOTING_NT_UNEXPECTED_AUCTION_FAILED, IronSourceConstants.TROUBLESHOOTING_NT_UNEXPECTED_AUCTION_FAILED));
        this.f104521o.put(EnumC14126u1.TROUBLESHOOT_UNEXPECTED_LOAD_SUCCESS, new a(IronSourceConstants.TROUBLESHOOTING_NT_UNEXPECTED_LOAD_SUCCESS, IronSourceConstants.TROUBLESHOOTING_NT_UNEXPECTED_LOAD_SUCCESS));
        this.f104521o.put(EnumC14126u1.TROUBLESHOOT_UNEXPECTED_LOAD_FAILED, new a(IronSourceConstants.TROUBLESHOOTING_NT_UNEXPECTED_LOAD_FAILED, IronSourceConstants.TROUBLESHOOTING_NT_UNEXPECTED_LOAD_FAILED));
        this.f104521o.put(EnumC14126u1.TROUBLESHOOT_UNEXPECTED_TIMEOUT, new a(IronSourceConstants.TROUBLESHOOTING_NT_UNEXPECTED_TIMEOUT, IronSourceConstants.TROUBLESHOOTING_NT_UNEXPECTED_TIMEOUT));
        this.f104521o.put(EnumC14126u1.TROUBLESHOOT_UNEXPECTED_OPENED, new a(IronSourceConstants.TROUBLESHOOTING_NT_UNEXPECTED_OPENED, IronSourceConstants.TROUBLESHOOTING_NT_UNEXPECTED_OPENED));
        this.f104521o.put(EnumC14126u1.TROUBLESHOOT_INTERNAL_ERROR, new a(IronSourceConstants.TROUBLESHOOTING_NT_INTERNAL_ERROR, IronSourceConstants.TROUBLESHOOTING_NT_INTERNAL_ERROR));
        this.f104521o.put(EnumC14126u1.TROUBLESHOOT_ADAPTER_REPOSITORY_INTERNAL_ERROR, new a(IronSourceConstants.TROUBLESHOOTING_ADAPTER_REPOSITORY_INTERNAL_ERROR, IronSourceConstants.TROUBLESHOOTING_ADAPTER_REPOSITORY_INTERNAL_ERROR));
        this.f104521o.put(EnumC14126u1.TROUBLESHOOT_AUCTION_SUCCESSFUL_RECOVERY_ERROR, new a(88002, 88002));
        this.f104521o.put(EnumC14126u1.TROUBLESHOOT_NOTIFICATION_ERROR, new a(IronSourceConstants.TROUBLESHOOTING_NT_NOTIFICATIONS_ERROR, -1));
    }

    /* JADX INFO: renamed from: a */
    void m98882a() {
        HashMap map = new HashMap();
        this.f104520n = map;
        map.put(EnumC14126u1.INIT_STARTED, new a(IronSourceConstants.BN_MANAGER_INIT_STARTED, -1));
        this.f104520n.put(EnumC14126u1.INIT_ENDED, new a(IronSourceConstants.BN_MANAGER_INIT_ENDED, -1));
        this.f104520n.put(EnumC14126u1.PLACEMENT_CAPPED, new a(IronSourceConstants.BN_PLACEMENT_CAPPED, -1));
        this.f104520n.put(EnumC14126u1.AUCTION_REQUEST, new a(IronSourceConstants.BN_AUCTION_REQUEST, -1));
        this.f104520n.put(EnumC14126u1.AUCTION_SUCCESS, new a(IronSourceConstants.BN_AUCTION_SUCCESS, -1));
        this.f104520n.put(EnumC14126u1.AUCTION_FAILED, new a(IronSourceConstants.BN_AUCTION_FAILED, -1));
        this.f104520n.put(EnumC14126u1.AUCTION_FAILED_NO_CANDIDATES, new a(IronSourceConstants.BN_AUCTION_FAILED, -1));
        this.f104520n.put(EnumC14126u1.AUCTION_REQUEST_WATERFALL, new a(IronSourceConstants.BN_AUCTION_REQUEST_WATERFALL, -1));
        this.f104520n.put(EnumC14126u1.AUCTION_RESULT_WATERFALL, new a(IronSourceConstants.BN_AUCTION_RESPONSE_WATERFALL, -1));
        this.f104520n.put(EnumC14126u1.INIT_SUCCESS, new a(-1, -1));
        this.f104520n.put(EnumC14126u1.INIT_FAILED, new a(-1, -1));
        this.f104520n.put(EnumC14126u1.AD_OPENED, new a(IronSourceConstants.BN_CALLBACK_SHOW, 3009));
        this.f104520n.put(EnumC14126u1.AD_CLICKED, new a(IronSourceConstants.BN_CALLBACK_CLICK, 3008));
        this.f104520n.put(EnumC14126u1.LOAD_AD, new a(3001, 3002));
        this.f104520n.put(EnumC14126u1.RELOAD_AD, new a(IronSourceConstants.BN_RELOAD, IronSourceConstants.BN_INSTANCE_RELOAD));
        this.f104520n.put(EnumC14126u1.LOAD_AD_SUCCESS, new a(IronSourceConstants.BN_CALLBACK_LOAD_SUCCESS, 3005));
        this.f104520n.put(EnumC14126u1.RELOAD_AD_SUCCESS, new a(IronSourceConstants.BN_CALLBACK_RELOAD_SUCCESS, IronSourceConstants.BN_INSTANCE_RELOAD_SUCCESS));
        this.f104520n.put(EnumC14126u1.LOAD_AD_FAILED_WITH_REASON, new a(IronSourceConstants.BN_CALLBACK_LOAD_ERROR, 3300));
        this.f104520n.put(EnumC14126u1.RELOAD_AD_FAILED_WITH_REASON, new a(IronSourceConstants.BN_CALLBACK_RELOAD_ERROR, IronSourceConstants.BN_INSTANCE_RELOAD_ERROR));
        this.f104520n.put(EnumC14126u1.LOAD_AD_NO_FILL, new a(-1, 3306));
        this.f104520n.put(EnumC14126u1.RELOAD_AD_NO_FILL, new a(-1, IronSourceConstants.BN_INSTANCE_RELOAD_NO_FILL));
        this.f104520n.put(EnumC14126u1.AD_FORMAT_CAPPED, new a(IronSourceConstants.BN_AD_UNIT_CAPPED, -1));
        this.f104520n.put(EnumC14126u1.COLLECT_TOKEN, new a(IronSourceConstants.BN_COLLECT_TOKENS, -1));
        this.f104520n.put(EnumC14126u1.COLLECT_TOKENS_COMPLETED, new a(IronSourceConstants.BN_COLLECT_TOKENS_COMPLETED, -1));
        this.f104520n.put(EnumC14126u1.COLLECT_TOKENS_FAILED, new a(IronSourceConstants.BN_COLLECT_TOKENS_FAILED, -1));
        this.f104520n.put(EnumC14126u1.INSTANCE_COLLECT_TOKEN, new a(IronSourceConstants.BN_INSTANCE_COLLECT_TOKEN, -1));
        this.f104520n.put(EnumC14126u1.INSTANCE_COLLECT_TOKEN_SUCCESS, new a(IronSourceConstants.BN_INSTANCE_COLLECT_TOKEN_SUCCESS, IronSourceConstants.BN_INSTANCE_COLLECT_TOKEN_SUCCESS));
        this.f104520n.put(EnumC14126u1.INSTANCE_COLLECT_TOKEN_FAILED, new a(IronSourceConstants.BN_INSTANCE_COLLECT_TOKEN_FAILED, IronSourceConstants.BN_INSTANCE_COLLECT_TOKEN_FAILED));
        this.f104520n.put(EnumC14126u1.INSTANCE_COLLECT_TOKEN_TIMED_OUT, new a(IronSourceConstants.BN_INSTANCE_COLLECT_TOKEN_TIMED_OUT, IronSourceConstants.BN_INSTANCE_COLLECT_TOKEN_TIMED_OUT));
        this.f104520n.put(EnumC14126u1.DESTROY_AD, new a(IronSourceConstants.BN_DESTROY, 3305));
        this.f104520n.put(EnumC14126u1.SKIP_RELOAD_AD, new a(IronSourceConstants.BN_SKIP_RELOAD, -1));
        this.f104520n.put(EnumC14126u1.AD_LEFT_APPLICATION, new a(IronSourceConstants.BN_CALLBACK_LEAVE_APP, 3304));
        this.f104520n.put(EnumC14126u1.AD_PRESENT_SCREEN, new a(IronSourceConstants.BN_CALLBACK_PRESENT_SCREEN, IronSourceConstants.BN_INSTANCE_PRESENT_SCREEN));
        this.f104520n.put(EnumC14126u1.AD_DISMISS_SCREEN, new a(IronSourceConstants.BN_CALLBACK_DISMISS_SCREEN, IronSourceConstants.BN_INSTANCE_DISMISS_SCREEN));
        this.f104520n.put(EnumC14126u1.AD_VIEW_BOUND, new a(IronSourceConstants.BN_BOUND, IronSourceConstants.BN_INSTANCE_BOUND));
        this.f104520n.put(EnumC14126u1.TROUBLESHOOT_PROVIDER_SETTINGS_MISSING, new a(IronSourceConstants.TROUBLESHOOTING_BN_PROVIDER_SETTINGS_MISSING, IronSourceConstants.TROUBLESHOOTING_BN_PROVIDER_SETTINGS_MISSING));
        this.f104520n.put(EnumC14126u1.TROUBLESHOOT_BIDDING_DATA_MISSING, new a(IronSourceConstants.TROUBLESHOOTING_BN_BIDDING_DATA_MISSING, IronSourceConstants.TROUBLESHOOTING_BN_BIDDING_DATA_MISSING));
        this.f104520n.put(EnumC14126u1.TROUBLESHOOT_UNEXPECTED_INIT_SUCCESS, new a(IronSourceConstants.TROUBLESHOOTING_BN_UNEXPECTED_INIT_SUCCESS, IronSourceConstants.TROUBLESHOOTING_BN_UNEXPECTED_INIT_SUCCESS));
        this.f104520n.put(EnumC14126u1.TROUBLESHOOT_UNEXPECTED_INIT_FAILED, new a(IronSourceConstants.TROUBLESHOOTING_BN_UNEXPECTED_INIT_FAILED, IronSourceConstants.TROUBLESHOOTING_BN_UNEXPECTED_INIT_FAILED));
        this.f104520n.put(EnumC14126u1.TROUBLESHOOT_UNEXPECTED_AUCTION_SUCCESS, new a(IronSourceConstants.TROUBLESHOOTING_BN_UNEXPECTED_AUCTION_SUCCESS, IronSourceConstants.TROUBLESHOOTING_BN_UNEXPECTED_AUCTION_SUCCESS));
        this.f104520n.put(EnumC14126u1.TROUBLESHOOT_UNEXPECTED_AUCTION_FAILED, new a(IronSourceConstants.TROUBLESHOOTING_BN_UNEXPECTED_AUCTION_FAILED, IronSourceConstants.TROUBLESHOOTING_BN_UNEXPECTED_AUCTION_FAILED));
        this.f104520n.put(EnumC14126u1.TROUBLESHOOT_UNEXPECTED_LOAD_SUCCESS, new a(IronSourceConstants.TROUBLESHOOTING_BN_UNEXPECTED_LOAD_SUCCESS, IronSourceConstants.TROUBLESHOOTING_BN_UNEXPECTED_LOAD_SUCCESS));
        this.f104520n.put(EnumC14126u1.TROUBLESHOOT_UNEXPECTED_LOAD_FAILED, new a(IronSourceConstants.TROUBLESHOOTING_BN_UNEXPECTED_LOAD_FAILED, IronSourceConstants.TROUBLESHOOTING_BN_UNEXPECTED_LOAD_FAILED));
        this.f104520n.put(EnumC14126u1.TROUBLESHOOT_UNEXPECTED_RELOAD_SUCCESS, new a(IronSourceConstants.TROUBLESHOOTING_BN_UNEXPECTED_RELOAD_SUCCESS, IronSourceConstants.TROUBLESHOOTING_BN_UNEXPECTED_RELOAD_SUCCESS));
        this.f104520n.put(EnumC14126u1.TROUBLESHOOT_UNEXPECTED_RELOAD_FAILED, new a(IronSourceConstants.TROUBLESHOOTING_BN_UNEXPECTED_RELOAD_FAILED, IronSourceConstants.TROUBLESHOOTING_BN_UNEXPECTED_RELOAD_FAILED));
        this.f104520n.put(EnumC14126u1.TROUBLESHOOT_UNEXPECTED_TIMEOUT, new a(IronSourceConstants.TROUBLESHOOTING_BN_UNEXPECTED_TIMEOUT, IronSourceConstants.TROUBLESHOOTING_BN_UNEXPECTED_TIMEOUT));
        this.f104520n.put(EnumC14126u1.TROUBLESHOOT_UNEXPECTED_OPENED, new a(IronSourceConstants.TROUBLESHOOTING_BN_UNEXPECTED_OPENED, IronSourceConstants.TROUBLESHOOTING_BN_UNEXPECTED_OPENED));
        this.f104520n.put(EnumC14126u1.TROUBLESHOOT_INTERNAL_ERROR, new a(IronSourceConstants.TROUBLESHOOTING_BN_INTERNAL_ERROR, IronSourceConstants.TROUBLESHOOTING_BN_INTERNAL_ERROR));
        this.f104520n.put(EnumC14126u1.TROUBLESHOOT_ADAPTER_REPOSITORY_INTERNAL_ERROR, new a(IronSourceConstants.TROUBLESHOOTING_ADAPTER_REPOSITORY_INTERNAL_ERROR, IronSourceConstants.TROUBLESHOOTING_ADAPTER_REPOSITORY_INTERNAL_ERROR));
        this.f104520n.put(EnumC14126u1.TROUBLESHOOT_AUCTION_SUCCESSFUL_RECOVERY_ERROR, new a(88002, 88002));
        this.f104520n.put(EnumC14126u1.TROUBLESHOOT_NOTIFICATION_ERROR, new a(IronSourceConstants.TROUBLESHOOTING_BN_NOTIFICATIONS_ERROR, -1));
        this.f104520n.put(EnumC14126u1.TROUBLESHOOT_BN_RELOAD_EXCEPTION, new a(IronSourceConstants.TROUBLESHOOTING_BN_RELOAD_EXCEPTION, -1));
        this.f104520n.put(EnumC14126u1.TROUBLESHOOT_IMPRESSION_TIMEOUT, new a(IronSourceConstants.TROUBLESHOOTING_BN_IMPRESSION_TIMEOUT_REACHED, -1));
        this.f104520n.put(EnumC14126u1.TROUBLESHOOT_BANNER_REFRESH_PAUSED, new a(IronSourceConstants.TROUBLESHOOT_BN_BANNER_REFRESH_PAUSED, -1));
        this.f104520n.put(EnumC14126u1.TROUBLESHOOT_BANNER_REFRESH_RESUMED, new a(IronSourceConstants.TROUBLESHOOT_BN_BANNER_REFRESH_RESUMED, -1));
        this.f104520n.put(EnumC14126u1.TROUBLESHOOT_BANNER_REFRESH_TRIGGER_PAUSE, new a(IronSourceConstants.TROUBLESHOOT_BN_BANNER_REFRESH_TRIGGER_PAUSE, -1));
        this.f104520n.put(EnumC14126u1.TROUBLESHOOT_BANNER_REFRESH_TRIGGER_RESUME, new a(IronSourceConstants.TROUBLESHOOT_BN_BANNER_REFRESH_TRIGGER_RESUME, -1));
    }

    /* JADX INFO: renamed from: a */
    protected void m98883a(EnumC14126u1 enumC14126u1, Map<String, Object> map) {
        m98884a(enumC14126u1, map, Calendar.getInstance().getTimeInMillis());
    }

    /* JADX INFO: renamed from: a */
    public void m98884a(EnumC14126u1 enumC14126u1, Map<String, Object> map, long j3) {
        int iM98879a = m98879a(enumC14126u1);
        if (-1 == iM98879a) {
            return;
        }
        HashMap map2 = new HashMap();
        InterfaceC14200w1 interfaceC14200w1 = this.f104510d;
        if (interfaceC14200w1 != null) {
            map2.putAll(interfaceC14200w1.mo94201a(enumC14126u1));
        }
        if (map != null && !map.isEmpty()) {
            map2.putAll(map);
        }
        this.f104511e.mo94818a(new C13657kb(iM98879a, j3, new JSONObject(map2)));
    }

    /* JADX INFO: renamed from: b */
    void m98885b() {
        m98886c();
        m98887e();
        m98882a();
        m98881d();
    }

    /* JADX INFO: renamed from: c */
    void m98886c() {
        HashMap map = new HashMap();
        this.f104518l = map;
        map.put(EnumC14126u1.INIT_STARTED, new a(IronSourceConstants.IS_MANAGER_INIT_STARTED, -1));
        this.f104518l.put(EnumC14126u1.INIT_ENDED, new a(IronSourceConstants.IS_MANAGER_INIT_ENDED, -1));
        this.f104518l.put(EnumC14126u1.SESSION_CAPPED, new a(-1, IronSourceConstants.IS_CAP_SESSION));
        this.f104518l.put(EnumC14126u1.PLACEMENT_CAPPED, new a(IronSourceConstants.IS_CAP_PLACEMENT, -1));
        this.f104518l.put(EnumC14126u1.CHECK_PLACEMENT_CAPPED, new a(IronSourceConstants.IS_CHECK_PLACEMENT_CAPPED, -1));
        this.f104518l.put(EnumC14126u1.AUCTION_REQUEST, new a(2000, -1));
        this.f104518l.put(EnumC14126u1.AUCTION_SUCCESS, new a(IronSourceConstants.IS_AUCTION_SUCCESS, -1));
        this.f104518l.put(EnumC14126u1.AUCTION_FAILED, new a(2300, -1));
        this.f104518l.put(EnumC14126u1.AUCTION_FAILED_NO_CANDIDATES, new a(2300, -1));
        this.f104518l.put(EnumC14126u1.AUCTION_REQUEST_WATERFALL, new a(IronSourceConstants.IS_AUCTION_REQUEST_WATERFALL, -1));
        this.f104518l.put(EnumC14126u1.AUCTION_RESULT_WATERFALL, new a(IronSourceConstants.IS_RESULT_WATERFALL, -1));
        this.f104518l.put(EnumC14126u1.INIT_SUCCESS, new a(-1, -1));
        this.f104518l.put(EnumC14126u1.INIT_FAILED, new a(-1, -1));
        this.f104518l.put(EnumC14126u1.SHOW_AD_SUCCESS, new a(IronSourceConstants.IS_CALLBACK_AD_DISPLAYED, 2202));
        this.f104518l.put(EnumC14126u1.AD_OPENED, new a(-1, 2005));
        this.f104518l.put(EnumC14126u1.AD_CLOSED, new a(IronSourceConstants.IS_CALLBACK_AD_CLOSED, 2204));
        this.f104518l.put(EnumC14126u1.AD_CLICKED, new a(IronSourceConstants.IS_CALLBACK_AD_CLICKED, 2006));
        this.f104518l.put(EnumC14126u1.AD_INFO_CHANGED, new a(IronSourceConstants.IS_CALLBACK_AD_INFO_CHANGED, -1));
        this.f104518l.put(EnumC14126u1.LOAD_AD, new a(2001, 2002));
        this.f104518l.put(EnumC14126u1.LOAD_AD_SUCCESS, new a(2004, 2003));
        this.f104518l.put(EnumC14126u1.LOAD_AD_FAILED_WITH_REASON, new a(2110, 2200));
        this.f104518l.put(EnumC14126u1.LOAD_AD_NO_FILL, new a(-1, 2213));
        this.f104518l.put(EnumC14126u1.SHOW_AD, new a(2100, 2201));
        this.f104518l.put(EnumC14126u1.SHOW_AD_FAILED, new a(IronSourceConstants.IS_CALLBACK_AD_SHOW_ERROR, 2203));
        this.f104518l.put(EnumC14126u1.AD_FORMAT_CAPPED, new a(2303, -1));
        this.f104518l.put(EnumC14126u1.AD_UNIT_CAPPED, new a(IronSourceConstants.IS_AD_UNIT_CAPPED, -1));
        this.f104518l.put(EnumC14126u1.COLLECT_TOKEN, new a(IronSourceConstants.IS_COLLECT_TOKENS, -1));
        this.f104518l.put(EnumC14126u1.COLLECT_TOKENS_COMPLETED, new a(IronSourceConstants.IS_COLLECT_TOKENS_COMPLETED, -1));
        this.f104518l.put(EnumC14126u1.COLLECT_TOKENS_FAILED, new a(IronSourceConstants.IS_COLLECT_TOKENS_FAILED, -1));
        this.f104518l.put(EnumC14126u1.INSTANCE_COLLECT_TOKEN, new a(2020, -1));
        this.f104518l.put(EnumC14126u1.INSTANCE_COLLECT_TOKEN_SUCCESS, new a(IronSourceConstants.IS_INSTANCE_COLLECT_TOKEN_SUCCESS, -1));
        this.f104518l.put(EnumC14126u1.INSTANCE_COLLECT_TOKEN_FAILED, new a(IronSourceConstants.IS_INSTANCE_COLLECT_TOKEN_FAILED, -1));
        this.f104518l.put(EnumC14126u1.INSTANCE_COLLECT_TOKEN_TIMED_OUT, new a(IronSourceConstants.IS_INSTANCE_COLLECT_TOKEN_TIMED_OUT, -1));
        this.f104518l.put(EnumC14126u1.AD_READY_TRUE, new a(IronSourceConstants.IS_CHECK_READY_TRUE, -1));
        this.f104518l.put(EnumC14126u1.AD_READY_FALSE, new a(IronSourceConstants.IS_CHECK_READY_FALSE, -1));
        this.f104518l.put(EnumC14126u1.TROUBLESHOOT_PROVIDER_SETTINGS_MISSING, new a(IronSourceConstants.TROUBLESHOOTING_IS_PROVIDER_SETTINGS_MISSING, IronSourceConstants.TROUBLESHOOTING_IS_PROVIDER_SETTINGS_MISSING));
        this.f104518l.put(EnumC14126u1.TROUBLESHOOT_BIDDING_DATA_MISSING, new a(IronSourceConstants.TROUBLESHOOTING_IS_BIDDING_DATA_MISSING, IronSourceConstants.TROUBLESHOOTING_IS_BIDDING_DATA_MISSING));
        this.f104518l.put(EnumC14126u1.TROUBLESHOOT_UNEXPECTED_INIT_SUCCESS, new a(IronSourceConstants.TROUBLESHOOTING_IS_UNEXPECTED_INIT_SUCCESS, IronSourceConstants.TROUBLESHOOTING_IS_UNEXPECTED_INIT_SUCCESS));
        this.f104518l.put(EnumC14126u1.TROUBLESHOOT_UNEXPECTED_INIT_FAILED, new a(IronSourceConstants.TROUBLESHOOTING_IS_UNEXPECTED_INIT_FAILED, IronSourceConstants.TROUBLESHOOTING_IS_UNEXPECTED_INIT_FAILED));
        this.f104518l.put(EnumC14126u1.TROUBLESHOOT_UNEXPECTED_AUCTION_SUCCESS, new a(IronSourceConstants.TROUBLESHOOTING_IS_UNEXPECTED_AUCTION_SUCCESS, IronSourceConstants.TROUBLESHOOTING_IS_UNEXPECTED_AUCTION_SUCCESS));
        this.f104518l.put(EnumC14126u1.TROUBLESHOOT_UNEXPECTED_AUCTION_FAILED, new a(IronSourceConstants.TROUBLESHOOTING_IS_UNEXPECTED_AUCTION_FAILED, IronSourceConstants.TROUBLESHOOTING_IS_UNEXPECTED_AUCTION_FAILED));
        this.f104518l.put(EnumC14126u1.TROUBLESHOOT_UNEXPECTED_LOAD_SUCCESS, new a(IronSourceConstants.TROUBLESHOOTING_IS_UNEXPECTED_LOAD_SUCCESS, IronSourceConstants.TROUBLESHOOTING_IS_UNEXPECTED_LOAD_SUCCESS));
        this.f104518l.put(EnumC14126u1.TROUBLESHOOT_UNEXPECTED_LOAD_FAILED, new a(IronSourceConstants.TROUBLESHOOTING_IS_UNEXPECTED_LOAD_FAILED, IronSourceConstants.TROUBLESHOOTING_IS_UNEXPECTED_LOAD_FAILED));
        this.f104518l.put(EnumC14126u1.TROUBLESHOOT_UNEXPECTED_SHOW_FAILED, new a(IronSourceConstants.TROUBLESHOOTING_IS_UNEXPECTED_SHOW_FAILED, IronSourceConstants.TROUBLESHOOTING_IS_UNEXPECTED_SHOW_FAILED));
        this.f104518l.put(EnumC14126u1.TROUBLESHOOT_UNEXPECTED_CLOSED, new a(IronSourceConstants.TROUBLESHOOTING_IS_UNEXPECTED_CLOSED, IronSourceConstants.TROUBLESHOOTING_IS_UNEXPECTED_CLOSED));
        this.f104518l.put(EnumC14126u1.TROUBLESHOOT_UNEXPECTED_TIMEOUT, new a(IronSourceConstants.TROUBLESHOOTING_IS_UNEXPECTED_TIMEOUT, IronSourceConstants.TROUBLESHOOTING_IS_UNEXPECTED_TIMEOUT));
        this.f104518l.put(EnumC14126u1.TROUBLESHOOT_INTERNAL_ERROR, new a(IronSourceConstants.TROUBLESHOOTING_IS_INTERNAL_ERROR, IronSourceConstants.TROUBLESHOOTING_IS_INTERNAL_ERROR));
        this.f104518l.put(EnumC14126u1.TROUBLESHOOT_ADAPTER_REPOSITORY_INTERNAL_ERROR, new a(IronSourceConstants.TROUBLESHOOTING_ADAPTER_REPOSITORY_INTERNAL_ERROR, IronSourceConstants.TROUBLESHOOTING_ADAPTER_REPOSITORY_INTERNAL_ERROR));
        this.f104518l.put(EnumC14126u1.TROUBLESHOOT_AUCTION_SUCCESSFUL_RECOVERY_ERROR, new a(88002, 88002));
        this.f104518l.put(EnumC14126u1.TROUBLESHOOT_NOTIFICATION_ERROR, new a(IronSourceConstants.TROUBLESHOOTING_IS_NOTIFICATIONS_ERROR, -1));
        this.f104518l.put(EnumC14126u1.TROUBLESHOOT_LOAD, new a(IronSourceConstants.TROUBLESHOOTING_IS_LOAD, -1));
        this.f104518l.put(EnumC14126u1.TROUBLESHOOT_LOAD_WHILE_LOADED, new a(IronSourceConstants.TROUBLESHOOTING_IS_LOAD_WHILE_LOADED, -1));
        this.f104518l.put(EnumC14126u1.TROUBLESHOOT_LOAD_SUCCESS, new a(IronSourceConstants.TROUBLESHOOTING_IS_LOAD_SUCCESS, -1));
        this.f104518l.put(EnumC14126u1.TROUBLESHOOT_LOAD_FAILED, new a(IronSourceConstants.TROUBLESHOOTING_IS_LOAD_FAILED, -1));
        this.f104518l.put(EnumC14126u1.TROUBLESHOOT_SHOW, new a(IronSourceConstants.TROUBLESHOOTING_IS_SHOW, -1));
        this.f104518l.put(EnumC14126u1.TROUBLESHOOT_SHOW_SUCCESS, new a(IronSourceConstants.TROUBLESHOOTING_IS_SHOW_SUCCESS, -1));
        this.f104518l.put(EnumC14126u1.TROUBLESHOOT_SHOW_FAILED, new a(IronSourceConstants.TROUBLESHOOTING_IS_SHOW_FAILED, -1));
    }

    /* JADX INFO: renamed from: e */
    void m98887e() {
        HashMap map = new HashMap();
        this.f104519m = map;
        map.put(EnumC14126u1.INIT_STARTED, new a(IronSourceConstants.RV_MANAGER_INIT_STARTED, -1));
        this.f104519m.put(EnumC14126u1.INIT_ENDED, new a(IronSourceConstants.RV_MANAGER_INIT_ENDED, -1));
        this.f104519m.put(EnumC14126u1.SESSION_CAPPED, new a(-1, IronSourceConstants.RV_CAP_SESSION));
        this.f104519m.put(EnumC14126u1.PLACEMENT_CAPPED, new a(IronSourceConstants.RV_CAP_PLACEMENT, -1));
        this.f104519m.put(EnumC14126u1.AUCTION_REQUEST, new a(IronSourceConstants.RV_AUCTION_REQUEST, -1));
        this.f104519m.put(EnumC14126u1.AUCTION_SUCCESS, new a(IronSourceConstants.RV_AUCTION_SUCCESS, -1));
        this.f104519m.put(EnumC14126u1.AUCTION_FAILED, new a(1301, -1));
        this.f104519m.put(EnumC14126u1.AUCTION_FAILED_NO_CANDIDATES, new a(1301, -1));
        this.f104519m.put(EnumC14126u1.AUCTION_REQUEST_WATERFALL, new a(IronSourceConstants.RV_AUCTION_REQUEST_WATERFALL, -1));
        this.f104519m.put(EnumC14126u1.AUCTION_RESULT_WATERFALL, new a(IronSourceConstants.RV_AUCTION_RESPONSE_WATERFALL, -1));
        this.f104519m.put(EnumC14126u1.INIT_SUCCESS, new a(-1, -1));
        this.f104519m.put(EnumC14126u1.INIT_FAILED, new a(-1, -1));
        this.f104519m.put(EnumC14126u1.AD_VISIBLE, new a(-1, 1206));
        this.f104519m.put(EnumC14126u1.AD_OPENED, new a(-1, 1005));
        this.f104519m.put(EnumC14126u1.AD_CLOSED, new a(-1, 1203));
        this.f104519m.put(EnumC14126u1.AD_STARTED, new a(-1, IronSourceConstants.RV_INSTANCE_STARTED));
        this.f104519m.put(EnumC14126u1.AD_ENDED, new a(-1, IronSourceConstants.RV_INSTANCE_ENDED));
        this.f104519m.put(EnumC14126u1.AD_CLICKED, new a(-1, 1006));
        this.f104519m.put(EnumC14126u1.AD_REWARDED, new a(-1, 1010));
        this.f104519m.put(EnumC14126u1.AD_AVAILABILITY_CHANGED_TRUE, new a(IronSourceConstants.RV_CALLBACK_AVAILABILITY_TRUE, IronSourceConstants.RV_INSTANCE_AVAILABILITY_TRUE));
        this.f104519m.put(EnumC14126u1.AD_AVAILABILITY_CHANGED_FALSE, new a(IronSourceConstants.RV_CALLBACK_AVAILABILITY_FALSE, IronSourceConstants.RV_INSTANCE_AVAILABILITY_FALSE));
        this.f104519m.put(EnumC14126u1.LOAD_AD, new a(1000, 1001));
        this.f104519m.put(EnumC14126u1.LOAD_AD_SUCCESS, new a(1003, 1002));
        this.f104519m.put(EnumC14126u1.LOAD_AD_FAILED, new a(-1, 1200));
        this.f104519m.put(EnumC14126u1.LOAD_AD_FAILED_WITH_REASON, new a(IronSourceConstants.RV_MEDIATION_LOAD_ERROR, IronSourceConstants.RV_INSTANCE_LOAD_FAILED_REASON));
        this.f104519m.put(EnumC14126u1.LOAD_AD_NO_FILL, new a(-1, 1213));
        this.f104519m.put(EnumC14126u1.SHOW_AD, new a(IronSourceConstants.RV_API_SHOW_CALLED, 1201));
        this.f104519m.put(EnumC14126u1.SHOW_AD_CHANCE, new a(-1, IronSourceConstants.RV_INSTANCE_SHOW_CHANCE));
        this.f104519m.put(EnumC14126u1.SHOW_AD_FAILED, new a(IronSourceConstants.RV_CALLBACK_SHOW_FAILED, 1202));
        this.f104519m.put(EnumC14126u1.AD_FORMAT_CAPPED, new a(IronSourceConstants.RV_AD_UNIT_CAPPED, -1));
        this.f104519m.put(EnumC14126u1.COLLECT_TOKEN, new a(IronSourceConstants.RV_COLLECT_TOKENS, -1));
        this.f104519m.put(EnumC14126u1.COLLECT_TOKENS_COMPLETED, new a(IronSourceConstants.RV_COLLECT_TOKENS_COMPLETED, -1));
        this.f104519m.put(EnumC14126u1.COLLECT_TOKENS_FAILED, new a(IronSourceConstants.RV_COLLECT_TOKENS_FAILED, -1));
        this.f104519m.put(EnumC14126u1.INSTANCE_COLLECT_TOKEN, new a(1020, -1));
        this.f104519m.put(EnumC14126u1.INSTANCE_COLLECT_TOKEN_SUCCESS, new a(1021, 1021));
        this.f104519m.put(EnumC14126u1.INSTANCE_COLLECT_TOKEN_FAILED, new a(1022, 1022));
        this.f104519m.put(EnumC14126u1.INSTANCE_COLLECT_TOKEN_TIMED_OUT, new a(1023, 1023));
        this.f104519m.put(EnumC14126u1.TROUBLESHOOT_PROVIDER_SETTINGS_MISSING, new a(IronSourceConstants.TROUBLESHOOTING_RV_PROVIDER_SETTINGS_MISSING, IronSourceConstants.TROUBLESHOOTING_RV_PROVIDER_SETTINGS_MISSING));
        this.f104519m.put(EnumC14126u1.TROUBLESHOOT_BIDDING_DATA_MISSING, new a(IronSourceConstants.TROUBLESHOOTING_RV_BIDDING_DATA_MISSING, IronSourceConstants.TROUBLESHOOTING_RV_BIDDING_DATA_MISSING));
        this.f104519m.put(EnumC14126u1.TROUBLESHOOT_UNEXPECTED_INIT_SUCCESS, new a(IronSourceConstants.TROUBLESHOOTING_RV_UNEXPECTED_INIT_SUCCESS, IronSourceConstants.TROUBLESHOOTING_RV_UNEXPECTED_INIT_SUCCESS));
        this.f104519m.put(EnumC14126u1.TROUBLESHOOT_UNEXPECTED_INIT_FAILED, new a(IronSourceConstants.TROUBLESHOOTING_RV_UNEXPECTED_INIT_FAILED, IronSourceConstants.TROUBLESHOOTING_RV_UNEXPECTED_INIT_FAILED));
        this.f104519m.put(EnumC14126u1.TROUBLESHOOT_UNEXPECTED_AUCTION_SUCCESS, new a(IronSourceConstants.TROUBLESHOOTING_RV_UNEXPECTED_AUCTION_SUCCESS, IronSourceConstants.TROUBLESHOOTING_RV_UNEXPECTED_AUCTION_SUCCESS));
        this.f104519m.put(EnumC14126u1.TROUBLESHOOT_UNEXPECTED_AUCTION_FAILED, new a(IronSourceConstants.TROUBLESHOOTING_RV_UNEXPECTED_AUCTION_FAILED, IronSourceConstants.TROUBLESHOOTING_RV_UNEXPECTED_AUCTION_FAILED));
        this.f104519m.put(EnumC14126u1.TROUBLESHOOT_UNEXPECTED_LOAD_SUCCESS, new a(IronSourceConstants.TROUBLESHOOTING_RV_UNEXPECTED_LOAD_SUCCESS, IronSourceConstants.TROUBLESHOOTING_RV_UNEXPECTED_LOAD_SUCCESS));
        this.f104519m.put(EnumC14126u1.TROUBLESHOOT_UNEXPECTED_LOAD_FAILED, new a(IronSourceConstants.TROUBLESHOOTING_RV_UNEXPECTED_LOAD_FAILED, IronSourceConstants.TROUBLESHOOTING_RV_UNEXPECTED_LOAD_FAILED));
        this.f104519m.put(EnumC14126u1.TROUBLESHOOT_UNEXPECTED_SHOW_FAILED, new a(IronSourceConstants.TROUBLESHOOTING_RV_UNEXPECTED_SHOW_FAILED, IronSourceConstants.TROUBLESHOOTING_RV_UNEXPECTED_SHOW_FAILED));
        this.f104519m.put(EnumC14126u1.TROUBLESHOOT_UNEXPECTED_TIMEOUT, new a(IronSourceConstants.TROUBLESHOOTING_RV_UNEXPECTED_TIMEOUT, IronSourceConstants.TROUBLESHOOTING_RV_UNEXPECTED_TIMEOUT));
        this.f104519m.put(EnumC14126u1.TROUBLESHOOT_UNEXPECTED_CLOSED, new a(IronSourceConstants.TROUBLESHOOTING_RV_UNEXPECTED_CLOSED, IronSourceConstants.TROUBLESHOOTING_RV_UNEXPECTED_CLOSED));
        this.f104519m.put(EnumC14126u1.TROUBLESHOOT_LOAD_FAILED, new a(IronSourceConstants.TROUBLESHOOTING_RV_LOAD_FAILED, IronSourceConstants.TROUBLESHOOTING_RV_LOAD_FAILED));
        this.f104519m.put(EnumC14126u1.TROUBLESHOOT_INTERNAL_ERROR, new a(IronSourceConstants.TROUBLESHOOTING_RV_INTERNAL_ERROR, IronSourceConstants.TROUBLESHOOTING_RV_INTERNAL_ERROR));
        this.f104519m.put(EnumC14126u1.TROUBLESHOOT_ADAPTER_REPOSITORY_INTERNAL_ERROR, new a(IronSourceConstants.TROUBLESHOOTING_ADAPTER_REPOSITORY_INTERNAL_ERROR, IronSourceConstants.TROUBLESHOOTING_ADAPTER_REPOSITORY_INTERNAL_ERROR));
        this.f104519m.put(EnumC14126u1.TROUBLESHOOT_WATERFALL_OVERHEAD, new a(IronSourceConstants.TROUBLESHOOTING_RV_WATERFALL_OVERHEAD, IronSourceConstants.TROUBLESHOOTING_RV_WATERFALL_OVERHEAD));
        this.f104519m.put(EnumC14126u1.TROUBLESHOOT_NOTIFICATION_ERROR, new a(IronSourceConstants.TROUBLESHOOTING_RV_NOTIFICATIONS_ERROR, -1));
        this.f104519m.put(EnumC14126u1.TROUBLESHOOT_AD_EXPIRED, new a(IronSourceConstants.TROUBLESHOOTING_RV_AD_EXPIRED, IronSourceConstants.TROUBLESHOOTING_RV_AD_EXPIRED));
    }

    /* JADX INFO: renamed from: f */
    public void m98888f() {
        this.f104510d = null;
        this.f104514h = null;
        this.f104515i = null;
        this.f104512f = null;
        this.f104513g = null;
        this.f104516j = null;
        this.f104517k = null;
    }
}
