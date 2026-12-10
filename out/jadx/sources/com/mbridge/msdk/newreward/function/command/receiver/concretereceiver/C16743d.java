package com.mbridge.msdk.newreward.function.command.receiver.concretereceiver;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.foundation.entity.AbstractC16378b;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.foundation.p249c.C16308a;
import com.mbridge.msdk.foundation.p249c.C16309b;
import com.mbridge.msdk.foundation.same.net.p265e.C16431d;
import com.mbridge.msdk.foundation.tools.C16489af;
import com.mbridge.msdk.foundation.tools.C16491ah;
import com.mbridge.msdk.newreward.function.command.C16726b;
import com.mbridge.msdk.newreward.function.command.C16727c;
import com.mbridge.msdk.newreward.function.command.EnumC16730f;
import com.mbridge.msdk.newreward.function.command.p300a.C16723a;
import com.mbridge.msdk.newreward.function.command.receiver.InterfaceC16731a;
import com.mbridge.msdk.newreward.function.command.receiver.p301a.C16734c;
import com.mbridge.msdk.newreward.function.command.receiver.p301a.C16736e;
import com.mbridge.msdk.newreward.function.common.MBridgeCommon;
import com.mbridge.msdk.newreward.function.common.MBridgeError;
import com.mbridge.msdk.newreward.function.common.MBridgeOffsetManager;
import com.mbridge.msdk.newreward.function.p296c.p297a.C16685a;
import com.mbridge.msdk.newreward.function.p296c.p297a.C16686b;
import com.mbridge.msdk.newreward.function.p296c.p299c.AbstractC16699d;
import com.mbridge.msdk.newreward.function.p296c.p299c.C16709n;
import com.mbridge.msdk.newreward.function.p302d.C16768c;
import com.mbridge.msdk.newreward.function.p303e.C16774f;
import com.mbridge.msdk.newreward.p288a.C16673e;
import com.mbridge.msdk.newreward.p288a.p290b.InterfaceC16657b;
import com.mbridge.msdk.newreward.p288a.p291c.C16671a;
import com.mbridge.msdk.playercommon.exoplayer2.source.chunk.ChunkedTrackBlacklistUtil;
import com.mbridge.msdk.videocommon.p342d.C17519c;
import java.util.HashMap;
import java.util.Map;
import java.util.UUID;

/* JADX INFO: renamed from: com.mbridge.msdk.newreward.function.command.receiver.concretereceiver.d */
/* JADX INFO: loaded from: classes.dex */
public final class C16743d implements C16671a.a, InterfaceC16731a {

    /* JADX INFO: renamed from: a */
    C16723a f124737a;

    /* JADX INFO: renamed from: b */
    InterfaceC16657b f124738b;

    /* JADX INFO: renamed from: c */
    C16727c f124739c;

    /* JADX INFO: renamed from: d */
    C16673e f124740d;

    /* JADX INFO: renamed from: e */
    C16734c f124741e;

    /* JADX INFO: renamed from: i */
    private Map f124745i;

    /* JADX INFO: renamed from: f */
    private String f124742f = UUID.randomUUID().toString();

    /* JADX INFO: renamed from: g */
    private String f124743g = UUID.randomUUID().toString();

    /* JADX INFO: renamed from: h */
    private long f124744h = 10000;

    /* JADX INFO: renamed from: j */
    private volatile boolean f124746j = false;

    /* JADX INFO: renamed from: k */
    private volatile boolean f124747k = false;

    /* JADX INFO: renamed from: l */
    private final int f124748l = 1;

    /* JADX INFO: renamed from: m */
    private final int f124749m = 1;

    /* JADX INFO: renamed from: n */
    private final int f124750n = 2;

    /* JADX INFO: renamed from: o */
    private boolean f124751o = false;

    /* JADX INFO: renamed from: p */
    private final Handler f124752p = new Handler(Looper.getMainLooper()) { // from class: com.mbridge.msdk.newreward.function.command.receiver.concretereceiver.d.1
        @Override // android.os.Handler
        public final void handleMessage(@NonNull Message message) {
            if (message.what == 1) {
                C16309b c16309bM111942b = C16308a.m111942b(880049, "second request reason miss");
                try {
                    Object obj = message.obj;
                    if (obj instanceof C16309b) {
                        c16309bM111942b = (C16309b) obj;
                    }
                    if (message.arg1 == 2) {
                        C16671a.m113630a().m113631a(C16743d.this.f124742f);
                        C16768c.m114128a().m114130b().m114115a(C16743d.this.f124740d.m113738h(), C16743d.this.f124740d.m113658C(), C16743d.this.f124740d.m113663H(), C16743d.this.f124740d.m113662G(), 404);
                    } else if (c16309bM111942b != null && c16309bM111942b.m111944a((Object) "campaign_request_error_type") != null) {
                        C16768c.m114128a().m114130b().m114115a(C16743d.this.f124740d.m113738h(), C16743d.this.f124740d.m113658C(), C16743d.this.f124740d.m113663H(), C16743d.this.f124740d.m113662G(), ((Integer) c16309bM111942b.m111944a((Object) "campaign_request_error_type")).intValue());
                    }
                } catch (Exception unused) {
                }
                C16743d.this.f124738b.reqFailed(c16309bM111942b);
            }
        }
    };

