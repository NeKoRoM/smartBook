package com.mbridge.msdk.newreward.function.command.receiver.showreceiver;

import android.content.MutableContextWrapper;
import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import android.view.ViewGroup;
import com.mbridge.msdk.foundation.controller.C16315c;
import com.mbridge.msdk.foundation.same.report.p270d.C16458e;
import com.mbridge.msdk.foundation.tools.C16489af;
import com.mbridge.msdk.newreward.function.command.C16727c;
import com.mbridge.msdk.newreward.function.command.EnumC16730f;
import com.mbridge.msdk.newreward.function.command.receiver.InterfaceC16737b;
import com.mbridge.msdk.newreward.function.p296c.p297a.C16685a;
import com.mbridge.msdk.newreward.p288a.C16673e;
import com.mbridge.msdk.newreward.player.model.WebTemplateModel;
import com.mbridge.msdk.newreward.player.view.WebViewTemplate;
import com.mbridge.msdk.newreward.player.view.hybrid.MBWebView;
import java.io.File;
import java.util.Iterator;
import java.util.Map;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.mbridge.msdk.newreward.function.command.receiver.showreceiver.i */
/* JADX INFO: loaded from: classes13.dex */
public final class C16762i implements InterfaceC16737b {

    /* JADX INFO: renamed from: d */
    private final String f124810d = "WebTemplateReceiver";

    /* JADX INFO: renamed from: a */
    MBWebView f124807a = null;

    /* JADX INFO: renamed from: b */
    WebTemplateModel f124808b = null;

    /* JADX INFO: renamed from: c */
    Handler f124809c = new Handler(Looper.getMainLooper());

    /* JADX INFO: renamed from: a */
    private void m114108a(int i3, C16727c c16727c, C16673e c16673e, ViewGroup viewGroup) {
        if (c16727c != null) {
            try {
                c16727c.m114017g(c16727c.m113995a("add_temple", Integer.valueOf(i3), "template_type", 17, "adapter_model", c16673e, "parent_temple", viewGroup), EnumC16730f.SHOW_ADD_TEMPLE);
            } catch (Throwable th) {
                C16489af.m112967b("WebTemplateReceiver", th.getMessage());
            }
        }
    }

    @Override // com.mbridge.msdk.newreward.function.command.receiver.InterfaceC16737b
    /* JADX INFO: renamed from: a */
    public final void mo114062a(Object obj) {
        int iM112256f;
        WebTemplateModel webTemplateModel;
        Map map = (Map) obj;
        if (map == null || map.isEmpty()) {
            return;
        }
        try {
            Object obj2 = map.get("web_resource_action");
            int iIntValue = obj2 instanceof Integer ? ((Integer) obj2).intValue() : 1;
            final ViewGroup viewGroup = (map.containsKey("parent_temple") && (map.get("parent_temple") instanceof ViewGroup)) ? (ViewGroup) map.get("parent_temple") : null;
            String str = (String) map.get("bridge_ids");
            final C16673e c16673e = (C16673e) map.get("adapter_model");
            C16727c c16727c = (C16727c) map.get("command_manager");
            if (c16673e == null) {
                return;
            }
            final String absolutePath = "";
            Iterator<C16685a> it = c16673e.m113659D().m114137b().m113914u().iterator();
            while (true) {
                iM112256f = 904;
                if (!it.hasNext()) {
                    break;
                }
                C16685a next = it.next();
                if (next.m113846g().equals(str)) {
                    Object objMo113955a = next.m113841c().mo113955a();
                    absolutePath = objMo113955a instanceof String ? (String) objMo113955a : "";
                    if (objMo113955a instanceof File) {
                        File file = (File) objMo113955a;
                        if (file.exists()) {
                            absolutePath = file.getAbsolutePath();
                        }
                    }
                    if (next.m113847h() != null && next.m113847h().getRewardTemplateMode() != null) {
                        iM112256f = next.m113847h().getRewardTemplateMode().m112256f();
                        break;
                    } else {
                        break;
                        break;
                    }
                }
            }
            if (TextUtils.isEmpty(absolutePath)) {
                if (iIntValue == 2) {
                    m114108a(iM112256f, c16727c, c16673e, viewGroup);
                    return;
                }
                return;
            }
            if (iIntValue == 1) {
                this.f124809c.post(new Runnable() { // from class: com.mbridge.msdk.newreward.function.command.receiver.showreceiver.i.1
                    @Override // java.lang.Runnable
                    public final void run() {
                        MutableContextWrapper mutableContextWrapper = new MutableContextWrapper(C16315c.m112030m().m111984c());
                        try {
                            C16762i.this.f124807a = new MBWebView(mutableContextWrapper);
                            C16762i.this.f124808b = new WebTemplateModel(null, c16673e);
                            C16762i.this.f124808b.setRenderType(2);
                            C16762i c16762i = C16762i.this;
                            c16762i.f124807a.setHybridCommunicator(c16762i.f124808b);
                            C16762i c16762i2 = C16762i.this;
                            c16762i2.f124807a.setWebViewEventListener(c16762i2.f124808b);
                            C16762i.this.f124807a.loadUrl(absolutePath);
                            C16458e c16458e = new C16458e();
                            c16458e.m112758a("type", 2);
                            c16673e.m113766z().m114151a(c16673e, c16458e.m112756a(), "2000154");
                        } catch (Throwable unused) {
                            c16673e.m113755p(false);
                            C16762i.this.f124807a = null;
                        }
                    }
                });
            }
            if (iIntValue == 2) {
                if (this.f124807a != null && (webTemplateModel = this.f124808b) != null) {
                    int renderStatus = webTemplateModel.getRenderStatus();
                    final String h5InitCallbackParameter = this.f124808b.getH5InitCallbackParameter();
                    if ((renderStatus == 2 || renderStatus == 3) && viewGroup != null) {
                        this.f124809c.post(new Runnable() { // from class: com.mbridge.msdk.newreward.function.command.receiver.showreceiver.i.2
                            @Override // java.lang.Runnable
                            public final void run() {
                                int iOptInt;
                                int iOptInt2;
                                try {
                                    JSONObject jSONObject = new JSONObject(h5InitCallbackParameter);
                                    iOptInt = jSONObject.optInt("showTransparent");
                                    try {
                                        iOptInt2 = jSONObject.optInt("webfront");
                                    } catch (Throwable th) {
                                        th = th;
                                        C16489af.m112967b("WebTemplateReceiver", th.getMessage());
                                        iOptInt2 = 0;
                                    }
                                } catch (Throwable th2) {
                                    th = th2;
                                    iOptInt = 0;
                                }
                                if (iOptInt == 1) {
                                    C16762i.this.f124807a.setBackgroundColor(0);
                                }
                                WebViewTemplate webViewTemplate = new WebViewTemplate(viewGroup.getContext());
                                webViewTemplate.addWebView(C16762i.this.f124807a, iOptInt2);
                                webViewTemplate.show(viewGroup);
                            }
                        });
                        return;
                    } else {
                        m114108a(iM112256f, c16727c, c16673e, viewGroup);
                        return;
                    }
                }
                m114108a(iM112256f, c16727c, c16673e, viewGroup);
            }
        } catch (Throwable th) {
            C16489af.m112967b("WebTemplateReceiver", th.getMessage());
        }
    }
}
