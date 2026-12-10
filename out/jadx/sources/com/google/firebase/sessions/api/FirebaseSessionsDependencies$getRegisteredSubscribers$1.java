package com.google.firebase.sessions.api;

import com.google.android.gms.drive.MetadataChangeSet;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(m150672k = 3, m150673mv = {1, 8, 0}, m150675xi = 48)
@DebugMetadata(m151440c = "com.google.firebase.sessions.api.FirebaseSessionsDependencies", m151441f = "FirebaseSessionsDependencies.kt", m151442l = {MetadataChangeSet.CUSTOM_PROPERTY_SIZE_LIMIT_BYTES}, m151443m = "getRegisteredSubscribers$com_google_firebase_firebase_sessions")
final class FirebaseSessionsDependencies$getRegisteredSubscribers$1 extends ContinuationImpl {

    /* JADX INFO: renamed from: l */
    Object f92285l;

    /* JADX INFO: renamed from: m */
    Object f92286m;

    /* JADX INFO: renamed from: n */
    Object f92287n;

    /* JADX INFO: renamed from: o */
    Object f92288o;

    /* JADX INFO: renamed from: p */
    Object f92289p;

    /* JADX INFO: renamed from: q */
    Object f92290q;

    /* JADX INFO: renamed from: r */
    /* synthetic */ Object f92291r;

    /* JADX INFO: renamed from: s */
    final /* synthetic */ FirebaseSessionsDependencies f92292s;

    /* JADX INFO: renamed from: t */
    int f92293t;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    FirebaseSessionsDependencies$getRegisteredSubscribers$1(FirebaseSessionsDependencies firebaseSessionsDependencies, Continuation continuation) {
        super(continuation);
        this.f92292s = firebaseSessionsDependencies;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.f92291r = obj;
        this.f92293t |= Integer.MIN_VALUE;
        return this.f92292s.m86793c(this);
    }
}
