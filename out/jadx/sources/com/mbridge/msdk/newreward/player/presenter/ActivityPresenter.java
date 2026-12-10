package com.mbridge.msdk.newreward.player.presenter;

import android.app.Activity;
import android.view.ViewGroup;
import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.foundation.p249c.C16308a;
import com.mbridge.msdk.foundation.tools.C16489af;
import com.mbridge.msdk.newreward.function.command.AbstractC16722a;
import com.mbridge.msdk.newreward.function.command.C16727c;
import com.mbridge.msdk.newreward.function.command.C16728d;
import com.mbridge.msdk.newreward.function.command.EnumC16730f;
import com.mbridge.msdk.newreward.function.command.p300a.C16725c;
import com.mbridge.msdk.newreward.function.command.receiver.C16751d;
import com.mbridge.msdk.newreward.function.p305g.C16784e;
import com.mbridge.msdk.newreward.p288a.C16673e;
import com.mbridge.msdk.newreward.player.iview.IMetaData;
import java.lang.reflect.Proxy;

/* JADX INFO: loaded from: classes12.dex */
public class ActivityPresenter {
    C16673e adapterModel;
    C16727c commandManager;
    C16728d commandManagerGlobal;
    IMetaData mMetaData;

    public ActivityPresenter(IMetaData iMetaData, String str) {
        try {
            this.commandManagerGlobal = C16728d.m114020a();
            this.commandManager = C16728d.m114020a().m114024b();
            this.adapterModel = this.commandManagerGlobal.m114021a(str);
            IMetaData iMetaData2 = (IMetaData) Proxy.newProxyInstance(iMetaData.getClass().getClassLoader(), iMetaData.getClass().getInterfaces(), new C16784e(iMetaData, this.adapterModel, this.commandManager));
            this.mMetaData = iMetaData2;
            iMetaData2.setDate(this.adapterModel);
            this.mMetaData.activityReport("onCreate");
            this.commandManager.m114004b((AbstractC16722a) new C16725c());
            String strM113710al = this.adapterModel.m113709ak() ? this.adapterModel.m113710al() : this.adapterModel.m113676U() == null ? String.valueOf(this.adapterModel.m113659D().m114137b().m113854C()) : this.adapterModel.m113707ai();
            setActivityOrientation(iMetaData);
            addTemplate(strM113710al, iMetaData.getRootViewGroup());
        } catch (Exception e3) {
            IMetaData iMetaData3 = this.mMetaData;
            if (iMetaData3 != null) {
                iMetaData3.onShowFail(C16308a.m111939a(890010), 890010);
            }
            if (MBridgeConstans.DEBUG) {
                e3.printStackTrace();
            }
        }
    }

    private void addTemplate(String str, ViewGroup viewGroup) {
        try {
            C16727c c16727c = this.commandManager;
            c16727c.m114017g(c16727c.m113995a("add_temple", str, "adapter_model", this.adapterModel, "template_type", 17, "parent_temple", viewGroup), EnumC16730f.SHOW_ADD_TEMPLE);
        } catch (Exception e3) {
            if (MBridgeConstans.DEBUG) {
                e3.printStackTrace();
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:22:0x0042  */
    /* JADX WARN: Multi-variable type inference failed */
    private void setActivityOrientation(IMetaData iMetaData) {
        byte b3;
        try {
            if (iMetaData instanceof Activity) {
                Activity activity = (Activity) iMetaData;
                String strM113707ai = this.adapterModel.m113707ai();
                int iHashCode = strM113707ai.hashCode();
                if (iHashCode != 50549) {
                    if (iHashCode != 55354) {
                        if (iHashCode == 1213120338 && strM113707ai.equals("5002010")) {
                            b3 = 2;
                        } else {
                            b3 = -1;
                        }
                    } else if (strM113707ai.equals("802")) {
                        b3 = 1;
                    } else {
                        b3 = -1;
                    }
                } else if (strM113707ai.equals("302")) {
                    b3 = 0;
                } else {
                    b3 = -1;
                }
                if (b3 == 0 || b3 == 1 || b3 == 2) {
                    activity.setRequestedOrientation(1);
                } else {
                    activity.setRequestedOrientation(this.adapterModel.m113711am());
                }
            }
        } catch (Throwable th) {
            C16489af.m112967b("ActivityPresenter", th.getMessage());
        }
    }

    public void bindMethodName(String str) {
        try {
            C16727c c16727c = this.commandManager;
            ViewGroup rootViewGroup = this.mMetaData.getRootViewGroup();
            C16673e c16673e = this.adapterModel;
            c16727c.m114018h(c16727c.m113995a("life_cycle", str, "parent_temple", rootViewGroup, "is_dy", Boolean.valueOf(c16673e != null && c16673e.m113758r())), EnumC16730f.SHOW_LIFE_CYCLE);
        } catch (Exception e3) {
            if (MBridgeConstans.DEBUG) {
                e3.printStackTrace();
            }
        }
        if (str.equals("onDestroy") || str.equals("onCreate")) {
            this.mMetaData.activityReport(str);
        }
        if (str.equals("onDestroy")) {
            try {
                C16673e c16673e2 = this.adapterModel;
                if (c16673e2 != null) {
                    C16728d c16728d = this.commandManagerGlobal;
                    if (c16728d != null) {
                        c16728d.m114025b(c16673e2.m113662G());
                    }
                    C16751d.m114091a().m114094a(this.adapterModel.m113662G());
                    C16751d.m114091a().m114097d(EnumC16730f.SHOW_OR_PRELOAD_WEB_EC);
                }
            } catch (Exception e4) {
                if (MBridgeConstans.DEBUG) {
                    e4.printStackTrace();
                }
            }
        }
    }
}
