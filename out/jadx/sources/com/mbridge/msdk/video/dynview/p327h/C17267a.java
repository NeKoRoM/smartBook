package com.mbridge.msdk.video.dynview.p327h;

import android.content.Context;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.mbridge.msdk.dycreator.wrapper.DyAdType;
import com.mbridge.msdk.dycreator.wrapper.DyOption;
import com.mbridge.msdk.dycreator.wrapper.DynamicViewCreator;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.foundation.tools.C16489af;
import com.mbridge.msdk.foundation.tools.C16526x;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import com.mbridge.msdk.video.dynview.C17247a;
import com.mbridge.msdk.video.dynview.C17252c;
import com.mbridge.msdk.video.dynview.p320b.C17250a;
import com.mbridge.msdk.video.dynview.p320b.C17251b;
import com.mbridge.msdk.video.dynview.p321c.EnumC17253a;
import com.mbridge.msdk.video.dynview.p323e.InterfaceC17259e;
import com.mbridge.msdk.video.dynview.p323e.InterfaceC17262h;
import com.mbridge.msdk.video.dynview.p332j.C17276c;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: renamed from: com.mbridge.msdk.video.dynview.h.a */
/* JADX INFO: loaded from: classes3.dex */
public final class C17267a {

    /* JADX INFO: renamed from: a */
    private static boolean f126109a;

    public C17267a() {
    }

    public C17267a(Context context, List<CampaignEx> list, InterfaceC17262h interfaceC17262h, Map<String, Object> map) {
        m115204a(new C17276c().m115271a(context, list), interfaceC17262h, map);
    }

    public C17267a(C17252c c17252c, InterfaceC17262h interfaceC17262h, Map<String, Object> map) {
        m115204a(c17252c, interfaceC17262h, map);
    }

    /* JADX INFO: renamed from: a */
    private void m115204a(C17252c c17252c, final InterfaceC17262h interfaceC17262h, Map<String, Object> map) {
        View viewInflate;
        if (interfaceC17262h == null) {
            return;
        }
        if (c17252c == null) {
            interfaceC17262h.viewInflaterFail(EnumC17253a.NOT_FOUND_VIEWOPTION);
            return;
        }
        if (c17252c.m115117a() == null) {
            interfaceC17262h.viewInflaterFail(EnumC17253a.NOT_FOUND_CONTEXT);
            return;
        }
        if (TextUtils.isEmpty(c17252c.m115118b())) {
            interfaceC17262h.viewInflaterFail(EnumC17253a.NOT_FOUND_LAYOUTNAME);
            return;
        }
        try {
            if (c17252c.m115128l() != null) {
                viewInflate = DynamicViewCreator.getInstance().createDynamicView(new DyOption.Builder().campaignEx((c17252c.m115123g() == null || c17252c.m115123g().size() <= 0) ? null : c17252c.m115123g().get(0)).fileDirs(c17252c.m115128l()).dyAdType(DyAdType.REWARD).orientation(c17252c.m115121e()).templateType(c17252c.m115124h()).build());
                if (viewInflate != null) {
                    f126109a = true;
                } else {
                    f126109a = false;
                    viewInflate = LayoutInflater.from(c17252c.m115117a()).inflate(C16526x.m113181a(c17252c.m115117a(), c17252c.m115118b(), TtmlNode.TAG_LAYOUT), (ViewGroup) null);
                }
            } else {
                f126109a = false;
                viewInflate = LayoutInflater.from(c17252c.m115117a()).inflate(C16526x.m113181a(c17252c.m115117a(), c17252c.m115118b(), TtmlNode.TAG_LAYOUT), (ViewGroup) null);
            }
            if (map == null) {
                map = new HashMap<>();
            }
            map.put("is_dy_success", Boolean.valueOf(f126109a));
            C17251b.m115115a().m115116a(viewInflate, c17252c, map);
            C17250a.m115112a().m115113a(viewInflate, c17252c, map, new InterfaceC17259e() { // from class: com.mbridge.msdk.video.dynview.h.a.1
                @Override // com.mbridge.msdk.video.dynview.p323e.InterfaceC17259e
                /* JADX INFO: renamed from: a */
                public final void mo115176a(View view, List<View> list) {
                    C17247a c17247a = new C17247a();
                    c17247a.m115104a(view);
                    c17247a.m115105a(list);
                    c17247a.m115106a(C17267a.f126109a);
                    interfaceC17262h.viewInflaterSuccess(c17247a);
                }

                @Override // com.mbridge.msdk.video.dynview.p323e.InterfaceC17259e
                /* JADX INFO: renamed from: a */
                public final void mo115177a(EnumC17253a enumC17253a) {
                    interfaceC17262h.viewInflaterFail(enumC17253a);
                }
            });
        } catch (Exception e3) {
            C16489af.m112967b("MBridgeUI", e3.getMessage());
            interfaceC17262h.viewInflaterFail(EnumC17253a.VIEW_CREATE_ERROR);
        }
    }
}
