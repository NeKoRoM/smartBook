package com.fasterxml.jackson.module.kotlin;

import com.fasterxml.jackson.databind.DeserializationContext;
import com.fasterxml.jackson.databind.MapperFeature;
import com.google.android.gms.ads.RequestConfiguration;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.KFunction;
import kotlin.reflect.KParameter;
import kotlin.reflect.full.KCallables;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(m150670d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b0\u0018\u0000*\u0004\b\u0000\u0010\u00012\u00020\u0002B\t\b\u0004¢\u0006\u0004\b\u0003\u0010\u0004J\u0015\u0010\b\u001a\u00020\u00072\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\b\u0010\tJ#\u0010\r\u001a\u00028\u00002\u0014\u0010\f\u001a\u0010\u0012\u0004\u0012\u00020\u000b\u0012\u0006\u0012\u0004\u0018\u00010\u00020\n¢\u0006\u0004\b\r\u0010\u000eR!\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u000b0\u000f8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\r\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012R\u001a\u0010\u0017\u001a\b\u0012\u0004\u0012\u00028\u00000\u00148$X¤\u0004¢\u0006\u0006\u001a\u0004\b\u0015\u0010\u0016R\u0014\u0010\u001b\u001a\u00020\u00188$X¤\u0004¢\u0006\u0006\u001a\u0004\b\u0019\u0010\u001a\u0082\u0001\u0002\u001c\u001d¨\u0006\u001e"}, m150671d2 = {"Lcom/fasterxml/jackson/module/kotlin/ValueCreator;", RequestConfiguration.MAX_AD_CONTENT_RATING_T, "", "<init>", "()V", "Lcom/fasterxml/jackson/databind/DeserializationContext;", "ctxt", "", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(Lcom/fasterxml/jackson/databind/DeserializationContext;)V", "", "Lkotlin/reflect/KParameter;", "args", "a", "(Ljava/util/Map;)Ljava/lang/Object;", "", "Lkotlin/Lazy;", "e", "()Ljava/util/List;", "valueParameters", "Lkotlin/reflect/KFunction;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "()Lkotlin/reflect/KFunction;", "callable", "", "c", "()Z", "accessible", "Lcom/fasterxml/jackson/module/kotlin/ConstructorValueCreator;", "Lcom/fasterxml/jackson/module/kotlin/MethodValueCreator;", "jackson-module-kotlin"}, m150672k = 1, m150673mv = {1, 5, 1}, m150675xi = 48)
public abstract class ValueCreator<T> {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private final Lazy valueParameters;

    private ValueCreator() {
        this.valueParameters = LazyKt.m150666b(new Function0<List<? extends KParameter>>() { // from class: com.fasterxml.jackson.module.kotlin.ValueCreator$valueParameters$2
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public final List invoke() {
                return KCallables.m151964e(this.f71736g.mo65714d());
            }
        });
    }

    public /* synthetic */ ValueCreator(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    /* JADX INFO: renamed from: a */
    public final Object m65814a(Map args) {
        Intrinsics.m151744j(args, "args");
        return mo65714d().callBy(args);
    }

    /* JADX INFO: renamed from: b */
    public final void m65815b(DeserializationContext ctxt) throws IllegalAccessException {
        Intrinsics.m151744j(ctxt, "ctxt");
        if (mo65713c() || !ctxt.mo62982m().m63500F(MapperFeature.CAN_OVERRIDE_ACCESS_MODIFIERS)) {
            if (!mo65713c() || !ctxt.mo62982m().m63500F(MapperFeature.OVERRIDE_PUBLIC_ACCESS_MODIFIERS)) {
                throw new IllegalAccessException(Intrinsics.m151753s("Cannot access to function or companion object instance, target: ", mo65714d()));
            }
        }
    }

    /* JADX INFO: renamed from: c */
    protected abstract boolean mo65713c();

    /* JADX INFO: renamed from: d */
    protected abstract KFunction mo65714d();

    /* JADX INFO: renamed from: e */
    public final List m65816e() {
        return (List) this.valueParameters.getValue();
    }
}
