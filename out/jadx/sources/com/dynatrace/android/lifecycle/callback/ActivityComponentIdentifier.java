package com.dynatrace.android.lifecycle.callback;

import android.app.Activity;

/* JADX INFO: loaded from: classes8.dex */
public class ActivityComponentIdentifier implements ComponentIdentifier<Activity> {
    @Override // com.dynatrace.android.lifecycle.callback.ComponentIdentifier
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public ComponentIdentity mo61615a(Activity activity) {
        return new ComponentIdentity(activity.getComponentName().getClassName(), System.identityHashCode(activity));
    }
}
