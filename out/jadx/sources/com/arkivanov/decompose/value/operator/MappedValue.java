package com.arkivanov.decompose.value.operator;

import com.arkivanov.decompose.Cancellation;
import com.arkivanov.decompose.Lock;
import com.arkivanov.decompose.value.Value;
import com.google.android.gms.ads.RequestConfiguration;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: classes9.dex */
@Metadata(m150670d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\t\b\u0002\u0018\u0000*\b\b\u0000\u0010\u0002*\u00020\u0001*\n\b\u0001\u0010\u0003 \u0001*\u00020\u00012\b\u0012\u0004\u0012\u00028\u00010\u0004J\u0017\u0010\u0006\u001a\u00028\u00012\u0006\u0010\u0005\u001a\u00028\u0000H\u0002¢\u0006\u0004\b\u0006\u0010\u0007J#\u0010\f\u001a\u00020\u000b2\u0012\u0010\n\u001a\u000e\u0012\u0004\u0012\u00028\u0001\u0012\u0004\u0012\u00020\t0\bH\u0016¢\u0006\u0004\b\f\u0010\rR\u001a\u0010\u0010\u001a\b\u0012\u0004\u0012\u00028\u00000\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010\u000fR \u0010\u0012\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010\u0011R\u0014\u0010\u0016\u001a\u00020\u00138\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010\u0015R\u0016\u0010\u0018\u001a\u00028\u00008\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0006\u0010\u0017R\u0016\u0010\u001a\u001a\u00028\u00018\b@\bX\u0088\u000e¢\u0006\u0006\n\u0004\b\u0019\u0010\u0017R\u0014\u0010\u0005\u001a\u00028\u00018VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u000e\u0010\u001b¨\u0006\u001c"}, m150671d2 = {"Lcom/arkivanov/decompose/value/operator/MappedValue;", "", RequestConfiguration.MAX_AD_CONTENT_RATING_T, "R", "Lcom/arkivanov/decompose/value/Value;", "value", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "(Ljava/lang/Object;)Ljava/lang/Object;", "Lkotlin/Function1;", "", "observer", "Lcom/arkivanov/decompose/Cancellation;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(Lkotlin/jvm/functions/Function1;)Lcom/arkivanov/decompose/Cancellation;", "a", "Lcom/arkivanov/decompose/value/Value;", "upstream", "Lkotlin/jvm/functions/Function1;", "mapper", "Lcom/arkivanov/decompose/Lock;", "c", "Lcom/arkivanov/decompose/Lock;", "lock", "Ljava/lang/Object;", "lastUpstreamValue", "e", "lastMappedValue", "()Ljava/lang/Object;", "decompose_release"}, m150672k = 1, m150673mv = {1, 9, 0}, m150675xi = 48)
@SourceDebugExtension
final class MappedValue<T, R> extends Value<R> {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private final Value upstream;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private final Function1 mapper;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private final Lock lock;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    private Object lastUpstreamValue;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    private Object lastMappedValue;

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: d */
    public final Object m55081d(Object value) {
        Object obj;
        synchronized (this.lock) {
            try {
                if (value != this.lastUpstreamValue) {
                    this.lastUpstreamValue = value;
                    this.lastMappedValue = this.mapper.invoke(value);
                }
                obj = this.lastMappedValue;
            } catch (Throwable th) {
                throw th;
            }
        }
        return obj;
    }

    @Override // com.arkivanov.decompose.value.Value
    /* JADX INFO: renamed from: a */
    public Object mo55076a() {
        return m55081d(this.upstream.mo55076a());
    }

    @Override // com.arkivanov.decompose.value.Value
    /* JADX INFO: renamed from: b */
    public Cancellation mo55077b(final Function1 observer) {
        Intrinsics.m151744j(observer, "observer");
        return this.upstream.mo55077b(new Function1<T, Unit>() { // from class: com.arkivanov.decompose.value.operator.MappedValue$subscribe$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            /* JADX INFO: renamed from: b */
            public final void m55082b(Object it) {
                Intrinsics.m151744j(it, "it");
                observer.invoke(this.m55081d(it));
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                m55082b(obj);
                return Unit.f175455a;
            }
        });
    }
}
