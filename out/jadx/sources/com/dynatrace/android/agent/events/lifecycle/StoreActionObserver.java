package com.dynatrace.android.agent.events.lifecycle;

import com.dynatrace.android.agent.Core;
import com.dynatrace.android.agent.Dynatrace;
import com.dynatrace.android.agent.Global;
import com.dynatrace.android.agent.util.Utility;
import com.dynatrace.android.lifecycle.action.LifecycleAction;
import com.dynatrace.android.lifecycle.action.LifecycleActionObserver;
import com.dynatrace.android.useraction.LifecyclePlaceholderSegment;
import com.dynatrace.android.useraction.UserAction;

/* JADX INFO: loaded from: classes12.dex */
public class StoreActionObserver implements LifecycleActionObserver {

    /* JADX INFO: renamed from: a */
    private static final String f68866a = Global.f68522a + "StoreActionObserver";

    /* JADX INFO: renamed from: a */
    public void m61433a(LifecycleAction lifecycleAction) {
        UserAction userActionMo61562h = lifecycleAction.mo61562h();
        if (userActionMo61562h != null && !userActionMo61562h.mo61647a()) {
            if (Dynatrace.m61039d()) {
                Core.m60956o(new DisplaySegmentFactory().m61431a(lifecycleAction, userActionMo61562h.mo61653g(), userActionMo61562h.mo61654h()));
            }
            LifecyclePlaceholderSegment lifecyclePlaceholderSegmentMo61558d = lifecycleAction.mo61558d();
            Core.m60953l(lifecyclePlaceholderSegmentMo61558d);
            lifecyclePlaceholderSegmentMo61558d.mo60995d();
            return;
        }
        if (Global.f68523b) {
            Utility.m61509r(f68866a, "Parent action is not available anymore, discard lifecycle action '" + lifecycleAction.getName() + "'");
        }
    }
}
