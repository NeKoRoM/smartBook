package com.google.firebase;

import com.mbridge.msdk.MBridgeConstans;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m150670d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\"\u0015\u0010\u0004\u001a\u00020\u0001*\u00020\u00008F¢\u0006\u0006\u001a\u0004\b\u0002\u0010\u0003¨\u0006\u0005"}, m150671d2 = {"Lcom/google/firebase/Firebase;", "Lcom/google/firebase/FirebaseApp;", "a", "(Lcom/google/firebase/Firebase;)Lcom/google/firebase/FirebaseApp;", MBridgeConstans.DYNAMIC_VIEW_WX_APP, "com.google.firebase-firebase-common"}, m150672k = 2, m150673mv = {1, 8, 0}, m150675xi = 48)
public final class FirebaseKt {
    /* JADX INFO: renamed from: a */
    public static final FirebaseApp m82303a(Firebase firebase2) {
        Intrinsics.m151744j(firebase2, "<this>");
        FirebaseApp firebaseAppM82267l = FirebaseApp.m82267l();
        Intrinsics.m151743i(firebaseAppM82267l, "getInstance()");
        return firebaseAppM82267l;
    }
}
