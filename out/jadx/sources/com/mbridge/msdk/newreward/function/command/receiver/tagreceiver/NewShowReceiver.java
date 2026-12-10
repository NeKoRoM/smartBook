package com.mbridge.msdk.newreward.function.command.receiver.tagreceiver;

import android.app.Activity;
import android.content.Intent;
import com.google.android.gms.drive.DriveFile;
import com.mbridge.apt_anotation.ReceiverAction;
import com.mbridge.msdk.foundation.controller.C16315c;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.foundation.tools.C16489af;
import com.mbridge.msdk.mbsignalcommon.webEnvCheck.C16624a;
import com.mbridge.msdk.newreward.function.command.receiver.InterfaceC16737b;
import com.mbridge.msdk.newreward.p288a.C16673e;
import com.mbridge.msdk.newreward.player.MBRewardVideoActivity;

/* JADX INFO: loaded from: classes7.dex */
@ReceiverAction(m111215id = "NewShowReceiver", type = InterfaceC16737b.class)
public class NewShowReceiver implements InterfaceC16737b {

    /* JADX INFO: renamed from: a */
    C16673e f124817a;

    @Override // com.mbridge.msdk.newreward.function.command.receiver.InterfaceC16737b
    /* JADX INFO: renamed from: a */
    public final void mo114062a(Object obj) {
        C16673e c16673e = (C16673e) obj;
        this.f124817a = c16673e;
        if (c16673e != null) {
            Intent intent = new Intent(C16315c.m112030m().m111984c(), (Class<?>) MBRewardVideoActivity.class);
            intent.putExtra(CampaignEx.JSON_KEY_LOCAL_REQUEST_ID, this.f124817a.m113662G());
            if (this.f124817a.m113659D() != null && this.f124817a.m113659D().m114133a() != null && this.f124817a.m113659D().m114133a().size() == 1) {
                C16673e c16673e2 = this.f124817a;
                c16673e2.m113690a(c16673e2.m113659D().m114133a().get(0));
            }
            try {
                this.f124817a.m113755p(C16624a.m113544b(C16315c.m112030m().m111984c()));
            } catch (Throwable th) {
                C16489af.m112967b("NewShowReceiver", th.getMessage());
            }
            try {
                if (C16315c.m112030m() != null && C16315c.m112030m().m111989e() != null) {
                    ((Activity) C16315c.m112030m().m111989e()).startActivity(intent);
                    return;
                }
            } catch (Throwable th2) {
                C16489af.m112967b("NewShowReceiver", th2.getMessage());
            }
            intent.addFlags(DriveFile.MODE_READ_ONLY);
            C16315c.m112030m().m111984c().startActivity(intent);
        }
    }
}
