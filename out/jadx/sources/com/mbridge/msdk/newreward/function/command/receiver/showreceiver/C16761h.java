package com.mbridge.msdk.newreward.function.command.receiver.showreceiver;

import android.text.TextUtils;
import android.view.ViewGroup;
import com.mbridge.msdk.click.C16191c;
import com.mbridge.msdk.foundation.same.report.p270d.C16458e;
import com.mbridge.msdk.foundation.tools.C16489af;
import com.mbridge.msdk.newreward.function.command.C16727c;
import com.mbridge.msdk.newreward.function.command.EnumC16730f;
import com.mbridge.msdk.newreward.function.command.receiver.C16751d;
import com.mbridge.msdk.newreward.function.command.receiver.InterfaceC16737b;
import com.mbridge.msdk.newreward.function.p296c.p297a.C16685a;
import com.mbridge.msdk.newreward.p288a.C16673e;
import com.mbridge.msdk.newreward.player.view.ectemplate.WebViewEC;
import java.io.File;
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: renamed from: com.mbridge.msdk.newreward.function.command.receiver.showreceiver.h */
/* JADX INFO: loaded from: classes11.dex */
public final class C16761h implements InterfaceC16737b {

    /* JADX INFO: renamed from: a */
    WebViewEC f124806a = null;

    /* JADX INFO: renamed from: a */
    private void m114107a(C16727c c16727c, String str, C16673e c16673e, ViewGroup viewGroup) {
        if (c16727c != null) {
            c16727c.m114017g(c16727c.m113995a("add_temple", str, "template_type", 18, "adapter_model", c16673e, "parent_temple", viewGroup), EnumC16730f.SHOW_ADD_TEMPLE);
            this.f124806a.removeTempleFromSuperView(viewGroup);
            C16751d.m114091a().m114097d(EnumC16730f.SHOW_OR_PRELOAD_WEB_EC);
        }
    }

    /* JADX WARN: Code duplicated, block: B:55:0x011e  */
    @Override // com.mbridge.msdk.newreward.function.command.receiver.InterfaceC16737b
    /* JADX INFO: renamed from: a */
    public final void mo114062a(Object obj) {
        String str;
        String strM111601a;
        String strMo113955a;
        Map map = (Map) obj;
        if (map == null || map.isEmpty()) {
            return;
        }
        try {
            Object obj2 = map.get("web_resource_action");
            boolean z2 = true;
            int iIntValue = obj2 instanceof Integer ? ((Integer) obj2).intValue() : 1;
            ViewGroup viewGroup = (ViewGroup) map.get("parent_temple");
            String str2 = (String) map.get("bridge_ids");
            C16673e c16673e = (C16673e) map.get("adapter_model");
            C16727c c16727c = (C16727c) map.get("command_manager");
            if (c16673e != null && viewGroup != null) {
                String strValueOf = "404";
                Iterator<C16685a> it = c16673e.m113659D().m114137b().m113914u().iterator();
                while (true) {
                    str = "";
                    if (!it.hasNext()) {
                        strM111601a = "";
                        break;
                    }
                    C16685a next = it.next();
                    if (next.m113846g().equals(str2)) {
                        strValueOf = next.m113847h() != null ? String.valueOf(next.m113847h().getEcTemplateId()) : "404";
                        String strM113969i = next.m113838b() != null ? next.m113838b().m113969i() : "";
                        int adType = next.m113847h().getAdType();
                        if (next.m113849j() && next.m113844e() != null) {
                            strMo113955a = next.m113844e().mo113955a();
                            if (TextUtils.isEmpty(strMo113955a)) {
                                strMo113955a = "";
                            } else if (!strMo113955a.startsWith("file:")) {
                                strMo113955a = "file:////" + strMo113955a;
                            }
                        } else if (next.m113845f() != null) {
                            Object objMo113955a = next.m113845f().mo113955a();
                            String absolutePath = objMo113955a instanceof String ? (String) next.m113845f().mo113955a() : "";
                            if (objMo113955a instanceof File) {
                                absolutePath = ((File) objMo113955a).getAbsolutePath();
                            }
                            if (TextUtils.isEmpty(absolutePath)) {
                                strMo113955a = "";
                            } else {
                                if (!TextUtils.isEmpty(absolutePath)) {
                                    strM113969i = absolutePath;
                                }
                                strMo113955a = strM113969i + "&native_adtype=" + adType;
                            }
                        } else {
                            strMo113955a = "";
                        }
                        strM111601a = iIntValue == 4 ? C16191c.m111601a(next.m113847h().getClickURL(), "-999", "-999") : "";
                        str = strMo113955a;
                        break;
                    }
                }
                if (this.f124806a == null) {
                    WebViewEC webViewEC = new WebViewEC(viewGroup.getContext());
                    this.f124806a = webViewEC;
                    if (webViewEC.getParent() == null) {
                        this.f124806a.setLayoutParams(new ViewGroup.LayoutParams(-1, -1));
                        viewGroup.addView(this.f124806a, 0);
                    }
                    C16458e c16458e = new C16458e();
                    c16458e.m112758a("type", 3);
                    c16673e.m113766z().m114151a(c16673e, c16458e.m112756a(), "2000154");
                }
                if (iIntValue == 1) {
                    this.f124806a.preloadWebContent(str);
                }
                if (iIntValue == 2) {
                    int renderStatus = this.f124806a.getRenderStatus();
                    if (TextUtils.isEmpty(str)) {
                        renderStatus = 1;
                    }
                    if (renderStatus < 2) {
                        z2 = false;
                    }
                    if (z2) {
                        this.f124806a.show(viewGroup);
                        return;
                    }
                    m114107a(c16727c, strValueOf, c16673e, viewGroup);
                }
                if (iIntValue == 3) {
                    if (TextUtils.isEmpty(str)) {
                        m114107a(c16727c, strValueOf, c16673e, viewGroup);
                    } else {
                        this.f124806a.preloadWebContent(str);
                        this.f124806a.show(viewGroup);
                    }
                }
                if (iIntValue == 4) {
                    this.f124806a.preloadWebContent(strM111601a);
                    this.f124806a.show(viewGroup);
                }
            }
        } catch (Throwable th) {
            C16489af.m112967b("WebECReceiver", th.getMessage());
        }
    }
}
