package io.ktor.utils.p391io.jvm.javaio;

import com.google.api.Service;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: loaded from: classes11.dex */
@Metadata(m150672k = 3, m150673mv = {1, 7, 1}, m150675xi = 48)
@DebugMetadata(m151440c = "io.ktor.utils.io.jvm.javaio.ReadingKt", m151441f = "Reading.kt", m151442l = {Service.MONITORING_FIELD_NUMBER}, m151443m = "copyTo")
final class ReadingKt$copyTo$1 extends ContinuationImpl {

    /* JADX INFO: renamed from: l */
    Object f170285l;

    /* JADX INFO: renamed from: m */
    Object f170286m;

    /* JADX INFO: renamed from: n */
    Object f170287n;

    /* JADX INFO: renamed from: o */
    long f170288o;

    /* JADX INFO: renamed from: p */
    long f170289p;

    /* JADX INFO: renamed from: q */
    long f170290q;

    /* JADX INFO: renamed from: r */
    int f170291r;

    /* JADX INFO: renamed from: s */
    /* synthetic */ Object f170292s;

    /* JADX INFO: renamed from: t */
    int f170293t;

    ReadingKt$copyTo$1(Continuation continuation) {
        super(continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.f170292s = obj;
        this.f170293t |= Integer.MIN_VALUE;
        return ReadingKt.m149163a(null, null, 0L, this);
    }
}
