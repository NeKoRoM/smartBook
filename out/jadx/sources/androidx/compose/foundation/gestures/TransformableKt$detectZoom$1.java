package androidx.compose.foundation.gestures;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: loaded from: classes10.dex */
@Metadata(m150672k = 3, m150673mv = {1, 8, 0}, m150675xi = 48)
@DebugMetadata(m151440c = "androidx.compose.foundation.gestures.TransformableKt", m151441f = "Transformable.kt", m151442l = {216, 218, 262}, m151443m = "detectZoom")
final class TransformableKt$detectZoom$1 extends ContinuationImpl {

    /* JADX INFO: renamed from: l */
    Object f7005l;

    /* JADX INFO: renamed from: m */
    Object f7006m;

    /* JADX INFO: renamed from: n */
    Object f7007n;

    /* JADX INFO: renamed from: o */
    Object f7008o;

    /* JADX INFO: renamed from: p */
    boolean f7009p;

    /* JADX INFO: renamed from: q */
    float f7010q;

    /* JADX INFO: renamed from: r */
    float f7011r;

    /* JADX INFO: renamed from: s */
    float f7012s;

    /* JADX INFO: renamed from: t */
    long f7013t;

    /* JADX INFO: renamed from: u */
    int f7014u;

    /* JADX INFO: renamed from: v */
    int f7015v;

    /* JADX INFO: renamed from: w */
    int f7016w;

    /* JADX INFO: renamed from: x */
    /* synthetic */ Object f7017x;

    /* JADX INFO: renamed from: y */
    int f7018y;

    TransformableKt$detectZoom$1(Continuation continuation) {
        super(continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.f7017x = obj;
        this.f7018y |= Integer.MIN_VALUE;
        return TransformableKt.m4836b(null, false, null, null, this);
    }
}
