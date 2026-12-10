package com.mbridge.msdk.newreward.function.command.receiver.showreceiver;

import android.view.KeyEvent;
import android.view.ViewGroup;
import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.newreward.function.command.receiver.InterfaceC16737b;
import com.mbridge.msdk.newreward.player.iview.IBaseView;
import java.util.Map;

/* JADX INFO: renamed from: com.mbridge.msdk.newreward.function.command.receiver.showreceiver.a */
/* JADX INFO: loaded from: classes8.dex */
public final class C16754a implements InterfaceC16737b {
    @Override // com.mbridge.msdk.newreward.function.command.receiver.InterfaceC16737b
    /* JADX INFO: renamed from: a */
    public final void mo114062a(Object obj) {
        try {
            Map map = (Map) obj;
            String str = (String) map.get("life_cycle");
            ViewGroup viewGroup = map.get("parent_temple") instanceof ViewGroup ? (ViewGroup) map.get("parent_temple") : null;
            if (viewGroup != null) {
                int childCount = viewGroup.getChildCount();
                for (int i3 = 0; i3 < childCount; i3++) {
                    KeyEvent.Callback childAt = viewGroup.getChildAt(i3);
                    if (childAt instanceof IBaseView) {
                        ((IBaseView) childAt).onActivityLifeCycleCallback(str);
                    }
                }
            }
        } catch (Exception e3) {
            if (MBridgeConstans.DEBUG) {
                e3.printStackTrace();
            }
        }
    }
}
