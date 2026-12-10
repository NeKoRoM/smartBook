package com.mbridge.msdk.newreward.player.model;

import com.mbridge.msdk.newreward.function.command.C16727c;
import com.mbridge.msdk.newreward.function.command.EnumC16730f;
import com.mbridge.msdk.newreward.player.imodel.IModel;
import com.mbridge.msdk.newreward.player.redirect.RedirectModel;
import com.mbridge.msdk.newreward.player.redirect.RedirectType;

/* JADX INFO: loaded from: classes3.dex */
public abstract class BaseModel implements IModel {
    protected C16727c commandManager;

    public BaseModel(C16727c c16727c) {
        this.commandManager = c16727c;
    }

    @Override // com.mbridge.msdk.newreward.player.imodel.IModel
    public boolean eventClickUrl(RedirectModel redirectModel) {
        if (this.commandManager == null) {
            return false;
        }
        sendDirectEvent(redirectModel.setRedirectType(RedirectType.CLICK_URL));
        return true;
    }

    @Override // com.mbridge.msdk.newreward.player.imodel.IModel
    public void eventNoticeUrl(RedirectModel redirectModel, int i3) {
        if (this.commandManager != null) {
            redirectModel.setRedirectType(RedirectType.NOTICE_URL);
            C16727c c16727c = this.commandManager;
            c16727c.m114015f(c16727c.m113995a("campaign_redirect", redirectModel, "click_scenario", Integer.valueOf(i3)), EnumC16730f.CAMPAIGN_REDIRECT);
        }
    }

    protected void sendDirectEvent(RedirectModel redirectModel) {
        C16727c c16727c = this.commandManager;
        c16727c.m114015f(c16727c.m113995a("campaign_redirect", redirectModel), EnumC16730f.CAMPAIGN_REDIRECT);
    }
}
