package com.dynatrace.android.compose;

import androidx.compose.p005ui.semantics.Role;
import kotlin.jvm.functions.Function0;

/* JADX INFO: loaded from: classes3.dex */
public class ClickableInfo {

    /* JADX INFO: renamed from: a */
    private final String f68995a;

    /* JADX INFO: renamed from: b */
    private final Role f68996b;

    /* JADX INFO: renamed from: c */
    private final Function0 f68997c;

    public ClickableInfo(String str, Role role, Function0 function0) {
        this.f68995a = str;
        this.f68996b = role;
        this.f68997c = function0;
    }

    /* JADX INFO: renamed from: a */
    public Function0 m61532a() {
        return this.f68997c;
    }

    /* JADX INFO: renamed from: b */
    public String m61533b() {
        return this.f68995a;
    }

    /* JADX INFO: renamed from: c */
    public Role m61534c() {
        return this.f68996b;
    }

    public String toString() {
        return "ClickableInfo{interactionType='" + this.f68995a + "', role=" + this.f68996b + ", function=" + this.f68997c.getClass().getName() + '}';
    }
}
