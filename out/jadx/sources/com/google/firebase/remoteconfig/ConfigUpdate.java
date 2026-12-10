package com.google.firebase.remoteconfig;

import com.google.auto.value.AutoValue;
import java.util.Set;

/* JADX INFO: loaded from: classes6.dex */
@AutoValue
public abstract class ConfigUpdate {
    /* JADX INFO: renamed from: a */
    public static ConfigUpdate m86385a(Set set) {
        return new AutoValue_ConfigUpdate(set);
    }

    /* JADX INFO: renamed from: b */
    public abstract Set mo86384b();
}