    /* JADX INFO: renamed from: com.mbridge.msdk.newreward.function.command.receiver.concretereceiver.d$a */
    /* JADX INFO: loaded from: classes3.dex */
    private final class a implements InterfaceC16657b {

        /* JADX INFO: renamed from: b */
        private final C16726b f124755b;

        /* JADX INFO: renamed from: c */
        private final Map f124756c;

        public a(C16726b c16726b, Map map) {
            this.f124755b = c16726b;
            this.f124756c = map;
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
        private void m114078a(C16686b c16686b) {
            try {
                if (c16686b.m113863a() > 0) {
                    HashMap map = new HashMap();
                    map.put(AbstractC16378b.JSON_KEY_SECOND_REQUEST_INDEX, c16686b.m113863a() + "");
                    map.put("invalid_ad_ids", C16743d.this.f124740d.m113712b());
                    this.f124756c.put("params_ext_map_key", map);
                    this.f124755b.m113992a(this.f124756c);
                    int iM113863a = c16686b.m113863a();
                    int iM113871b = c16686b.m113871b();
                    int filterCallBackState = (c16686b.m113856E() == null || c16686b.m113856E().isEmpty()) ? 0 : c16686b.m113856E().get(0).getFilterCallBackState();
                    C16743d c16743d = C16743d.this;
                    C16727c c16727c = c16743d.f124739c;
                    C16673e c16673e = c16743d.f124740d;
                    c16727c.m114000a(c16673e, EnumC16730f.REPORT_LOAD_V3_START, c16727c.m113995a("auto_load", Integer.valueOf(c16673e.m113664I() ? 2 : 1), "hst", C16431d.m112589f().m112590a(C16743d.this.f124740d.m113665J()), AbstractC16378b.JSON_KEY_SECOND_REQUEST_INDEX, Integer.valueOf(iM113863a), AbstractC16378b.JSON_KEY_SECOND_SHOW_INDEX, Integer.valueOf(iM113871b), CampaignEx.KEY_SECOND_REQUEST_CALLBACK_STATE, Integer.valueOf(filterCallBackState)));
                    C16726b c16726b = new C16726b();
                    c16726b.m113990a(this.f124755b);
                    C16743d.this.f124751o = true;
                    C16743d c16743d2 = C16743d.this;
                    c16743d2.f124737a.mo113986a(c16726b, c16743d2.new b(c16726b, this.f124756c));
                }
            } catch (Exception unused) {
            }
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
        @Override // com.mbridge.msdk.newreward.p288a.p290b.InterfaceC16657b
        public final void reqFailed(C16309b c16309b) {
            C16743d c16743d = C16743d.this;
            C16736e c16736e = new C16736e(c16309b, c16743d.f124740d, c16743d.f124739c, 1);
            if (C16743d.this.f124741e.m114052a(c16736e)) {
                C16743d.this.f124741e.m114051a(c16736e, this);
                return;
            }
            C16671a.m113630a().m113631a(C16743d.this.f124743g);
            C16671a.m113630a().m113631a(C16743d.this.f124742f);
            if (C16743d.this.f124746j) {
                return;
            }
            C16743d.this.f124746j = true;
            try {
                C16743d c16743d2 = C16743d.this;
                C16727c c16727c = c16743d2.f124739c;
                C16673e c16673e = c16743d2.f124740d;
                c16727c.m114000a(c16673e, EnumC16730f.REPORT_LOAD_V3_RES_FAIL, c16727c.m113995a("auto_load", Integer.valueOf(c16673e.m113664I() ? 2 : 1), "result", Integer.valueOf(c16309b.m111969m() ? 1 : 2), "code", Integer.valueOf(c16309b.m111965i()), "reason", c16309b.m111952b(), "timeout", Integer.valueOf(C16743d.this.f124740d.m113671P()), "hst", c16309b.m111966j(), "err_desc", c16309b.m111968l(), AbstractC16378b.JSON_KEY_SECOND_REQUEST_INDEX, 0, AbstractC16378b.JSON_KEY_SECOND_SHOW_INDEX, 0, CampaignEx.KEY_SECOND_REQUEST_CALLBACK_STATE, 0));
            } catch (Exception e3) {
                e3.printStackTrace();
            }
            ((MBridgeOffsetManager) C16743d.this.f124739c.m113994a((Object) null, EnumC16730f.CREATE_OFFSET)).resetOffset();
            if (c16309b != null) {
                try {
                    if (c16309b.m111944a("campaign_request_error_type") != null) {
                        C16768c.m114128a().m114130b().m114115a(C16743d.this.f124740d.m113738h(), C16743d.this.f124740d.m113658C(), C16743d.this.f124740d.m113663H(), C16743d.this.f124740d.m113662G(), ((Integer) c16309b.m111944a("campaign_request_error_type")).intValue());
                    }
                } catch (Exception unused) {
                }
            }
            C16743d.this.f124738b.reqFailed(c16309b);
        }

        /* JADX WARN: Code duplicated, block: B:16:0x0060  */
        /* JADX WARN: Code duplicated, block: B:17:0x0062  */
        /* JADX WARN: Code duplicated, block: B:20:0x0089  */
        /* JADX WARN: Code duplicated, block: B:21:0x008e  */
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
        @Override // com.mbridge.msdk.newreward.p288a.p290b.InterfaceC16657b
        public final void reqSuccessful(Object obj) {
            int iM113863a;
            int iM113871b;
            int filterCallBackState;
            C16673e c16673e;
            int i3;
            String strM113861J;
            C16671a.m113630a().m113631a(C16743d.this.f124743g);
            if (C16743d.this.f124746j) {
                return;
            }
            C16743d.this.f124746j = true;
            C16686b c16686b = (C16686b) obj;
            try {
                if (c16686b != null) {
                    iM113863a = c16686b.m113863a();
                    iM113871b = c16686b.m113871b();
                    if (c16686b.m113856E() != null && !c16686b.m113856E().isEmpty()) {
                        filterCallBackState = c16686b.m113856E().get(0).getFilterCallBackState();
                    }
                    C16743d c16743d = C16743d.this;
                    C16727c c16727c = c16743d.f124739c;
                    c16673e = c16743d.f124740d;
                    EnumC16730f enumC16730f = EnumC16730f.REPORT_LOAD_V3_RES_SUCCESS;
                    if (c16673e.m113664I()) {
                        i3 = 2;
                    } else {
                        i3 = 1;
                    }
                    Integer numValueOf = Integer.valueOf(i3);
                    Integer numValueOf2 = Integer.valueOf(C16743d.this.f124740d.m113671P());
                    Integer numValueOf3 = Integer.valueOf(iM113863a);
                    Integer numValueOf4 = Integer.valueOf(iM113871b);
                    Integer numValueOf5 = Integer.valueOf(filterCallBackState);
                    if (c16686b != null) {
                        strM113861J = c16686b.m113861J();
                    } else {
                        strM113861J = "";
                    }
                    c16727c.m114000a(c16673e, enumC16730f, c16727c.m113995a("metrics_data", c16686b, "auto_load", numValueOf, "result", 1, "cache", 2, "timeout", numValueOf2, AbstractC16378b.JSON_KEY_SECOND_REQUEST_INDEX, numValueOf3, AbstractC16378b.JSON_KEY_SECOND_SHOW_INDEX, numValueOf4, CampaignEx.KEY_SECOND_REQUEST_CALLBACK_STATE, numValueOf5, "hst", strM113861J));
                    ((MBridgeOffsetManager) C16743d.this.f124739c.m113994a((Object) null, EnumC16730f.CREATE_OFFSET)).increaseOffset(c16686b.m113914u().size());
                    C16743d c16743d2 = C16743d.this;
                    C16727c c16727c2 = c16743d2.f124739c;
                    c16727c2.m114013e(c16727c2.m113995a("adapter_model", c16743d2.f124740d, "campaign", c16686b));
                    C16743d c16743d3 = C16743d.this;
                    C16727c c16727c3 = c16743d3.f124739c;
                    c16727c3.m114007c(c16727c3.m113995a("adapter_model", c16743d3.f124740d, "campaign", c16686b));
                    C16743d c16743d4 = C16743d.this;
                    c16743d4.f124738b.reqSuccessful(c16743d4.f124739c.m113995a("type", 1, "object", c16686b));
                    this.f124755b.m113991a(EnumC16730f.REQ_DOWN_CAMPAIGN);
                    this.f124756c.put("campaign", c16686b);
                    this.f124755b.m113992a(this.f124756c);
                    C16743d c16743d5 = C16743d.this;
                    c16743d5.f124737a.mo113986a(this.f124755b, new c());
                }
                iM113863a = 0;
                iM113871b = 0;
                C16743d c16743d6 = C16743d.this;
                C16727c c16727c4 = c16743d6.f124739c;
                c16727c4.m114007c(c16727c4.m113995a("adapter_model", c16743d6.f124740d, "campaign", c16686b));
            } catch (MBridgeError e3) {
                C16671a.m113630a().m113631a(C16743d.this.f124742f);
                if (e3.getErrorMessage().contains("APP ALREADY INSTALLED")) {
                    C16768c.m114128a().m114130b().m114115a(c16686b.m113877c(), c16686b.m113881d(), c16686b.m113885e(), c16686b.m113892g(), 403);
                    m114078a(c16686b);
                    C16743d.this.f124738b.reqFailed(C16308a.m111938a(e3.getErrorCode(), 880021, "errorCode: 3507 errorMessage: data load failed, errorMsg is " + e3.getErrorMessage()));
                    return;
                }
                if (!e3.getErrorMessage().contains("FILTER BUT CALLBACK SUCCEED")) {
                    C16768c.m114128a().m114130b().m114115a(c16686b.m113877c(), c16686b.m113881d(), c16686b.m113885e(), c16686b.m113892g(), 403);
                    C16743d.this.f124738b.reqFailed(C16308a.m111938a(e3.getErrorCode(), 880003, "errorCode: 3507 errorMessage: data load failed, errorMsg is " + e3.getErrorMessage()));
                    return;
                }
                m114078a(c16686b);
            }
            filterCallBackState = 0;
            C16743d c16743d7 = C16743d.this;
            C16727c c16727c5 = c16743d7.f124739c;
            c16673e = c16743d7.f124740d;
            EnumC16730f enumC16730f2 = EnumC16730f.REPORT_LOAD_V3_RES_SUCCESS;
            if (c16673e.m113664I()) {
                i3 = 2;
            } else {
                i3 = 1;
            }
            Integer numValueOf6 = Integer.valueOf(i3);
            Integer numValueOf7 = Integer.valueOf(C16743d.this.f124740d.m113671P());
            Integer numValueOf8 = Integer.valueOf(iM113863a);
            Integer numValueOf9 = Integer.valueOf(iM113871b);
            Integer numValueOf10 = Integer.valueOf(filterCallBackState);
            if (c16686b != null) {
                strM113861J = c16686b.m113861J();
            } else {
                strM113861J = "";
            }
            c16727c5.m114000a(c16673e, enumC16730f2, c16727c5.m113995a("metrics_data", c16686b, "auto_load", numValueOf6, "result", 1, "cache", 2, "timeout", numValueOf7, AbstractC16378b.JSON_KEY_SECOND_REQUEST_INDEX, numValueOf8, AbstractC16378b.JSON_KEY_SECOND_SHOW_INDEX, numValueOf9, CampaignEx.KEY_SECOND_REQUEST_CALLBACK_STATE, numValueOf10, "hst", strM113861J));
            ((MBridgeOffsetManager) C16743d.this.f124739c.m113994a((Object) null, EnumC16730f.CREATE_OFFSET)).increaseOffset(c16686b.m113914u().size());
            C16743d c16743d8 = C16743d.this;
            C16727c c16727c6 = c16743d8.f124739c;
            c16727c6.m114013e(c16727c6.m113995a("adapter_model", c16743d8.f124740d, "campaign", c16686b));
            C16743d c16743d9 = C16743d.this;
            c16743d9.f124738b.reqSuccessful(c16743d9.f124739c.m113995a("type", 1, "object", c16686b));
            this.f124755b.m113991a(EnumC16730f.REQ_DOWN_CAMPAIGN);
            this.f124756c.put("campaign", c16686b);
            this.f124755b.m113992a(this.f124756c);
            C16743d c16743d10 = C16743d.this;
            c16743d10.f124737a.mo113986a(this.f124755b, new c());
        }
    }

    /* JADX INFO: renamed from: com.mbridge.msdk.newreward.function.command.receiver.concretereceiver.d$b */
    /* JADX INFO: loaded from: classes10.dex */
    private final class b implements InterfaceC16657b {

        /* JADX INFO: renamed from: b */
        private final C16726b f124758b;

        /* JADX INFO: renamed from: c */
        private final Map f124759c;

        public b(C16726b c16726b, Map map) {
            this.f124758b = c16726b;
            this.f124759c = map;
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
        @Override // com.mbridge.msdk.newreward.p288a.p290b.InterfaceC16657b
        public final void reqFailed(C16309b c16309b) {
            C16743d c16743d = C16743d.this;
            C16736e c16736e = new C16736e(c16309b, c16743d.f124740d, c16743d.f124739c, 1);
            if (C16743d.this.f124741e.m114052a(c16736e)) {
                C16743d.this.f124741e.m114051a(c16736e, this);
                return;
            }
            C16671a.m113630a().m113631a(C16743d.this.f124743g);
            C16671a.m113630a().m113631a(C16743d.this.f124742f);
            if (C16743d.this.f124747k) {
                return;
            }
            C16743d.this.f124747k = true;
            try {
                C16743d c16743d2 = C16743d.this;
                C16727c c16727c = c16743d2.f124739c;
                C16673e c16673e = c16743d2.f124740d;
                c16727c.m114000a(c16673e, EnumC16730f.REPORT_LOAD_V3_RES_FAIL, c16727c.m113995a("auto_load", Integer.valueOf(c16673e.m113664I() ? 2 : 1), "result", Integer.valueOf(c16309b.m111969m() ? 1 : 2), "code", Integer.valueOf(c16309b.m111965i()), "reason", c16309b.m111952b(), "timeout", Integer.valueOf(C16743d.this.f124740d.m113671P()), "hst", c16309b.m111966j(), "err_desc", c16309b.m111968l(), AbstractC16378b.JSON_KEY_SECOND_REQUEST_INDEX, 0, AbstractC16378b.JSON_KEY_SECOND_SHOW_INDEX, 0, CampaignEx.KEY_SECOND_REQUEST_CALLBACK_STATE, 0));
            } catch (Exception e3) {
                e3.printStackTrace();
            }
            ((MBridgeOffsetManager) C16743d.this.f124739c.m113994a((Object) null, EnumC16730f.CREATE_OFFSET)).resetOffset();
            C16743d.m114068a(C16743d.this, c16309b, true, null);
        }

        /* JADX WARN: Code duplicated, block: B:16:0x0060  */
        /* JADX WARN: Code duplicated, block: B:17:0x0062  */
        /* JADX WARN: Code duplicated, block: B:20:0x007d  */
        /* JADX WARN: Code duplicated, block: B:21:0x0082  */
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
        @Override // com.mbridge.msdk.newreward.p288a.p290b.InterfaceC16657b
        public final void reqSuccessful(Object obj) {
            int iM113863a;
            int iM113871b;
            int filterCallBackState;
            C16673e c16673e;
            int i3;
            String strM113861J;
            C16309b c16309bM111938a;
            C16671a.m113630a().m113631a(C16743d.this.f124743g);
            if (C16743d.this.f124747k) {
                return;
            }
            C16743d.this.f124747k = true;
            C16686b c16686b = (C16686b) obj;
            try {
                if (c16686b != null) {
                    iM113863a = c16686b.m113863a();
                    iM113871b = c16686b.m113871b();
                    if (c16686b.m113856E() != null && !c16686b.m113856E().isEmpty()) {
                        filterCallBackState = c16686b.m113856E().get(0).getFilterCallBackState();
                    }
                    C16743d c16743d = C16743d.this;
                    C16727c c16727c = c16743d.f124739c;
                    c16673e = c16743d.f124740d;
                    EnumC16730f enumC16730f = EnumC16730f.REPORT_LOAD_V3_RES_SUCCESS;
                    if (c16673e.m113664I()) {
                        i3 = 2;
                    } else {
                        i3 = 1;
                    }
                    Integer numValueOf = Integer.valueOf(i3);
                    Integer numValueOf2 = Integer.valueOf(C16743d.this.f124740d.m113671P());
                    if (c16686b != null) {
                        strM113861J = c16686b.m113861J();
                    } else {
                        strM113861J = "";
                    }
                    c16727c.m114000a(c16673e, enumC16730f, c16727c.m113995a("metrics_data", c16686b, "auto_load", numValueOf, "result", 1, "cache", 2, "timeout", numValueOf2, "hst", strM113861J, AbstractC16378b.JSON_KEY_SECOND_REQUEST_INDEX, Integer.valueOf(iM113863a), AbstractC16378b.JSON_KEY_SECOND_SHOW_INDEX, Integer.valueOf(iM113871b), CampaignEx.KEY_SECOND_REQUEST_CALLBACK_STATE, Integer.valueOf(filterCallBackState)));
                    ((MBridgeOffsetManager) C16743d.this.f124739c.m113994a((Object) null, EnumC16730f.CREATE_OFFSET)).increaseOffset(c16686b.m113914u().size());
                    C16743d c16743d2 = C16743d.this;
                    C16727c c16727c2 = c16743d2.f124739c;
                    c16727c2.m114013e(c16727c2.m113995a("adapter_model", c16743d2.f124740d, "campaign", c16686b));
                    C16743d c16743d3 = C16743d.this;
                    C16727c c16727c3 = c16743d3.f124739c;
                    c16727c3.m114010d(c16727c3.m113995a("adapter_model", c16743d3.f124740d, "campaign", c16686b));
                    C16743d c16743d4 = C16743d.this;
                    c16743d4.f124738b.reqSuccessful(c16743d4.f124739c.m113995a("type", 1, "object", c16686b));
                    this.f124758b.m113991a(EnumC16730f.REQ_DOWN_CAMPAIGN);
                    this.f124759c.put("campaign", c16686b);
                    this.f124758b.m113992a(this.f124759c);
                    C16743d c16743d5 = C16743d.this;
                    c16743d5.f124737a.mo113986a(this.f124758b, c16743d5.new d(c16686b));
                    return;
                }
                iM113863a = 0;
                iM113871b = 0;
                C16743d c16743d6 = C16743d.this;
                C16727c c16727c4 = c16743d6.f124739c;
                c16727c4.m114010d(c16727c4.m113995a("adapter_model", c16743d6.f124740d, "campaign", c16686b));
                C16743d c16743d7 = C16743d.this;
                c16743d7.f124738b.reqSuccessful(c16743d7.f124739c.m113995a("type", 1, "object", c16686b));
                this.f124758b.m113991a(EnumC16730f.REQ_DOWN_CAMPAIGN);
                this.f124759c.put("campaign", c16686b);
                this.f124758b.m113992a(this.f124759c);
                C16743d c16743d8 = C16743d.this;
                c16743d8.f124737a.mo113986a(this.f124758b, c16743d8.new d(c16686b));
                return;
            } catch (MBridgeError e3) {
                C16671a.m113630a().m113631a(C16743d.this.f124742f);
                C16768c.m114128a().m114130b().m114115a(c16686b.m113877c(), c16686b.m113881d(), c16686b.m113885e(), c16686b.m113892g(), 403);
                if (e3.getErrorMessage().contains("APP ALREADY INSTALLED")) {
                    c16309bM111938a = C16308a.m111938a(e3.getErrorCode(), 880021, "errorCode: 3507 errorMessage: data load failed, errorMsg is " + e3.getErrorMessage());
                } else {
                    c16309bM111938a = C16308a.m111938a(e3.getErrorCode(), 880003, "errorCode: 3507 errorMessage: data load failed, errorMsg is " + e3.getErrorMessage());
                }
                C16743d.this.f124738b.reqFailed(c16309bM111938a);
                return;
            }
            filterCallBackState = 0;
            C16743d c16743d9 = C16743d.this;
            C16727c c16727c5 = c16743d9.f124739c;
            c16673e = c16743d9.f124740d;
            EnumC16730f enumC16730f2 = EnumC16730f.REPORT_LOAD_V3_RES_SUCCESS;
            if (c16673e.m113664I()) {
                i3 = 2;
            } else {
                i3 = 1;
            }
            Integer numValueOf3 = Integer.valueOf(i3);
            Integer numValueOf4 = Integer.valueOf(C16743d.this.f124740d.m113671P());
            if (c16686b != null) {
                strM113861J = c16686b.m113861J();
            } else {
                strM113861J = "";
            }
            c16727c5.m114000a(c16673e, enumC16730f2, c16727c5.m113995a("metrics_data", c16686b, "auto_load", numValueOf3, "result", 1, "cache", 2, "timeout", numValueOf4, "hst", strM113861J, AbstractC16378b.JSON_KEY_SECOND_REQUEST_INDEX, Integer.valueOf(iM113863a), AbstractC16378b.JSON_KEY_SECOND_SHOW_INDEX, Integer.valueOf(iM113871b), CampaignEx.KEY_SECOND_REQUEST_CALLBACK_STATE, Integer.valueOf(filterCallBackState)));
            ((MBridgeOffsetManager) C16743d.this.f124739c.m113994a((Object) null, EnumC16730f.CREATE_OFFSET)).increaseOffset(c16686b.m113914u().size());
            C16743d c16743d10 = C16743d.this;
            C16727c c16727c6 = c16743d10.f124739c;
            c16727c6.m114013e(c16727c6.m113995a("adapter_model", c16743d10.f124740d, "campaign", c16686b));
        }
    }

    /* JADX INFO: renamed from: com.mbridge.msdk.newreward.function.command.receiver.concretereceiver.d$c */
    /* JADX INFO: loaded from: classes12.dex */
    private class c implements InterfaceC16657b {
        private c() {
        }

        @Override // com.mbridge.msdk.newreward.p288a.p290b.InterfaceC16657b
        public final void reqFailed(C16309b c16309b) {
            C16743d c16743d = C16743d.this;
            C16736e c16736e = new C16736e(c16309b, c16743d.f124740d, c16743d.f124739c, 2);
            C16734c c16734c = C16743d.this.f124741e;
            if (c16734c == null || !c16734c.m114052a(c16736e)) {
                C16743d.m114068a(C16743d.this, c16309b, false, null);
            } else {
                C16743d.this.f124741e.m114051a(c16736e, this);
            }
        }

        @Override // com.mbridge.msdk.newreward.p288a.p290b.InterfaceC16657b
        public final void reqSuccessful(Object obj) {
            C16743d.this.f124752p.removeMessages(1);
            C16671a.m113630a().m113631a(C16743d.this.f124742f);
            C16743d c16743d = C16743d.this;
            c16743d.f124738b.reqSuccessful(c16743d.f124739c.m113995a("type", 2, "object", obj));
        }
    }

    /* JADX INFO: renamed from: com.mbridge.msdk.newreward.function.command.receiver.concretereceiver.d$d */
    /* JADX INFO: loaded from: classes8.dex */
    private class d implements InterfaceC16657b {

        /* JADX INFO: renamed from: b */
        private C16686b f124762b;

        public d(C16686b c16686b) {
            this.f124762b = c16686b;
        }

        @Override // com.mbridge.msdk.newreward.p288a.p290b.InterfaceC16657b
        public final void reqFailed(C16309b c16309b) {
            C16743d c16743d = C16743d.this;
            C16736e c16736e = new C16736e(c16309b, c16743d.f124740d, c16743d.f124739c, 2);
            C16734c c16734c = C16743d.this.f124741e;
            if (c16734c == null || !c16734c.m114052a(c16736e)) {
                C16743d.m114068a(C16743d.this, c16309b, false, this.f124762b);
            } else {
                C16743d.this.f124741e.m114051a(c16736e, this);
            }
        }

        @Override // com.mbridge.msdk.newreward.p288a.p290b.InterfaceC16657b
        public final void reqSuccessful(Object obj) {
            C16743d.this.f124752p.removeMessages(1);
            C16686b c16686b = this.f124762b;
            if (c16686b != null && c16686b.m113863a() == 0) {
                this.f124762b.m113878c(3);
                C16743d.this.f124740d.m113659D().m114135a(this.f124762b);
                C16768c.m114128a().m114130b().m114120a(this.f124762b);
            }
            C16671a.m113630a().m113631a(C16743d.this.f124742f);
            C16743d c16743d = C16743d.this;
            c16743d.f124738b.reqSuccessful(c16743d.f124739c.m113995a("type", 2, "object", obj));
        }
    }

    /* JADX INFO: renamed from: a */
    private String m114066a() {
        StringBuilder sb = new StringBuilder();
        try {
            C16673e c16673e = this.f124740d;
            if (c16673e != null && c16673e.m113659D() != null) {
                C16686b c16686bM114137b = this.f124740d.m113659D().m114137b();
                if (c16686bM114137b == null || c16686bM114137b.m113914u() == null || c16686bM114137b.m113914u().size() <= 0) {
                    sb.append(" load timeout ");
                } else {
                    for (C16685a c16685a : c16686bM114137b.m113914u()) {
                        if (c16685a != null) {
                            C16709n c16709nM113843d = c16685a.m113843d();
                            if (c16709nM113843d != null && !c16709nM113843d.mo113961d()) {
                                sb.append(" video timeout ");
                            }
                            AbstractC16699d<?> abstractC16699dM113841c = c16685a.m113841c();
                            if (abstractC16699dM113841c != null && !abstractC16699dM113841c.mo113961d()) {
                                sb.append(" video_template timeout ");
                            }
                            AbstractC16699d<?> abstractC16699dM113845f = c16685a.m113845f();
                            if (abstractC16699dM113845f != null && !abstractC16699dM113845f.mo113961d()) {
                                sb.append(" ec_template timeout ");
                            }
                        }
                    }
                }
            }
        } catch (Exception e3) {
            if (MBridgeConstans.DEBUG) {
                e3.printStackTrace();
            }
        }
        return sb.toString();
    }

    /* JADX INFO: renamed from: a */
    static /* synthetic */ void m114068a(C16743d c16743d, C16309b c16309b, boolean z2, C16686b c16686b) {
        C16673e c16673e = c16743d.f124740d;
        if (c16673e != null && c16673e.m113659D() != null && c16743d.f124740d.m113659D().m114137b() != null && c16743d.f124740d.m113659D().m114137b().m113863a() != 0 && c16743d.f124751o) {
            if (!c16743d.f124752p.hasMessages(1)) {
                Message messageObtainMessage = c16743d.f124752p.obtainMessage(1);
                messageObtainMessage.obj = c16309b;
                messageObtainMessage.arg1 = z2 ? 1 : 2;
                c16743d.f124752p.sendMessageDelayed(messageObtainMessage, ChunkedTrackBlacklistUtil.DEFAULT_TRACK_BLACKLIST_MS);
                return;
            }
        }
        if (!z2) {
            if (c16686b != null && c16686b.m113863a() == 0) {
                c16743d.f124740d.m113659D().m114135a(c16686b);
                C16768c.m114128a().m114130b().m114120a(c16686b);
            }
            C16671a.m113630a().m113631a(c16743d.f124742f);
            C16768c.m114128a().m114130b().m114115a(c16743d.f124740d.m113738h(), c16743d.f124740d.m113658C(), c16743d.f124740d.m113663H(), c16743d.f124740d.m113662G(), 404);
        } else if (c16309b != null) {
            try {
                if (c16309b.m111944a("campaign_request_error_type") != null) {
                    C16768c.m114128a().m114130b().m114115a(c16743d.f124740d.m113738h(), c16743d.f124740d.m113658C(), c16743d.f124740d.m113663H(), c16743d.f124740d.m113662G(), ((Integer) c16309b.m111944a("campaign_request_error_type")).intValue());
                }
            } catch (Exception unused) {
            }
        }
        c16743d.f124738b.reqFailed(c16309b);
    }

    /* JADX INFO: renamed from: b */
    private int m114070b() {
        C16774f c16774fM113764x;
        C17519c c17519cM114171b;
        try {
            C16673e c16673e = this.f124740d;
            return (c16673e == null || (c16774fM113764x = c16673e.m113764x()) == null || (c17519cM114171b = c16774fM113764x.m114171b()) == null) ? MBridgeCommon.DEFAULT_LOAD_TIMEOUT : c17519cM114171b.m115816F() * 1000;
        } catch (Exception unused) {
            return MBridgeCommon.DEFAULT_LOAD_TIMEOUT;
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m114077a(C16723a c16723a) {
        this.f124737a = c16723a;
        this.f124741e = new C16734c(c16723a);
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
    @Override // com.mbridge.msdk.newreward.function.command.receiver.InterfaceC16731a
    /* JADX INFO: renamed from: a */
    public final void mo114030a(C16726b c16726b, InterfaceC16657b interfaceC16657b) {
        try {
            this.f124738b = interfaceC16657b;
            int iM114070b = m114070b();
            C16671a.m113630a().m113632a(this.f124742f, iM114070b, this);
            c16726b.m113991a(EnumC16730f.REQ_CAMPAIGN);
            Map map = (Map) c16726b.m113993b();
            this.f124745i = map;
            this.f124739c = (C16727c) map.get("command_manager");
            C16673e c16673e = (C16673e) this.f124745i.get("adapter_model");
            this.f124740d = c16673e;
            c16673e.m113736g(iM114070b);
            C16727c c16727c = this.f124739c;
            C16673e c16673e2 = this.f124740d;
            c16727c.m114000a(c16673e2, EnumC16730f.REPORT_LOAD_V3_START, c16727c.m113995a("auto_load", Integer.valueOf(c16673e2.m113664I() ? 2 : 1), "hst", C16431d.m112589f().m112590a(this.f124740d.m113665J()), AbstractC16378b.JSON_KEY_SECOND_REQUEST_INDEX, 0, AbstractC16378b.JSON_KEY_SECOND_SHOW_INDEX, 0, CampaignEx.KEY_SECOND_REQUEST_CALLBACK_STATE, 0));
            this.f124737a.mo113986a(c16726b, new a(c16726b, this.f124745i));
            long jM112987a = C16491ah.m112977a().m112987a(MBridgeCommon.SettingConfig.KEY_SETTING_CONFIG_RETRY_STRATEGY, MBridgeCommon.SettingConfig.KEY_SETTING_CONFIG_RETRY_STRATEGY_CAMPAIGN_RETRY_TIMEOUT, 0);
            this.f124744h = jM112987a;
            if (jM112987a > 0) {
                C16671a.m113630a().m113632a(this.f124743g, this.f124744h, this);
            }
            C16768c.m114128a().m114130b().m114117a(this.f124740d.m113738h(), this.f124740d.m113658C(), this.f124740d.m113663H(), this.f124740d.m113662G(), !TextUtils.isEmpty(this.f124740d.m113665J()), this.f124740d.m113665J(), this.f124740d.m113675T());
        } catch (Exception e3) {
            C16489af.m112968b("LoadControllerReceiver", "action", e3);
            if (this.f124740d != null) {
                C16768c.m114128a().m114130b().m114115a(this.f124740d.m113738h(), this.f124740d.m113658C(), this.f124740d.m113663H(), this.f124740d.m113662G(), 8);
            }
            C16671a.m113630a().m113631a(this.f124743g);
            C16671a.m113630a().m113631a(this.f124742f);
            if (interfaceC16657b != null) {
                interfaceC16657b.reqFailed(new C16309b(880020, e3.getMessage()));
            }
        }
    }

    @Override // com.mbridge.msdk.newreward.p288a.p291c.C16671a.a
    /* JADX INFO: renamed from: a */
    public final void mo113633a(String str, long j3) {
        if (TextUtils.equals(str, this.f124742f)) {
            C16768c.m114128a().m114130b().m114115a(this.f124740d.m113738h(), this.f124740d.m113658C(), this.f124740d.m113663H(), this.f124740d.m113662G(), 405);
            String strM114066a = m114066a();
            this.f124738b.reqFailed(new C16309b(880010, "errorCode: 3401 errorMessage: " + strM114066a));
            return;
        }
        if (!TextUtils.equals(str, this.f124743g) || this.f124741e == null) {
            return;
        }
        C16736e c16736e = new C16736e(null, this.f124740d, this.f124739c, 3);
        C16726b c16726b = new C16726b();
        c16726b.m113991a(EnumC16730f.REQ_CAMPAIGN);
        C16727c c16727c = this.f124739c;
        c16726b.m113992a(c16727c.m113995a("adapter_model", this.f124740d, "command_manager", c16727c));
        this.f124741e.m114051a(c16736e, new a(c16726b, this.f124745i));
    }
}
