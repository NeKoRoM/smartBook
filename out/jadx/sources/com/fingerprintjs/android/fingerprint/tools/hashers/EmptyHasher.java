package com.fingerprintjs.android.fingerprint.tools.hashers;

import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes5.dex */
@Deprecated
@Metadata(m150670d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001J\u0017\u0010\u0004\u001a\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, m150671d2 = {"Lcom/fingerprintjs/android/fingerprint/tools/hashers/EmptyHasher;", "Lcom/fingerprintjs/android/fingerprint/tools/hashers/Hasher;", "", "data", "a", "(Ljava/lang/String;)Ljava/lang/String;", "fingerprint_release"}, m150672k = 1, m150673mv = {1, 7, 1}, m150675xi = 48)
public final class EmptyHasher implements Hasher {
    @Override // com.fingerprintjs.android.fingerprint.tools.hashers.Hasher
    /* JADX INFO: renamed from: a */
    public String mo66477a(String data) {
        Intrinsics.m151744j(data, "data");
        return data;
    }
}
