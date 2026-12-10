package com.mbridge.msdk.newreward.p288a.p289a;

import com.mbridge.msdk.foundation.entity.AbstractC16378b;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.foundation.p249c.C16309b;
import com.mbridge.msdk.newout.RewardVideoListener;
import com.mbridge.msdk.newreward.function.command.C16727c;
import com.mbridge.msdk.newreward.function.command.EnumC16730f;
import com.mbridge.msdk.newreward.function.p296c.p297a.C16686b;
import com.mbridge.msdk.newreward.p288a.C16673e;
import com.mbridge.msdk.newreward.p288a.p290b.InterfaceC16657b;
import com.mbridge.msdk.out.MBridgeIds;
import java.util.List;

/* JADX INFO: renamed from: com.mbridge.msdk.newreward.a.a.a */
/* JADX INFO: loaded from: classes14.dex */
public abstract class AbstractC16653a implements InterfaceC16657b {

    /* JADX INFO: renamed from: a */
    protected C16727c f124271a;

    /* JADX INFO: renamed from: b */
    protected MBridgeIds f124272b;

    /* JADX INFO: renamed from: c */
    protected C16673e f124273c;

    /* JADX INFO: renamed from: d */
    private RewardVideoListener f124274d;

    public AbstractC16653a(C16727c c16727c) {
        this.f124271a = c16727c;
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$ArrayArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    /* JADX INFO: renamed from: a */
    public final void m113586a(int i3, Object obj) {
        int iM113871b;
        int iM113863a;
        int iM113871b2;
        int filterCallBackState;
        int iM113863a2;
        if (i3 == 1) {
            if (this.f124273c.m113757q() || this.f124273c.m113759s()) {
                return;
            }
            List<CampaignEx> listM114133a = this.f124273c.m113659D() != null ? this.f124273c.m113659D().m114133a() : null;
            if (this.f124273c.m113659D() == null || this.f124273c.m113659D().m114137b() == null) {
                iM113871b = 0;
                iM113863a = 0;
            } else {
                C16686b c16686bM114137b = this.f124273c.m113659D().m114137b();
                iM113863a = c16686bM114137b.m113863a();
                iM113871b = c16686bM114137b.m113871b();
            }
            int filterCallBackState2 = (listM114133a == null || listM114133a.isEmpty()) ? 0 : listM114133a.get(0).getFilterCallBackState();
            C16727c c16727c = this.f124271a;
            C16673e c16673e = this.f124273c;
            c16727c.m114000a(c16673e, EnumC16730f.REPORT_LOAD_V3_CAMPAIGN_SUCCESS, c16727c.m113995a("metrics_data", obj, "auto_load", Integer.valueOf(c16673e.m113664I() ? 2 : 1), AbstractC16378b.JSON_KEY_SECOND_REQUEST_INDEX, Integer.valueOf(iM113863a), AbstractC16378b.JSON_KEY_SECOND_SHOW_INDEX, Integer.valueOf(iM113871b), CampaignEx.KEY_SECOND_REQUEST_CALLBACK_STATE, Integer.valueOf(filterCallBackState2), "cache", 2));
            if (this.f124274d != null) {
                this.f124273c.m113732f(true);
                this.f124274d.onLoadSuccess(this.f124272b);
                return;
            }
            return;
        }
        if (i3 != 2) {
            return;
        }
        this.f124273c.m113718c(2);
        if (this.f124273c.m113759s()) {
            return;
        }
        if (this.f124273c.m113659D() == null || this.f124273c.m113659D().m114137b() == null) {
            iM113871b2 = 0;
            filterCallBackState = 0;
            iM113863a2 = 0;
        } else {
            C16686b c16686bM114137b2 = this.f124273c.m113659D().m114137b();
            iM113863a2 = c16686bM114137b2.m113863a();
            iM113871b2 = c16686bM114137b2.m113871b();
            filterCallBackState = (this.f124273c.m113659D().m114133a() == null || this.f124273c.m113659D().m114133a().isEmpty()) ? 0 : this.f124273c.m113659D().m114133a().get(0).getFilterCallBackState();
        }
        C16727c c16727c2 = this.f124271a;
        c16727c2.m114000a(this.f124273c, EnumC16730f.REPORT_LOAD_VIDEO_CAMPAIGN_SUCCESS, c16727c2.m113995a("cache", 2, AbstractC16378b.JSON_KEY_SECOND_REQUEST_INDEX, Integer.valueOf(iM113863a2), AbstractC16378b.JSON_KEY_SECOND_SHOW_INDEX, Integer.valueOf(iM113871b2), CampaignEx.KEY_SECOND_REQUEST_CALLBACK_STATE, Integer.valueOf(filterCallBackState)));
        if (this.f124274d != null) {
            this.f124273c.m113739h(true);
            this.f124274d.onVideoLoadSuccess(this.f124272b);
        }
    }

    /* JADX INFO: renamed from: a */
    protected final void m113587a(final C16309b c16309b) {
        C16727c c16727c = this.f124271a;
        c16727c.m114005b(c16727c.m113995a("adapter_model", this.f124273c, "command_manager", c16727c, "scene", 2, "reason", c16309b), new InterfaceC16657b() { // from class: com.mbridge.msdk.newreward.a.a.a.2
            @Override // com.mbridge.msdk.newreward.p288a.p290b.InterfaceC16657b
            public final void reqFailed(C16309b c16309b2) {
                AbstractC16653a abstractC16653a = AbstractC16653a.this;
                abstractC16653a.m113589a(abstractC16653a.f124272b, c16309b);
            }

            @Override // com.mbridge.msdk.newreward.p288a.p290b.InterfaceC16657b
            public final void reqSuccessful(Object obj) {
                AbstractC16653a.this.m113586a(1, obj);
                AbstractC16653a.this.m113586a(2, obj);
            }
        });
    }

    /* JADX INFO: renamed from: a */
    public final void m113588a(C16673e c16673e) {
        c16673e.m113718c(1);
        this.f124273c = c16673e;
        this.f124274d = c16673e.m113666K();
        MBridgeIds mBridgeIds = (MBridgeIds) this.f124271a.m113994a((Object) null, EnumC16730f.CREATE_BIDS);
        this.f124272b = mBridgeIds;
        mBridgeIds.setBidToken(this.f124273c.m113665J());
        C16727c c16727c = this.f124271a;
        c16727c.m114008c(c16727c.m113995a("command_type", EnumC16730f.PRE_HANDLE_LOAD, "command_manager", c16727c, "adapter_model", this.f124273c), new InterfaceC16657b() { // from class: com.mbridge.msdk.newreward.a.a.a.1
            @Override // com.mbridge.msdk.newreward.p288a.p290b.InterfaceC16657b
            public final void reqFailed(C16309b c16309b) {
                AbstractC16653a abstractC16653a = AbstractC16653a.this;
                abstractC16653a.m113589a(abstractC16653a.f124272b, c16309b);
            }

            @Override // com.mbridge.msdk.newreward.p288a.p290b.InterfaceC16657b
            public final void reqSuccessful(Object obj) {
                AbstractC16653a abstractC16653a = AbstractC16653a.this;
                C16727c c16727c2 = abstractC16653a.f124271a;
                c16727c2.m113998a(c16727c2.m113995a("command_manager", c16727c2, "adapter_model", abstractC16653a.f124273c), AbstractC16653a.this);
            }
        });
    }

    /* JADX WARN: Code duplicated, block: B:17:0x00aa  */
    /* JADX WARN: Code duplicated, block: B:19:0x00b3  */
    /* JADX WARN: Code duplicated, block: B:22:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:23:? A[RETURN, SYNTHETIC] */
    /* JADX INFO: renamed from: a */
    public final void m113589a(MBridgeIds mBridgeIds, C16309b c16309b) {
        int iM113871b;
        int iM113863a;
        int filterCallBackState;
        RewardVideoListener rewardVideoListener;
        this.f124273c.m113718c(2);
        if (this.f124273c.m113759s()) {
            return;
        }
        if (this.f124273c.m113659D() != null && this.f124273c.m113659D().m114137b() != null) {
            C16686b c16686bM114137b = this.f124273c.m113659D().m114137b();
            iM113863a = c16686bM114137b.m113863a();
            iM113871b = c16686bM114137b.m113871b();
            if (this.f124273c.m113659D().m114133a() != null && !this.f124273c.m113659D().m114133a().isEmpty()) {
                filterCallBackState = this.f124273c.m113659D().m114133a().get(0).getFilterCallBackState();
            }
            C16727c c16727c = this.f124271a;
            c16727c.m114000a(this.f124273c, EnumC16730f.REPORT_LOAD_FAILED, c16727c.m113995a("metrics_data", c16309b, AbstractC16378b.JSON_KEY_SECOND_REQUEST_INDEX, Integer.valueOf(iM113863a), AbstractC16378b.JSON_KEY_SECOND_SHOW_INDEX, Integer.valueOf(iM113871b), CampaignEx.KEY_SECOND_REQUEST_CALLBACK_STATE, Integer.valueOf(filterCallBackState)));
            if (this.f124274d != null) {
                this.f124273c.m113739h(true);
                rewardVideoListener = this.f124274d;
                if (rewardVideoListener != null) {
                    rewardVideoListener.onVideoLoadFail(mBridgeIds, c16309b.m111952b());
                }
            }
        }
        iM113871b = 0;
        iM113863a = 0;
        filterCallBackState = 0;
        C16727c c16727c2 = this.f124271a;
        c16727c2.m114000a(this.f124273c, EnumC16730f.REPORT_LOAD_FAILED, c16727c2.m113995a("metrics_data", c16309b, AbstractC16378b.JSON_KEY_SECOND_REQUEST_INDEX, Integer.valueOf(iM113863a), AbstractC16378b.JSON_KEY_SECOND_SHOW_INDEX, Integer.valueOf(iM113871b), CampaignEx.KEY_SECOND_REQUEST_CALLBACK_STATE, Integer.valueOf(filterCallBackState)));
        if (this.f124274d != null) {
            this.f124273c.m113739h(true);
            rewardVideoListener = this.f124274d;
            if (rewardVideoListener != null) {
                rewardVideoListener.onVideoLoadFail(mBridgeIds, c16309b.m111952b());
            }
        }
    }
}
