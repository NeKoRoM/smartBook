package com.mbridge.msdk.newreward.function.command.receiver.concretereceiver;

import android.text.TextUtils;
import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.foundation.controller.C16315c;
import com.mbridge.msdk.foundation.p249c.C16308a;
import com.mbridge.msdk.foundation.p249c.C16309b;
import com.mbridge.msdk.foundation.p252db.C16329g;
import com.mbridge.msdk.foundation.p252db.C16331i;
import com.mbridge.msdk.foundation.same.p254a.C16395b;
import com.mbridge.msdk.newreward.function.command.C16726b;
import com.mbridge.msdk.newreward.function.command.C16727c;
import com.mbridge.msdk.newreward.function.command.EnumC16730f;
import com.mbridge.msdk.newreward.function.command.receiver.InterfaceC16731a;
import com.mbridge.msdk.newreward.function.common.MBridgeDailyPlayModel;
import com.mbridge.msdk.newreward.function.common.MBridgeError;
import com.mbridge.msdk.newreward.function.p303e.C16774f;
import com.mbridge.msdk.newreward.p288a.C16673e;
import com.mbridge.msdk.newreward.p288a.p290b.InterfaceC16657b;
import com.mbridge.msdk.system.AbstractC17065a;
import com.mbridge.msdk.videocommon.p342d.C17519c;
import java.util.HashMap;
import java.util.Map;
import java.util.Queue;

/* JADX INFO: renamed from: com.mbridge.msdk.newreward.function.command.receiver.concretereceiver.e */
/* JADX INFO: loaded from: classes5.dex */
public final class C16744e implements InterfaceC16731a {

    /* JADX INFO: renamed from: a */
    C16673e f124763a;

    /* JADX INFO: renamed from: b */
    C16727c f124764b;

    @Override // com.mbridge.msdk.newreward.function.command.receiver.InterfaceC16731a
    /* JADX INFO: renamed from: a */
    public final void mo114030a(C16726b c16726b, InterfaceC16657b interfaceC16657b) {
        C16774f c16774fM113764x;
        C17519c c17519cM114171b;
        Queue<Integer> queueM115812B;
        Integer numPoll;
        try {
            Map map = (Map) c16726b.m113993b();
            this.f124763a = (C16673e) map.get("adapter_model");
            this.f124764b = (C16727c) map.get("command_manager");
            try {
                Map<String, Long> map2 = C16395b.f123116k;
                if (map2 != null && map2.size() > 0) {
                    C16395b.f123116k.clear();
                }
            } catch (Exception e3) {
                if (MBridgeConstans.DEBUG) {
                    e3.printStackTrace();
                }
            }
            try {
                C16331i.m112197a(C16329g.m112189a(C16315c.m112030m().m111984c())).m112200a(this.f124763a.m113663H());
            } catch (Exception e4) {
                if (MBridgeConstans.DEBUG) {
                    e4.printStackTrace();
                }
            }
            try {
                C16673e c16673e = this.f124763a;
                if (c16673e.m113656A() == 2 && TextUtils.isEmpty(c16673e.m113665J())) {
                    C16309b c16309bM111942b = C16308a.m111942b(880035, "errorCode: 3507 errorMessage: data load failed, errorMsg is bidToken null");
                    throw new MBridgeError(c16309bM111942b.m111943a(), c16309bM111942b.m111952b());
                }
                if (AbstractC17065a.map == null) {
                    C16309b c16309bM111942b2 = C16308a.m111942b(880001, "errorCode: 3507 errorMessage: data load failed, errorMsg is not init sdk");
                    throw new MBridgeError(c16309bM111942b2.m111943a(), c16309bM111942b2.m111952b());
                }
                if (((MBridgeDailyPlayModel) this.f124764b.m113994a(new HashMap(), EnumC16730f.CREATE_DAILY)).isOverDailyCap()) {
                    interfaceC16657b.reqFailed(new C16309b(880019));
                    return;
                }
                C16673e c16673e2 = this.f124763a;
                c16673e2.m113730f((c16673e2 == null || (c16774fM113764x = c16673e2.m113764x()) == null || (c17519cM114171b = c16774fM113764x.m114171b()) == null || (queueM115812B = c17519cM114171b.m115812B()) == null || queueM115812B.size() == 0 || (numPoll = queueM115812B.poll()) == null) ? 25000 : numPoll.intValue() * 1000);
                interfaceC16657b.reqSuccessful(null);
            } catch (MBridgeError e5) {
                interfaceC16657b.reqFailed(new C16309b(e5.getErrorCode(), e5.getErrorMessage()));
            }
        } catch (Exception e6) {
            interfaceC16657b.reqFailed(new C16309b(880020, e6.getMessage()));
        }
    }
}
