package p000a;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import kotlin.jvm.internal.Intrinsics;
import spay.sdk.view.SPayButton;

/* JADX INFO: renamed from: a.b2 */
/* JADX INFO: loaded from: classes4.dex */
public final class C0015b2 extends BroadcastReceiver {

    /* JADX INFO: renamed from: a */
    public final SPayButton.Companion.C27905a f93a;

    public C0015b2(SPayButton.Companion.C27905a result) {
        Intrinsics.m151744j(result, "result");
        this.f93a = result;
    }

    @Override // android.content.BroadcastReceiver
    public final void onReceive(Context context, Intent intent) {
        String str;
        Intrinsics.m151744j(context, "context");
        Intrinsics.m151744j(intent, "intent");
        String action = intent.getAction();
        if (action != null) {
            int iHashCode = action.hashCode();
            if (iHashCode == -3956105) {
                str = "action_permissions_granted";
                if (!action.equals("action_permissions_granted")) {
                    return;
                }
            } else {
                if (iHashCode != 456550495) {
                    return;
                }
                str = "action_permissions_denied";
                if (!action.equals("action_permissions_denied")) {
                    return;
                }
            }
            this.f93a.invoke(str);
            context.unregisterReceiver(this);
        }
    }
}
