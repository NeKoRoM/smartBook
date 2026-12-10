package com.dynatrace.android.compose;

import androidx.compose.p005ui.semantics.Role;
import androidx.compose.p005ui.state.ToggleableState;

/* JADX INFO: loaded from: classes8.dex */
public class ToggleableInfo {

    /* JADX INFO: renamed from: a */
    private final ToggleableState f69006a;

    /* JADX INFO: renamed from: b */
    private final Role f69007b;

    /* JADX INFO: renamed from: c */
    private final String f69008c;

    public ToggleableInfo(ToggleableState toggleableState, Role role, String str) {
        this.f69006a = toggleableState;
        this.f69007b = role;
        this.f69008c = str;
    }

    /* JADX INFO: renamed from: a */
    public Role m61541a() {
        return this.f69007b;
    }

    /* JADX INFO: renamed from: b */
    public String m61542b() {
        return this.f69008c;
    }

    /* JADX INFO: renamed from: c */
    public ToggleableState m61543c() {
        return this.f69006a;
    }

    public String toString() {
        return "ToggleableInfo{state=" + this.f69006a + ", role=" + this.f69007b + ", sourceName=" + this.f69008c + '}';
    }
}
