package com.fasterxml.jackson.module.kotlin;

import com.google.android.gms.ads.RequestConfiguration;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.KFunction;
import kotlin.reflect.jvm.KCallablesJvm;

/* JADX INFO: loaded from: classes11.dex */
@Metadata(m150670d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0005\b\u0000\u0018\u0000*\u0004\b\u0000\u0010\u00012\b\u0012\u0004\u0012\u00028\u00000\u0002B\u0015\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00000\u0003¢\u0006\u0004\b\u0005\u0010\u0006R \u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00000\u00038\u0014X\u0094\u0004¢\u0006\f\n\u0004\b\u0007\u0010\b\u001a\u0004\b\t\u0010\nR\u001a\u0010\u000f\u001a\u00020\u000b8\u0014X\u0094\u0004¢\u0006\f\n\u0004\b\f\u0010\r\u001a\u0004\b\f\u0010\u000e¨\u0006\u0010"}, m150671d2 = {"Lcom/fasterxml/jackson/module/kotlin/ConstructorValueCreator;", RequestConfiguration.MAX_AD_CONTENT_RATING_T, "Lcom/fasterxml/jackson/module/kotlin/ValueCreator;", "Lkotlin/reflect/KFunction;", "callable", "<init>", "(Lkotlin/reflect/KFunction;)V", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Lkotlin/reflect/KFunction;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "()Lkotlin/reflect/KFunction;", "", "c", "Z", "()Z", "accessible", "jackson-module-kotlin"}, m150672k = 1, m150673mv = {1, 5, 1}, m150675xi = 48)
public final class ConstructorValueCreator<T> extends ValueCreator<T> {

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private final KFunction callable;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private final boolean accessible;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ConstructorValueCreator(KFunction callable) {
        super(null);
        Intrinsics.m151744j(callable, "callable");
        this.callable = callable;
        this.accessible = KCallablesJvm.m151986a(getCallable());
        if (getAccessible()) {
            return;
        }
        KCallablesJvm.m151987b(getCallable(), true);
    }

    @Override // com.fasterxml.jackson.module.kotlin.ValueCreator
    /* JADX INFO: renamed from: c, reason: from getter */
    protected boolean getAccessible() {
        return this.accessible;
    }

    @Override // com.fasterxml.jackson.module.kotlin.ValueCreator
    /* JADX INFO: renamed from: d, reason: from getter */
    protected KFunction getCallable() {
        return this.callable;
    }
}
