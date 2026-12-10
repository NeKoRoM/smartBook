package com.kursx.smartbook.shared.extensions;

import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Triple;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function11;
import kotlin.jvm.functions.Function5;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(m150670d1 = {"\u0000\f\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0000\u001a\u0002H\u0001\"\u0004\b\u0000\u0010\u0001\"\u0004\b\u0001\u0010\u0002\"\u0004\b\u0002\u0010\u0003\"\u0004\b\u0003\u0010\u0004\"\u0004\b\u0004\u0010\u0005\"\u0004\b\u0005\u0010\u0006\"\u0004\b\u0006\u0010\u0007\"\u0004\b\u0007\u0010\b\"\u0004\b\b\u0010\t\"\u0004\b\t\u0010\n\"\u0004\b\n\u0010\u000b2\u0018\u0010\f\u001a\u0014\u0012\u0004\u0012\u0002H\u0002\u0012\u0004\u0012\u0002H\u0003\u0012\u0004\u0012\u0002H\u00040\r2\u0018\u0010\u000e\u001a\u0014\u0012\u0004\u0012\u0002H\u0005\u0012\u0004\u0012\u0002H\u0006\u0012\u0004\u0012\u0002H\u00070\r2\u0018\u0010\u000f\u001a\u0014\u0012\u0004\u0012\u0002H\b\u0012\u0004\u0012\u0002H\t\u0012\u0004\u0012\u0002H\n0\r2\u0006\u0010\u0010\u001a\u0002H\u000bH\n"}, m150671d2 = {"<anonymous>", "R", "T1", "T2", "T3", "T4", "T5", "T6", "T7", "T8", "T9", "T10", "t1", "Lkotlin/Triple;", "t2", "t3", "t4"}, m150672k = 3, m150673mv = {2, 0, 0}, m150675xi = 48)
@DebugMetadata(m151440c = "com.kursx.smartbook.shared.extensions.KotlinExtensionsKt$combine$7", m151441f = "KotlinExtensions.kt", m151442l = {105}, m151443m = "invokeSuspend")
final class KotlinExtensionsKt$combine$7 extends SuspendLambda implements Function5<Triple<Object, Object, Object>, Triple<Object, Object, Object>, Triple<Object, Object, Object>, Object, Continuation<Object>, Object> {

    /* JADX INFO: renamed from: l */
    int f118161l;

    /* JADX INFO: renamed from: m */
    /* synthetic */ Object f118162m;

    /* JADX INFO: renamed from: n */
    /* synthetic */ Object f118163n;

    /* JADX INFO: renamed from: o */
    /* synthetic */ Object f118164o;

    /* JADX INFO: renamed from: p */
    /* synthetic */ Object f118165p;

    /* JADX INFO: renamed from: q */
    final /* synthetic */ Function11 f118166q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    KotlinExtensionsKt$combine$7(Function11 function11, Continuation continuation) {
        super(5, continuation);
        this.f118166q = function11;
    }

    @Override // kotlin.jvm.functions.Function5
    /* JADX INFO: renamed from: g, reason: merged with bridge method [inline-methods] */
    public final Object mo15299w(Triple triple, Triple triple2, Triple triple3, Object obj, Continuation continuation) {
        KotlinExtensionsKt$combine$7 kotlinExtensionsKt$combine$7 = new KotlinExtensionsKt$combine$7(this.f118166q, continuation);
        kotlinExtensionsKt$combine$7.f118162m = triple;
        kotlinExtensionsKt$combine$7.f118163n = triple2;
        kotlinExtensionsKt$combine$7.f118164o = triple3;
        kotlinExtensionsKt$combine$7.f118165p = obj;
        return kotlinExtensionsKt$combine$7.invokeSuspend(Unit.f175455a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object objF = IntrinsicsKt.m151432f();
        int i3 = this.f118161l;
        if (i3 != 0) {
            if (i3 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m150695b(obj);
            return obj;
        }
        ResultKt.m150695b(obj);
        Triple triple = (Triple) this.f118162m;
        Triple triple2 = (Triple) this.f118163n;
        Triple triple3 = (Triple) this.f118164o;
        Object obj2 = this.f118165p;
        Function11 function11 = this.f118166q;
        Object objM150701f = triple.m150701f();
        Object objM150702g = triple.m150702g();
        Object objM150703i = triple.m150703i();
        Object objM150701f2 = triple2.m150701f();
        Object objM150702g2 = triple2.m150702g();
        Object objM150703i2 = triple2.m150703i();
        Object objM150701f3 = triple3.m150701f();
        Object objM150702g3 = triple3.m150702g();
        Object objM150703i3 = triple3.m150703i();
        this.f118162m = null;
        this.f118163n = null;
        this.f118164o = null;
        this.f118161l = 1;
        Object objMo16473a = function11.mo16473a(objM150701f, objM150702g, objM150703i, objM150701f2, objM150702g2, objM150703i2, objM150701f3, objM150702g3, objM150703i3, obj2, this);
        return objMo16473a == objF ? objF : objMo16473a;
    }
}
