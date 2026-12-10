package com.kursx.smartbook.server.yandex;

import com.google.protobuf.DescriptorProtos;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m150672k = 3, m150673mv = {2, 0, 0}, m150675xi = 48)
@DebugMetadata(m151440c = "com.kursx.smartbook.server.yandex.YandexWordTranslator", m151441f = "YandexWordTranslator.kt", m151442l = {DescriptorProtos.FileOptions.SWIFT_PREFIX_FIELD_NUMBER, 46}, m151443m = "translate")
final class YandexWordTranslator$translate$1 extends ContinuationImpl {

    /* JADX INFO: renamed from: l */
    Object f115184l;

    /* JADX INFO: renamed from: m */
    Object f115185m;

    /* JADX INFO: renamed from: n */
    Object f115186n;

    /* JADX INFO: renamed from: o */
    Object f115187o;

    /* JADX INFO: renamed from: p */
    Object f115188p;

    /* JADX INFO: renamed from: q */
    Object f115189q;

    /* JADX INFO: renamed from: r */
    Object f115190r;

    /* JADX INFO: renamed from: s */
    /* synthetic */ Object f115191s;

    /* JADX INFO: renamed from: t */
    final /* synthetic */ YandexWordTranslator f115192t;

    /* JADX INFO: renamed from: u */
    int f115193u;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    YandexWordTranslator$translate$1(YandexWordTranslator yandexWordTranslator, Continuation continuation) {
        super(continuation);
        this.f115192t = yandexWordTranslator;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.f115191s = obj;
        this.f115193u |= Integer.MIN_VALUE;
        return this.f115192t.mo106015b(null, null, null, null, this);
    }
}
